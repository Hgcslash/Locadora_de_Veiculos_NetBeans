package model;

import java.util.Date;

public class Veiculo {

    // Atributos que representam as colunas da tabela veiculo no banco
    private Long codigo;           // Chave primária
    private Integer anoFabricacao; // Ano que o carro foi fabricado
    private Date dataCadastro;     // Quando o veículo foi cadastrado no sistema
    private Boolean disponivel;    // true = pode ser locado, false = já está locado
    private String marca;          
                                   
    private String modelo;         
    private String placa;  // Placa do veículo

    public Veiculo() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public Integer getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(Integer anoFabricacao) { this.anoFabricacao = anoFabricacao; }

    public Date getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(Date dataCadastro) { this.dataCadastro = dataCadastro; }

    public Boolean getDisponivel() { return disponivel; }
    public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }

    // Getter e setter do campo marca
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
}