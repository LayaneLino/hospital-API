package com.example.hospital.service;

import com.example.hospital.entity.FichaMedica;
import com.example.hospital.entity.Paciente;
import com.example.hospital.entity.StatusPaciente;
import com.example.hospital.entity.TipoSanguineo;
import com.example.hospital.repository.PacienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Paciente cadastrar(Paciente paciente) {
        if (repository.existsByCpf(paciente.getCpf())) {
            throw new RuntimeException("Já existe um paciente cadastrado com este CPF!");
        }

        if (repository.existsByEmail(paciente.getEmail())) {
            throw new RuntimeException("Já existe um paciente cadastrado com este E-mail!");
        }

        paciente.setStatusPaciente(StatusPaciente.ATIVO);
        paciente.setFichaMedica(null);

        return repository.save(paciente);
    }

    public List<Paciente> listarTodos() {
        return repository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado!"));
    }

    public Paciente buscarCompleto(Long id) {
        return repository.findPacienteCompleto(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado!"));
    } //não consegui que a ficha mostrasse apenas aqui :c

    public List<Paciente> buscarPorCpf(String cpf) {
        return repository.findByCpf(cpf).map(List::of).orElse(List.of());
    }

    @Transactional
    public Paciente atualizarDadosCadastrais(Long id, Paciente dadosAtualizados) {
        Paciente paciente = buscarPorId(id);

        if (paciente.getStatusPaciente() != StatusPaciente.ATIVO) {
            throw new RuntimeException("Só é possível atualizar o cadastro de pacientes ativos!");
        }

        paciente.setNome(dadosAtualizados.getNome());
        paciente.setEmail(dadosAtualizados.getEmail());
        paciente.setTelefone(dadosAtualizados.getTelefone());
        paciente.setSexo(dadosAtualizados.getSexo());
        paciente.setDataNascimento(dadosAtualizados.getDataNascimento());

        return repository.save(paciente);
    }

    @Transactional
    public FichaMedica criarFicha(Long id, FichaMedica ficha) {
        Paciente paciente = buscarPorId(id);

        if (paciente.getFichaMedica() != null) {
            throw new IllegalStateException("Paciente já possui ficha médica!");
        }

        if (paciente.getStatusPaciente() != StatusPaciente.ATIVO) {
            throw new RuntimeException("Só é possível criar ficha médica para pacientes ativos!");
        }

        ficha.setPaciente(paciente);
        paciente.setFichaMedica(ficha);
        return repository.save(paciente).getFichaMedica();
    }

    public FichaMedica buscarPorFicha(Long id) {
        Paciente paciente = buscarPorId(id);

        FichaMedica ficha = paciente.getFichaMedica();

        if (ficha == null) {
            throw new RuntimeException("Paciente não possui ficha médica cadastrada!");
        }

        return ficha;
    }

    @Transactional
    public FichaMedica atualizarFicha(Long id, FichaMedica novosDadosFicha) {
        Paciente paciente = buscarPorId(id);
        FichaMedica ficha = paciente.getFichaMedica();

        if (ficha == null) {
            throw new RuntimeException("Paciente não possui ficha médica cadastrada!");
        }

        if (paciente.getStatusPaciente() != StatusPaciente.ATIVO) {
            throw new RuntimeException("Só é possível atualizar fichas médicas de pacientes ativos!");
        }

        ficha.setTipoSanguineo(novosDadosFicha.getTipoSanguineo());
        ficha.setAlergias(novosDadosFicha.getAlergias());
        ficha.setMedicamentosUso(novosDadosFicha.getMedicamentosUso());
        ficha.setHistoricoDoencas(novosDadosFicha.getHistoricoDoencas());
        ficha.setObservacoesClinicas(novosDadosFicha.getObservacoesClinicas());

        return repository.save(paciente).getFichaMedica();
    }

    @Transactional
    public Paciente removerFicha(Long id) {

        Paciente paciente = buscarPorId(id);
        FichaMedica ficha = paciente.getFichaMedica();

        if (ficha == null) {
            throw new RuntimeException("Paciente não possui ficha médica cadastrada!");
        }

        paciente.setFichaMedica(null);
        return repository.save(paciente);
    }

    public List<Paciente> listarPorStatus(StatusPaciente status) {
        return repository.findByStatusPaciente(status);
    }

    public List<Paciente> buscarPorNomeOuEmail(String termo) {
        return repository.buscarPorTermo(termo);
    }

    public List<Paciente> listarComFicha() {
        return repository.findByFichaMedicaIsNotNull();
    }

    public List<Paciente> listarSemFicha() {
        return repository.findByFichaMedicaIsNull();
    }

    public List<Paciente> listarPorTipoSanguineo(TipoSanguineo tipo) {
        return repository.findByTipoSanguineo(tipo);
    }

    @Transactional
    public Paciente ativarPaciente(Long id) {
        Paciente paciente = buscarPorId(id);
        StatusPaciente atual = paciente.getStatusPaciente();

        if (atual == StatusPaciente.INATIVO || atual == StatusPaciente.SUSPENSO) {
            paciente.setStatusPaciente(StatusPaciente.ATIVO);
            repository.save(paciente);
            return repository.save(paciente);
        } else {
            throw new IllegalStateException("Paciente já está ativo!");
        }
    }

    @Transactional
    public Paciente suspenderPaciente(Long id) {
        Paciente paciente = buscarPorId(id);

        if (paciente.getStatusPaciente() == StatusPaciente.INATIVO) {
            throw new RuntimeException("Não é possível suspender pacientes inativos!");
        }

        if (paciente.getStatusPaciente() == StatusPaciente.ATIVO) {
            paciente.setStatusPaciente(StatusPaciente.SUSPENSO);
            repository.save(paciente);
            return repository.save(paciente);
        } else {
        throw new IllegalStateException("Paciente já está suspenso!");
        }
    }

    @Transactional
    public Paciente inativarPaciente(Long id) {
        Paciente paciente = buscarPorId(id);
        StatusPaciente atual = paciente.getStatusPaciente();

        if (atual == StatusPaciente.ATIVO || atual == StatusPaciente.SUSPENSO) {
            paciente.setStatusPaciente(StatusPaciente.INATIVO);
            repository.save(paciente);
            return repository.save(paciente);
        } else {
            throw new IllegalStateException("Paciente já está inativo!");
        }
    }

}
