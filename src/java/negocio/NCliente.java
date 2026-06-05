package negocio;

import java.util.List;
import model.Cliente;
import persistencia.PCliente;
import util.Data;

public class NCliente {

    // Instancio a camada de persistência para acessar o banco
    private PCliente pCliente = new PCliente();

    // CADASTRAR - aplica as regras de negócio antes de salvar
    public String cadastrar(Cliente cliente) {
        
        // Regra 1: CPF não pode estar duplicado no sistema
        if (cpfJaCadastrado(cliente.getCpf(), null))
            return "CPF já cadastrado no sistema!";
        
        // O método calcularIdade fica na classe utilitária Data
        int idade = Data.calcularIdade(cliente.getDataNascimento());
        cliente.setIdade(idade);
        
        pCliente.cadastrar(cliente); 
        return "Cliente cadastrado com sucesso!";
    }

    // LISTAR - apenas repassa para a persistência, sem regras especiais
    public List<Cliente> listar() { return pCliente.listar(); }

    // BUSCAR POR CÓDIGO - também repassa direto
    public Cliente buscarPorCodigo(Long codigo) { return pCliente.buscarPorCodigo(codigo); }

    // EDITAR - valida CPF e recalcula idade antes de salvar
    public String editar(Cliente cliente) {
        
        // Passo o código do próprio cliente para ignorá-lo na verificação de CPF
        // Sem isso, o cliente não conseguiria salvar com seu próprio CPF ao editar
        if (cpfJaCadastrado(cliente.getCpf(), cliente.getCodigo()))
            return "CPF já pertence a outro cliente!";
        
        // Recalculo a idade caso a data de nascimento tenha sido alterada
        int idade = Data.calcularIdade(cliente.getDataNascimento());
        cliente.setIdade(idade);
        
        pCliente.editar(cliente);
        return "Cliente editado com sucesso!";
    }

    // EXCLUIR
    public String excluir(Long codigo) {
        pCliente.excluir(codigo);
        return "Cliente excluído com sucesso!";
    }

    // Método auxiliar privado - verifica se o CPF já existe no banco
    // codigoAtual é null ao cadastrar, ou o código do cliente ao editar
    private boolean cpfJaCadastrado(String cpf, Long codigoAtual) {
        for (Cliente c : pCliente.listar()) {
            // Encontrou o CPF E não é o próprio cliente sendo editado
            if (c.getCpf().equals(cpf) && !c.getCodigo().equals(codigoAtual))
                return true; // CPF duplicado!
        }
        return false; // CPF disponível
    }
}