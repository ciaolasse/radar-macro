package me.caio.radarmacro.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity(name = "tb_alerta")
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "indicador_id")
    private Indicador indicador;

    @Column(name = "data_referencia", nullable = false)
    private LocalDate dataReferencia;

    @Column(precision = 19, scale = 8)
    private BigDecimal variacao;

    @Column(nullable = false, length = 500)
    private String mensagem;

    @ManyToOne
    @JoinColumn(name = "investidor_id")
    private Investidor investidor;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Indicador getIndicador() { return indicador; }
    public void setIndicador(Indicador indicador) { this.indicador = indicador; }

    public LocalDate getDataReferencia() { return dataReferencia; }
    public void setDataReferencia(LocalDate dataReferencia) { this.dataReferencia = dataReferencia; }

    public BigDecimal getVariacao() { return variacao; }
    public void setVariacao(BigDecimal variacao) { this.variacao = variacao; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public Investidor getInvestidor() { return investidor; }
    public void setInvestidor(Investidor investidor) { this.investidor = investidor; }
}