package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Veiculo;
import util.Conexao;

public class PVeiculo {

    // CADASTRAR - insere um novo veículo no banco
    public void cadastrar(Veiculo veiculo) {
        Connection con = Conexao.getConnection();
        
        
        String sql = "INSERT INTO veiculo (ano_fabricacao, data_cadastro, disponivel, marca, modelo, placa) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, veiculo.getAnoFabricacao());
            stmt.setDate(2, new java.sql.Date(veiculo.getDataCadastro().getTime()));
            stmt.setBoolean(3, veiculo.getDisponivel());
            stmt.setString(4, veiculo.getMarca()); // Campo novo! Salva a marca no banco
            stmt.setString(5, veiculo.getModelo());
            stmt.setString(6, veiculo.getPlaca());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao cadastrar veículo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // LISTAR - busca todos os veículos do banco
    public List<Veiculo> listar() {
        Connection con = Conexao.getConnection();
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM veiculo ORDER BY modelo";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Veiculo v = new Veiculo();
                v.setCodigo(rs.getLong("codigo"));
                v.setAnoFabricacao(rs.getInt("ano_fabricacao"));
                v.setDataCadastro(rs.getDate("data_cadastro"));
                v.setDisponivel(rs.getBoolean("disponivel"));
                v.setMarca(rs.getString("marca")); 
                v.setModelo(rs.getString("modelo"));
                v.setPlaca(rs.getString("placa"));
                lista.add(v);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao listar veículos: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    // BUSCAR POR CÓDIGO
    public Veiculo buscarPorCodigo(Long codigo) {
        Connection con = Conexao.getConnection();
        Veiculo v = null;
        String sql = "SELECT * FROM veiculo WHERE codigo = ?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1, codigo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                v = new Veiculo();
                v.setCodigo(rs.getLong("codigo"));
                v.setAnoFabricacao(rs.getInt("ano_fabricacao"));
                v.setDataCadastro(rs.getDate("data_cadastro"));
                v.setDisponivel(rs.getBoolean("disponivel"));
                v.setMarca(rs.getString("marca")); 
                v.setModelo(rs.getString("modelo"));
                v.setPlaca(rs.getString("placa"));
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao buscar veículo: " + e.getMessage());
            e.printStackTrace();
        }
        return v;
    }

    // EDITAR - atualiza um veículo existente
    public void editar(Veiculo veiculo) {
        Connection con = Conexao.getConnection();
        
        // Adicionei "marca" no UPDATE também para não perder o valor na edição
        String sql = "UPDATE veiculo SET ano_fabricacao=?, data_cadastro=?, disponivel=?, marca=?, modelo=?, placa=? WHERE codigo=?";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, veiculo.getAnoFabricacao());
            stmt.setDate(2, new java.sql.Date(veiculo.getDataCadastro().getTime()));
            stmt.setBoolean(3, veiculo.getDisponivel());
            stmt.setString(4, veiculo.getMarca()); 
            stmt.setString(5, veiculo.getModelo());
            stmt.setString(6, veiculo.getPlaca());
            stmt.setLong(7, veiculo.getCodigo());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao editar veículo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // EXCLUIR
    public void excluir(Long codigo) {
        Connection con = Conexao.getConnection();
        String sql = "DELETE FROM veiculo WHERE codigo = ?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1, codigo);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao excluir veículo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}