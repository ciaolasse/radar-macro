package me.caio.radarmacro.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity(name = "tb_aplicacao")
public class Aplicacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Column(name = "valor_principal", nullable = false, precision = 15, scale = 2)
    private BigDecimal valorPrincipal;

    /** 100 = 100% do CDI */
    @Column(name = "percentual_cdi", nullable = false, precision = 7, scale = 2)
    private BigDecimal percentualCdi;

    @Column(name = "data_aplicacao", nullable = false)
    private LocalDate dataAplicacao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "investidor_id")
    private Investidor investidor;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public BigDecimal getValorPrincipal() { return valorPrincipal; }
    public void setValorPrincipal(BigDecimal valorPrincipal) { this.valorPrincipal = valorPrincipal; }

    public BigDecimal getPercentualCdi() { return percentualCdi; }
    public void setPercentualCdi(BigDecimal percentualCdi) { this.percentualCdi = percentualCdi; }

    public LocalDate getDataAplicacao() { return dataAplicacao; }
    public void setDataAplicacao(LocalDate dataAplicacao) { this.dataAplicacao = dataAplicacao; }

    public Investidor getInvestidor() { return investidor; }
    public void setInvestidor(Investidor investidor) { this.investidor = investidor; }
}