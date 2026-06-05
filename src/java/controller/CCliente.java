package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import model.Cliente;
import negocio.NCliente;
import util.Data;

// Essa anotação diz ao GlassFish que quando a URL "/CCliente" for acessada
// esse Servlet deve ser chamado
@WebServlet(name = "CCliente", urlPatterns = {"/CCliente"})
public class CCliente extends HttpServlet {

    private NCliente nCliente = new NCliente();

    // doPost é chamado quando o formulário é enviado (método POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // Garante que acentos funcionem
        processar(request, response);
    }

    // doGet é chamado quando a URL é acessada diretamente no navegador
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        processar(request, response);
    }

    // Método central que decide o que fazer baseado no parâmetro "acao"
    private void processar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao"); // Le o que a tela enviou
        String mensagem = "";

        try {
            if (acao == null || acao.equals("listar")) {
                // Só lista os clientes sem fazer nada especial
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("cadastrar")) {
                Cliente cliente = new Cliente();
                cliente.setCpf(request.getParameter("cpf"));
                cliente.setNome(request.getParameter("nome"));
                cliente.setRegular(Boolean.parseBoolean(request.getParameter("regular")));
                
                
                // uso o método dataAtualFormatada() que retorna a data de hoje
                // e passa para o formatarDataSQL para converter para Date
                cliente.setDataCadastro(Data.formatarDataSQL(Data.dataAtualFormatada()));
                
                // A data de nascimento vem do formulário digitada pelo usuário
                cliente.setDataNascimento(Data.formatarDataSQL(request.getParameter("dataNascimento")));
                
                mensagem = nCliente.cadastrar(cliente);
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("buscar")) {
                // Busca o cliente para preencher o formulário de edição
                Long codigo = Long.parseLong(request.getParameter("codigo"));
                request.setAttribute("clienteEditar", nCliente.buscarPorCodigo(codigo));
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("editar")) {
                Cliente cliente = new Cliente();
                cliente.setCodigo(Long.parseLong(request.getParameter("codigo")));
                cliente.setCpf(request.getParameter("cpf"));
                cliente.setNome(request.getParameter("nome"));
                cliente.setRegular(Boolean.parseBoolean(request.getParameter("regular")));
                
                // Na edição ambas as datas podem ser alteradas pelo usuário
                cliente.setDataCadastro(Data.formatarDataSQL(request.getParameter("dataCadastro")));
                cliente.setDataNascimento(Data.formatarDataSQL(request.getParameter("dataNascimento")));
                
                mensagem = nCliente.editar(cliente);
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("excluir")) {
                mensagem = nCliente.excluir(Long.parseLong(request.getParameter("codigo")));
                request.setAttribute("clientes", nCliente.listar());
            }

        } catch (ParseException e) {
            // Esse erro acontece quando a data está em formato errado
            mensagem = "Erro no formato da data! Use dd/MM/yyyy.";
            request.setAttribute("clientes", nCliente.listar());
        } catch (Exception e) {
            mensagem = "Erro inesperado: " + e.getMessage();
            request.setAttribute("clientes", nCliente.listar());
            e.printStackTrace();
        }

        // Envio a mensagem para a tela exibir
        request.setAttribute("mensagem", mensagem);
        
        // Redireciono para o JSP que vai mostrar os dados
        request.getRequestDispatcher("/listaCliente.jsp").forward(request, response);
    }
}