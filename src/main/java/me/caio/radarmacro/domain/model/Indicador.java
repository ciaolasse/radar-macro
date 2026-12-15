package me.caio.radarmacro.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity(name = "tb_indicador")
public class Indicador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_sgs", unique = true, nullable = false)
    private Integer codigoSgs;

    @Column(nullable = false)
    private String nome;

    private String unidade;

    @Column(name = "limiar_alerta", precision = 19, scale = 8)
    private BigDecimal limiarAlerta;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categoria categoria;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getCodigoSgs() { return codigoSgs; }
    public void setCodigoSgs(Integer codigoSgs) { this.codigoSgs = codigoSgs; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getUnidade() { return unidade; }
    public void setUnidade(String unidade) { this.unidade = unidade; }

    public BigDecimal getLimiarAlerta() { return limiarAlerta; }
    public void setLimiarAlerta(BigDecimal limiarAlerta) { this.limiarAlerta = limiarAlerta; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}