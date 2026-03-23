package com.example.hospital.repository;

import com.example.hospital.entity.Paciente;
import com.example.hospital.entity.StatusPaciente;
import com.example.hospital.entity.TipoSanguineo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Optional<Paciente> findByCpf(String cpf);

    List<Paciente> findByStatusPaciente(StatusPaciente status);

    @Query("SELECT p FROM Paciente p LEFT JOIN FETCH p.fichaMedica WHERE p.id = :id")
    Optional<Paciente> findPacienteCompleto(@Param("id") Long id);

    List<Paciente> findByFichaMedicaIsNotNull();

    List<Paciente> findByFichaMedicaIsNull();

    @Query("SELECT p FROM Paciente p WHERE LOWER(p.nome) LIKE LOWER(CONCAT('%',:t,'%')) OR LOWER(p.email) LIKE LOWER(CONCAT('%',:t,'%'))")
    List<Paciente> buscarPorTermo(@Param("t") String termo);

    @Query("SELECT p FROM Paciente p JOIN p.fichaMedica f WHERE f.tipoSanguineo = :tipo")
    List<Paciente> findByTipoSanguineo(@Param("tipo") TipoSanguineo tipo);

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

}
