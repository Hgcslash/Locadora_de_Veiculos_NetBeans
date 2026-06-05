package negocio;

import java.util.List;
import model.Veiculo;
import persistencia.PVeiculo;

public class NVeiculo {

    // Instancia a camada de persistência
    private PVeiculo pVeiculo = new PVeiculo();

    // ===== CADASTRAR =====
    // Todo veículo começa disponível ao ser cadastrado
    public String cadastrar(Veiculo veiculo) {
        veiculo.setDisponivel(true); // REGRA: novo veículo sempre começa disponível
        pVeiculo.cadastrar(veiculo);
        return "Veículo cadastrado com sucesso!";
    }

    // ===== LISTAR =====
    public List<Veiculo> listar() {
        return pVeiculo.listar();
    }

    // ===== LISTAR APENAS DISPONÍVEIS =====
    // Útil para exibir somente veículos que podem ser locados
    public List<Veiculo> listarDisponiveis() {
        List<Veiculo> todos = pVeiculo.listar();
        List<Veiculo> disponiveis = new java.util.ArrayList<>();

        for (Veiculo v : todos) {
            if (v.getDisponivel()) { // Filtra apenas os disponíveis
                disponiveis.add(v);
            }
        }
        return disponiveis;
    }

    // ===== BUSCAR POR CÓDIGO =====
    public Veiculo buscarPorCodigo(Long codigo) {
        return pVeiculo.buscarPorCodigo(codigo);
    }

    // ===== EDITAR =====
    public String editar(Veiculo veiculo) {
        pVeiculo.editar(veiculo);
        return "Veículo editado com sucesso!";
    }

    // ===== EXCLUIR =====
    public String excluir(Long codigo) {
        pVeiculo.excluir(codigo);
        return "Veículo excluído com sucesso!";
    }

    // ===== MARCAR COMO INDISPONÍVEL =====
    // Chamado pela NLocacao ao iniciar uma locação
    public void marcarIndisponivel(Long codigoVeiculo) {
        Veiculo veiculo = pVeiculo.buscarPorCodigo(codigoVeiculo);
        if (veiculo != null) {
            veiculo.setDisponivel(false); // Bloqueia o veículo
            pVeiculo.editar(veiculo);     // Salva a alteração no banco
        }
    }

    // ===== MARCAR COMO DISPONÍVEL =====
    // Chamado pela NLocacao ao finalizar uma locação
    public void marcarDisponivel(Long codigoVeiculo) {
        Veiculo veiculo = pVeiculo.buscarPorCodigo(codigoVeiculo);
        if (veiculo != null) {
            veiculo.setDisponivel(true); // Libera o veículo
            pVeiculo.editar(veiculo);    // Salva a alteração no banco
        }
    }
}