package com.financas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transacoes")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Descrição obrigatória")
    private String descricao;

    @NotNull(message = "Valor obrigatório")
    @Positive(message = "Valor deve ser positivo")
    @Column(precision = 15, scale = 2)
    private BigDecimal valor;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    @NotNull(message = "Data obrigatória")
    private LocalDate data;

    private String observacao;

    public Transacao() {}

    public Transacao(Long id, String descricao, BigDecimal valor, Tipo tipo,
                     Categoria categoria, LocalDate data, String observacao) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.categoria = categoria;
        this.data = data;
        this.observacao = observacao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public enum Tipo { RECEITA, DESPESA }

    public enum Categoria {
        SALARIO, FREELANCE, ALIMENTACAO, MORADIA,
        TRANSPORTE, SAUDE, EDUCACAO, LAZER, OUTRO
    }
}
