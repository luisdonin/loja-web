package br.edu.utfpr.lojaweb.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

@Document(collection = "compras")
public class Compra {

    @Id
    private String id;
    private List<ItemCompra> itens;
    private BigDecimal valorTotal;
    private BigDecimal valorPagamento;
    private String cep;
    private Endereco endereco;
    private String status;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<ItemCompra> getItens() { return itens; }
    public void setItens(List<ItemCompra> itens) { this.itens = itens; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
    public BigDecimal getValorPagamento() { return valorPagamento; }
    public void setValorPagamento(BigDecimal valorPagamento) { this.valorPagamento = valorPagamento; }
    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}