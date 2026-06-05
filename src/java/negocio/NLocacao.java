package negocio;

import java.util.List;
import model.Cliente;
import model.Locacao;
import model.Veiculo;
import persistencia.PCliente;
import persistencia.PLocacao;
import persistencia.PVeiculo;

public class NLocacao {

    // Instancia as camadas de persistência
    private PLocacao pLocacao = new PLocacao();
    private PVeiculo pVeiculo = new PVeiculo();
    private PCliente pCliente = new PCliente();
    private NVeiculo nVeiculo = new NVeiculo(); // Uso o NVeiculo para marcar disponibilidade

    // CADASTRAR - agora recebe o código do cliente também!
    public String cadastrar(Locacao locacao, Long codigoVeiculo, Long codigoCliente) {

        // Regra 1: Veículo precisa existir e estar disponível
        Veiculo veiculo = pVeiculo.buscarPorCodigo(codigoVeiculo);
        if (veiculo == null) return "Veículo não encontrado!";
        if (!veiculo.getDisponivel()) return "Veículo indisponível para locação!";

        // Regra 2: Cliente precisa existir
        Cliente cliente = pCliente.buscarPorCodigo(codigoCliente);
        if (cliente == null) return "Cliente não encontrado!";

        // Regra 3: Calcula o valor total aplicando o desconto percentual
        // Fórmula: subtotal = diária × dias
        //          total = subtotal - (subtotal × desconto / 100)
        double subtotal = locacao.getValorDiaria() * locacao.getQuantidadeDias();
        double desconto = locacao.getDesconto() != null ? locacao.getDesconto() : 0;
        double valorFinal = subtotal - (subtotal * desconto / 100);

        // Preenche os campos calculados no objeto locacao antes de salvar
        locacao.setValorTotal(valorFinal);
        locacao.setFinalizada(false); // Começa sempre como não finalizada
        locacao.setCliente(cliente);  // Associo o objeto cliente completo
        locacao.setVeiculo(veiculo);  // Associo o objeto veiculo completo

        pLocacao.cadastrar(locacao);

        // Após salvar, marco o veículo como indisponível para não locar duas vezes
        nVeiculo.marcarIndisponivel(codigoVeiculo);

        // Monto uma mensagem detalhada para o usuário ver o cálculo
        return String.format("Locação cadastrada! Subtotal: R$ %.2f | Desconto: %.0f%% | Total: R$ %.2f",
                subtotal, desconto, valorFinal);
    }

    public List<Locacao> listar() { return pLocacao.listar(); }

    public Locacao buscarPorCodigo(Long codigo) { return pLocacao.buscarPorCodigo(codigo); }

    // FINALIZAR - encerra a locação e libera o veículo
    public String finalizar(Long codigoLocacao, Long codigoVeiculo) {
        Locacao locacao = pLocacao.buscarPorCodigo(codigoLocacao);
        if (locacao == null) return "Locação não encontrada!";
        
        // Não deixa finalizar duas vezes
        if (locacao.getFinalizada()) return "Esta locação já foi finalizada!";
        
        locacao.setFinalizada(true);
        pLocacao.editar(locacao);
        
        // Libero o veículo para novas locações
        nVeiculo.marcarDisponivel(codigoVeiculo);
        return "Locação finalizada com sucesso!";
    }

    // EDITAR - agora recebe cliente e veículo também e recalcula o total
    public String editar(Locacao locacao, Long codigoCliente, Long codigoVeiculo) {
        
        // Busca os objetos completos pelo código recebido
        Cliente cliente = pCliente.buscarPorCodigo(codigoCliente);
        Veiculo veiculo = pVeiculo.buscarPorCodigo(codigoVeiculo);
        if (cliente == null) return "Cliente não encontrado!";
        if (veiculo == null) return "Veículo não encontrado!";

        // Recalculo o total com os novos valores informados na edição
        double subtotal = locacao.getValorDiaria() * locacao.getQuantidadeDias();
        double desconto = locacao.getDesconto() != null ? locacao.getDesconto() : 0;
        double valorFinal = subtotal - (subtotal * desconto / 100);

        locacao.setValorTotal(valorFinal);
        locacao.setCliente(cliente);
        locacao.setVeiculo(veiculo);
        pLocacao.editar(locacao);
        return "Locação editada com sucesso!";
    }

    // EXCLUIR
    public String excluir(Long codigo) {
        pLocacao.excluir(codigo);
        return "Locação excluída com sucesso!";
    }
}