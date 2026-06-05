package model; // Essa classe faz parte do pacote model

import java.util.Date; // importa Date para trabalhar com datas

public class Cliente {

    // Aqui ficam os atributos da classe, cada um representa uma coluna da tabela cliente no banco
    private Long codigo;        // É a chave primária da tabela, o ID do cliente
    private String cpf;         // O CPF do cliente em formato texto
    private Date dataCadastro;  // esse aqui guarda quando o cliente foi cadastrado no sistema                    
    private Date dataNascimento; // calcular a idade corretamente pela data de nascimento               
    private Integer idade;       // A idade é calculada automaticamente pela NCliente
    private String nome;         // Nome completo do cliente
    private Boolean regular;     // true = cliente em dia, false = cliente irregular

    // Construtor vazio é obrigatório para que o Java consiga criar objetos dessa classe
    // sem precisar passar dados imediatamente
    public Cliente() {}

    // Getters e Setters - aprendi que eles são necessários porque os atributos
    // são "private", ou seja, não podem ser acessados diretamente de fora da classe
    // O getter serve para LER o valor e o setter para ALTERAR

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public Date getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(Date dataCadastro) { this.dataCadastro = dataCadastro; }

    // Getter e setter do campo novo que separei da dataCadastro
    public Date getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(Date dataNascimento) { this.dataNascimento = dataNascimento; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Boolean getRegular() { return regular; }
    public void setRegular(Boolean regular) { this.regular = regular; }
}