package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Locacao;
import model.Veiculo;
import util.Conexao;

public class PLocacao {

    
    public void cadastrar(Locacao locacao) {
        Connection con = Conexao.getConnection();
        
        
        // cliente_id e veiculo_id são as chaves estrangeiras que ligam as tabelas
        String sql = "INSERT INTO locacao (data_inicio, finalizada, quantidade_dias, valor_diaria, valor_total, desconto, cliente_id, veiculo_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDate(1, new java.sql.Date(locacao.getDataInicio().getTime()));
            stmt.setBoolean(2, locacao.getFinalizada());
            stmt.setInt(3, locacao.getQuantidadeDias());
            stmt.setDouble(4, locacao.getValorDiaria());  // Salva a diária para mostrar na edição
            stmt.setDouble(5, locacao.getValorTotal());   // Total já com desconto
            stmt.setDouble(6, locacao.getDesconto());     // Percentual de desconto
            
            // Para salvar o relacionamento, pega só o código do objeto cliente e veiculo
            stmt.setLong(7, locacao.getCliente().getCodigo());
            stmt.setLong(8, locacao.getVeiculo().getCodigo());
            
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao cadastrar locação: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // LISTAR - busca todas as locações com dados do cliente e veículo
    public List<Locacao> listar() {
        Connection con = Conexao.getConnection();
        List<Locacao> lista = new ArrayList<>();
        
        
        // LEFT JOIN garante que mesmo sem cliente ou veículo vinculado a locação aparece
        String sql = "SELECT l.*, c.nome as cliente_nome, v.marca, v.modelo, v.placa " +
                     "FROM locacao l " +
                     "LEFT JOIN cliente c ON l.cliente_id = c.codigo " +
                     "LEFT JOIN veiculo v ON l.veiculo_id = v.codigo " +
                     "ORDER BY l.data_inicio DESC";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Locacao l = new Locacao();
                l.setCodigo(rs.getLong("codigo"));
                l.setDataInicio(rs.getDate("data_inicio"));
                l.setFinalizada(rs.getBoolean("finalizada"));
                l.setQuantidadeDias(rs.getInt("quantidade_dias"));
                l.setValorDiaria(rs.getDouble("valor_diaria")); 
                l.setValorTotal(rs.getDouble("valor_total"));
                l.setDesconto(rs.getDouble("desconto")); 

                
                
                Cliente c = new Cliente();
                c.setCodigo(rs.getLong("cliente_id"));
                c.setNome(rs.getString("cliente_nome")); // Esse nome veio do JOIN
                l.setCliente(c);

                // Mesmo processo para o veículo
                Veiculo v = new Veiculo();
                v.setCodigo(rs.getLong("veiculo_id"));
                v.setMarca(rs.getString("marca"));   // Veio do JOIN
                v.setModelo(rs.getString("modelo")); // Veio do JOIN
                v.setPlaca(rs.getString("placa"));   // Veio do JOIN
                l.setVeiculo(v);

                lista.add(l);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao listar locações: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    // BUSCAR POR CÓDIGO - mesmo esquema do listar mas filtra pelo ID
    public Locacao buscarPorCodigo(Long codigo) {
        Connection con = Conexao.getConnection();
        Locacao l = null;
        
        // Uso o mesmo JOIN do listar, só adiciono o WHERE
        String sql = "SELECT loc.*, c.nome as cliente_nome, v.marca, v.modelo, v.placa " +
                     "FROM locacao loc " +
                     "LEFT JOIN cliente c ON loc.cliente_id = c.codigo " +
                     "LEFT JOIN veiculo v ON loc.veiculo_id = v.codigo " +
                     "WHERE loc.codigo = ?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1, codigo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                l = new Locacao();
                l.setCodigo(rs.getLong("codigo"));
                l.setDataInicio(rs.getDate("data_inicio"));
                l.setFinalizada(rs.getBoolean("finalizada"));
                l.setQuantidadeDias(rs.getInt("quantidade_dias"));
                l.setValorDiaria(rs.getDouble("valor_diaria"));
                l.setValorTotal(rs.getDouble("valor_total"));
                l.setDesconto(rs.getDouble("desconto"));

                Cliente c = new Cliente();
                c.setCodigo(rs.getLong("cliente_id"));
                c.setNome(rs.getString("cliente_nome"));
                l.setCliente(c);

                Veiculo v = new Veiculo();
                v.setCodigo(rs.getLong("veiculo_id"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setPlaca(rs.getString("placa"));
                l.setVeiculo(v);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao buscar locação: " + e.getMessage());
            e.printStackTrace();
        }
        return l;
    }

    
    public void editar(Locacao locacao) {
        Connection con = Conexao.getConnection();
        String sql = "UPDATE locacao SET data_inicio=?, finalizada=?, quantidade_dias=?, valor_diaria=?, valor_total=?, desconto=?, cliente_id=?, veiculo_id=? WHERE codigo=?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setDate(1, new java.sql.Date(locacao.getDataInicio().getTime()));
            stmt.setBoolean(2, locacao.getFinalizada());
            stmt.setInt(3, locacao.getQuantidadeDias());
            stmt.setDouble(4, locacao.getValorDiaria());
            stmt.setDouble(5, locacao.getValorTotal());
            stmt.setDouble(6, locacao.getDesconto());
            stmt.setLong(7, locacao.getCliente().getCodigo());
            stmt.setLong(8, locacao.getVeiculo().getCodigo());
            stmt.setLong(9, locacao.getCodigo()); // O WHERE garante que atualizo só esse registro
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao editar locação: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // EXCLUIR
    public void excluir(Long codigo) {
        Connection con = Conexao.getConnection();
        String sql = "DELETE FROM locacao WHERE codigo = ?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1, codigo);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao excluir locação: " + e.getMessage());
            e.printStackTrace();
        }
    }
}