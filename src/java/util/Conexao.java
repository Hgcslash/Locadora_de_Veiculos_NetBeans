package util; // Define que esta classe pertence ao pacote "util" (utilitários do projeto)

import java.sql.Connection;      // Interface que representa a conexão com o banco de dados
import java.sql.DriverManager;   // Classe responsável por estabelecer a conexão com o banco
import java.sql.SQLException;    // Exceção lançada quando ocorre erro relacionado ao banco

public class Conexao {

    // ===== ATRIBUTO ESTÁTICO DE CONEXÃO =====
    // "static" significa que existe apenas UMA conexão compartilhada por toda a aplicação
    // "private" impede acesso direto de fora da classe
    // Começa como null (sem conexão) e só é criada quando necessário
    private static Connection connection = null;

    // ===== MÉTODO PRINCIPAL =====
    // "static" permite chamar Conexao.getConnection() sem precisar instanciar a classe
    // Retorna um objeto Connection pronto para executar comandos SQL
    public static Connection getConnection() {

        if (connection != null)
            // Se já existe uma conexão aberta, reutiliza ela (evita abrir várias conexões)
            return connection;
        else {
            try {
                // ===== CREDENCIAIS DO BANCO =====
                String user = "postgres";   
                String password = "2006"; 

                // ===== CARREGA O DRIVER JDBC DO POSTGRESQL =====
                Class.forName("org.postgresql.Driver");

                // ===== CRIA A CONEXÃO COM O BANCO =====
                connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/backend-locadora-henry",
                    user,
                    password
                );

            } catch (ClassNotFoundException e) {
                // Disparado se o arquivo .jar do driver PostgreSQL não estiver no projeto
                System.out.println("ERRO: Driver do PostgreSQL não encontrado!");
                e.printStackTrace();

            } catch (SQLException e) {
                // Disparado se os dados de conexão estiverem errados (senha, porta, nome do banco)
                System.out.println("ERRO: Falha ao conectar com o banco de dados!");
                e.printStackTrace();
            }

            // Se tudo ocorreu bem, retorna a conexão criada
            // Se houve erro, retorna null
            return connection;
        }
    }
}