package me.caio.radarmacro.domain.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "tb_investidor")
public class Investidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "perfil_risco", nullable = false)
    private PerfilRisco perfilRisco;

    @OneToMany(mappedBy = "investidor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Aplicacao> aplicacoes = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "investidor_indicador",
            joinColumns = @JoinColumn(name = "investidor_id"),
            inverseJoinColumns = @JoinColumn(name = "indicador_id"))
    private List<Indicador> indicadoresAcompanhados = new ArrayList<>();

    @OneToMany(mappedBy = "investidor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Alerta> alertas = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public PerfilRisco getPerfilRisco() { return perfilRisco; }
    public void setPerfilRisco(PerfilRisco perfilRisco) { this.perfilRisco = perfilRisco; }

    public List<Aplicacao> getAplicacoes() { return aplicacoes; }
    public void setAplicacoes(List<Aplicacao> aplicacoes) { this.aplicacoes = aplicacoes; }

    public List<Indicador> getIndicadoresAcompanhados() { return indicadoresAcompanhados; }
    public void setIndicadoresAcompanhados(List<Indicador> indicadoresAcompanhados) { this.indicadoresAcompanhados = indicadoresAcompanhados; }

    public List<Alerta> getAlertas() { return alertas; }
    public void setAlertas(List<Alerta> alertas) { this.alertas = alertas; }
}