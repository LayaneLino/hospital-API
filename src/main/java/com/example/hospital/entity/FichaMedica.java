package com.example.hospital.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "fichas_medicas")
public class FichaMedica {

    @Id
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoSanguineo tipoSanguineo;

    @Size(max = 500)
    @Column(length = 500)
    private String alergias;

    @Size(max = 500)
    @Column(length = 500)
    private String medicamentosUso;

    @Size(max = 1000)
    @Column(length = 1000)
    private String historicoDoencas;

    @Size(max = 1000)
    @Column(length = 1000)
    private String observacoesClinicas;

    @Column
    private LocalDateTime dataAtualizacao;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    @JsonBackReference
    private Paciente paciente;

    public FichaMedica() {
    }

    public FichaMedica(Long id, TipoSanguineo tipoSanguineo, String alergias, String medicamentosUso, String historicoDoencas, String observacoesClinicas, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.tipoSanguineo = tipoSanguineo;
        this.alergias = alergias;
        this.medicamentosUso = medicamentosUso;
        this.historicoDoencas = historicoDoencas;
        this.observacoesClinicas = observacoesClinicas;
        this.dataAtualizacao = dataAtualizacao;
    }

    @PrePersist
    @PreUpdate
    protected void dataAtualizacao() {
        this.dataAtualizacao = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoSanguineo getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(TipoSanguineo tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getMedicamentosUso() {
        return medicamentosUso;
    }

    public void setMedicamentosUso(String medicamentosUso) {
        this.medicamentosUso = medicamentosUso;
    }

    public String getHistoricoDoencas() {
        return historicoDoencas;
    }

    public void setHistoricoDoencas(String historicoDoencas) {
        this.historicoDoencas = historicoDoencas;
    }

    public String getObservacoesClinicas() {
        return observacoesClinicas;
    }

    public void setObservacoesClinicas(String observacoesClinicas) {
        this.observacoesClinicas = observacoesClinicas;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FichaMedica that = (FichaMedica) o;
        return Objects.equals(id, that.id) && tipoSanguineo == that.tipoSanguineo && Objects.equals(alergias, that.alergias) && Objects.equals(medicamentosUso, that.medicamentosUso) && Objects.equals(historicoDoencas, that.historicoDoencas) && Objects.equals(observacoesClinicas, that.observacoesClinicas) && Objects.equals(dataAtualizacao, that.dataAtualizacao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, tipoSanguineo, alergias, medicamentosUso, historicoDoencas, observacoesClinicas, dataAtualizacao);
    }

    @Override
    public String toString() {
        return "FichaMedica{" +
                "dataAtualizacao=" + dataAtualizacao +
                ", observacoesClinicas='" + observacoesClinicas + '\'' +
                ", historicoDoencas='" + historicoDoencas + '\'' +
                ", medicamentosUso='" + medicamentosUso + '\'' +
                ", alergias='" + alergias + '\'' +
                ", tipoSanguineo=" + tipoSanguineo +
                ", id=" + id +
                '}';
    }

}
