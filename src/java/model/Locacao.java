package model;

import java.util.Date;

public class Locacao {

    // Atributos que representam as colunas da tabela locacao no banco
    private Long codigo;
    private Date dataInicio;       // Quando a locação começou
    private Boolean finalizada;    // true = locação encerrada, false = ainda ativa

    private Integer quantidadeDias; // Quantos dias o cliente vai ficar com o veículo

    
    private Double valorDiaria;    // O preço por dia da locação
                                   // antes não salvava isso e não conseguia mostrar na edição
    private Double valorTotal;     // Valor final já com desconto aplicado
    private Double desconto;       // Percentual de desconto (ex: 10 = 10%)
                                   // também é NOVO, implementei para dar desconto

    
    
    
    private Cliente cliente;  // Referência ao objeto Cliente completo
    private Veiculo veiculo;  // Referência ao objeto Veiculo completo

    public Locacao() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }

    public Boolean getFinalizada() { return finalizada; }
    public void setFinalizada(Boolean finalizada) { this.finalizada = finalizada; }

    public Integer getQuantidadeDias() { return quantidadeDias; }
    public void setQuantidadeDias(Integer quantidadeDias) { this.quantidadeDias = quantidadeDias; }

    // Getters e setters dos campos novos
    public Double getValorDiaria() { return valorDiaria; }
    public void setValorDiaria(Double valorDiaria) { this.valorDiaria = valorDiaria; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public Double getDesconto() { return desconto; }
    public void setDesconto(Double desconto) { this.desconto = desconto; }

    // Getters e setters dos relacionamentos
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }
}