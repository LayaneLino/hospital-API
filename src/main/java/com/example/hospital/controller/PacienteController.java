package com.example.hospital.controller;

import com.example.hospital.entity.FichaMedica;
import com.example.hospital.entity.Paciente;
import com.example.hospital.entity.StatusPaciente;
import com.example.hospital.entity.TipoSanguineo;
import com.example.hospital.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente cadastrarPaciente(@Valid @RequestBody Paciente paciente) {
        return service.cadastrar(paciente);
    }

    @GetMapping
    public List<Paciente> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Paciente buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/{id}/completo")
    public Paciente buscarCompleto(@PathVariable Long id) {
        return service.buscarCompleto(id);
    }

    @GetMapping("/cpf/{cpf}")
    public List<Paciente> buscarPorCpf(@PathVariable String cpf) {
        return service.buscarPorCpf(cpf);
    }

    @PutMapping("/{id}")
    public Paciente atualizarCadastro(@PathVariable Long id, @Valid @RequestBody Paciente paciente) {
        return service.atualizarDadosCadastrais(id, paciente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerPaciente(@PathVariable Long id) {
        service.inativarPaciente(id);
    }

    @PostMapping("/{id}/ficha")
    @ResponseStatus(HttpStatus.CREATED)
    public FichaMedica criarFicha(@PathVariable Long id, @Valid @RequestBody FichaMedica ficha) {
        return service.criarFicha(id, ficha);
    }

    @GetMapping("/{id}/ficha")
    public FichaMedica buscarFicha(@PathVariable Long id) {
        return service.buscarPorFicha(id);
    }

    @PutMapping("/{id}/ficha")
    public FichaMedica atualizarFicha(@PathVariable Long id, @Valid @RequestBody FichaMedica ficha) {
        return service.atualizarFicha(id, ficha);
    }

    @DeleteMapping("/{id}/ficha")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerFicha(@PathVariable Long id) {
        service.removerFicha(id);
    }

    @GetMapping("/status/{status}")
    public List<Paciente> listarPorStatus(@PathVariable StatusPaciente status) {
        return service.filtrarPorStatus(status);
    }

    @GetMapping("/buscar")
    public List<Paciente> buscarPorTermo(@RequestParam String termo) {
        return service.buscarPorNomeOuEmail(termo);
    }

    @GetMapping("/com-ficha")
    public List<Paciente> listarComFicha() {
        return service.listarComFicha();
    }

    @GetMapping("/sem-ficha")
    public List<Paciente> listarSemFicha() {
        return service.listarSemFicha();
    }

    @GetMapping("/sangue/{tipo}")
    public List<Paciente> listarPorTipoSanguineo(@PathVariable TipoSanguineo tipo) {
        return service.listarPorTipoSanguineo(tipo);
    }

    @PatchMapping("/{id}/ativar")
    public void ativarPaciente(@PathVariable Long id) {
        service.ativarPaciente(id);
    }

    @PatchMapping("/{id}/inativar")
    public void inativarPaciente(@PathVariable Long id) {
        service.inativarPaciente(id);
    }

    @PatchMapping("/{id}/suspender")
    public void suspenderPaciente(@PathVariable Long id) {
        service.suspenderPaciente(id);
    }

}