package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import util.Conexao;

public class PCliente {

    // CADASTRAR - insere um novo cliente no banco
    public void cadastrar(Cliente cliente) {
        Connection con = Conexao.getConnection(); // Pego a conexão com o banco
        
        
        // Os "?" são os valores que vou preencher depois com o setXxx
        String sql = "INSERT INTO cliente (cpf, data_cadastro, data_nascimento, idade, nome, regular) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            
            // Substituo cada "?" pelo valor correspondente
            stmt.setString(1, cliente.getCpf());
            stmt.setDate(2, new java.sql.Date(cliente.getDataCadastro().getTime()));
            
            // Posição 3 agora é a data de nascimento - campo que separei
            stmt.setDate(3, new java.sql.Date(cliente.getDataNascimento().getTime()));
            
            stmt.setInt(4, cliente.getIdade());
            stmt.setString(5, cliente.getNome());
            stmt.setBoolean(6, cliente.getRegular());
            
            stmt.executeUpdate(); // Executa o INSERT no banco
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao cadastrar cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // LISTAR - busca todos os clientes do banco
    public List<Cliente> listar() {
        Connection con = Conexao.getConnection();
        List<Cliente> lista = new ArrayList<>(); // Lista que vai guardar os clientes
        String sql = "SELECT * FROM cliente ORDER BY nome"; // Ordeno por nome
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery(); // rs é o resultado da consulta
            
            // Percorro cada linha do resultado
            while (rs.next()) {
                Cliente c = new Cliente(); // Crio um objeto para cada linha
                
                c.setCodigo(rs.getLong("codigo"));
                c.setCpf(rs.getString("cpf"));
                c.setDataCadastro(rs.getDate("data_cadastro"));
                
                
                c.setDataNascimento(rs.getDate("data_nascimento"));
                
                c.setIdade(rs.getInt("idade"));
                c.setNome(rs.getString("nome"));
                c.setRegular(rs.getBoolean("regular"));
                
                lista.add(c); // Adiciono o cliente na lista
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao listar clientes: " + e.getMessage());
            e.printStackTrace();
        }
        return lista; // Retorno a lista completa
    }

    // BUSCAR POR CÓDIGO - busca um cliente específico pelo ID
    public Cliente buscarPorCodigo(Long codigo) {
        Connection con = Conexao.getConnection();
        Cliente c = null; // Começa nulo, caso não encontre nada
        String sql = "SELECT * FROM cliente WHERE codigo = ?";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1, codigo); // Substituo o "?" pelo código informado
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) { // Se encontrou algum resultado
                c = new Cliente();
                c.setCodigo(rs.getLong("codigo"));
                c.setCpf(rs.getString("cpf"));
                c.setDataCadastro(rs.getDate("data_cadastro"));
                c.setDataNascimento(rs.getDate("data_nascimento")); 
                c.setIdade(rs.getInt("idade"));
                c.setNome(rs.getString("nome"));
                c.setRegular(rs.getBoolean("regular"));
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao buscar cliente: " + e.getMessage());
            e.printStackTrace();
        }
        return c; // Retorna o cliente ou null se não encontrou
    }

    // EDITAR - atualiza os dados de um cliente existente
    public void editar(Cliente cliente) {
        Connection con = Conexao.getConnection();
        
        
        String sql = "UPDATE cliente SET cpf=?, data_cadastro=?, data_nascimento=?, idade=?, nome=?, regular=? WHERE codigo=?";
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, cliente.getCpf());
            stmt.setDate(2, new java.sql.Date(cliente.getDataCadastro().getTime()));
            stmt.setDate(3, new java.sql.Date(cliente.getDataNascimento().getTime())); // Campo novo
            stmt.setInt(4, cliente.getIdade());
            stmt.setString(5, cliente.getNome());
            stmt.setBoolean(6, cliente.getRegular());
            stmt.setLong(7, cliente.getCodigo()); // O WHERE usa o código para identificar qual atualizar
            
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao editar cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // EXCLUIR - remove um cliente do banco pelo ID
    public void excluir(Long codigo) {
        Connection con = Conexao.getConnection();
        String sql = "DELETE FROM cliente WHERE codigo = ?";
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1, codigo);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("ERRO ao excluir cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}