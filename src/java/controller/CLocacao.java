package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import model.Locacao;
import negocio.NCliente;
import negocio.NLocacao;
import negocio.NVeiculo;
import util.Data;

@WebServlet(name = "CLocacao", urlPatterns = {"/CLocacao"})
public class CLocacao extends HttpServlet {

    private NLocacao nLocacao = new NLocacao();
    private NVeiculo nVeiculo = new NVeiculo();
    
    
    private NCliente nCliente = new NCliente();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        processar(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        processar(request, response);
    }

    private void processar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");
        String mensagem = "";

        try {
            if (acao == null || acao.equals("listar")) {
                request.setAttribute("locacoes", nLocacao.listar());
                request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
                
                // Envia a lista de clientes para o formulário mostrar no dropdown
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("cadastrar")) {
                Locacao locacao = new Locacao();
                
                // Le o código do veículo escolhido no dropdown
                Long codigoVeiculo = Long.parseLong(request.getParameter("codigoVeiculo"));
                
                
                Long codigoCliente = Long.parseLong(request.getParameter("codigoCliente"));
                
                locacao.setQuantidadeDias(Integer.parseInt(request.getParameter("quantidadeDias")));
                locacao.setValorDiaria(Double.parseDouble(request.getParameter("valorDiaria")));
                
                
                locacao.setDesconto(Double.parseDouble(request.getParameter("desconto")));
                
                locacao.setDataInicio(Data.formatarDataSQL(request.getParameter("dataInicio")));
                
                // Passa o codigoCliente para a camada de negócio também
                mensagem = nLocacao.cadastrar(locacao, codigoVeiculo, codigoCliente);
                
                request.setAttribute("locacoes", nLocacao.listar());
                request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("buscar")) {
                Long codigo = Long.parseLong(request.getParameter("codigo"));
                request.setAttribute("locacaoEditar", nLocacao.buscarPorCodigo(codigo));
                request.setAttribute("locacoes", nLocacao.listar());
                request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("finalizar")) {
                Long codigoLocacao = Long.parseLong(request.getParameter("codigo"));
                Long codigoVeiculo = Long.parseLong(request.getParameter("codigoVeiculo"));
                mensagem = nLocacao.finalizar(codigoLocacao, codigoVeiculo);
                request.setAttribute("locacoes", nLocacao.listar());
                request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("editar")) {
                Locacao locacao = new Locacao();
                locacao.setCodigo(Long.parseLong(request.getParameter("codigo")));
                locacao.setQuantidadeDias(Integer.parseInt(request.getParameter("quantidadeDias")));
                
                //  le o valor da diária para recalcular o total na edição
                locacao.setValorDiaria(Double.parseDouble(request.getParameter("valorDiaria")));
                
                // le o desconto para recalcular também
                locacao.setDesconto(Double.parseDouble(request.getParameter("desconto")));
                
                locacao.setFinalizada(Boolean.parseBoolean(request.getParameter("finalizada")));
                locacao.setDataInicio(Data.formatarDataSQL(request.getParameter("dataInicio")));
                
                // le os códigos de cliente e veículo para poder trocar na edição
                Long codigoCliente = Long.parseLong(request.getParameter("codigoCliente"));
                Long codigoVeiculo = Long.parseLong(request.getParameter("codigoVeiculo"));
                
                mensagem = nLocacao.editar(locacao, codigoCliente, codigoVeiculo);
                request.setAttribute("locacoes", nLocacao.listar());
                request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
                request.setAttribute("clientes", nCliente.listar());

            } else if (acao.equals("excluir")) {
                mensagem = nLocacao.excluir(Long.parseLong(request.getParameter("codigo")));
                request.setAttribute("locacoes", nLocacao.listar());
                request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
                request.setAttribute("clientes", nCliente.listar());
            }

        } catch (ParseException e) {
            mensagem = "Erro no formato da data! Use dd/MM/yyyy.";
            request.setAttribute("locacoes", nLocacao.listar());
            request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
            request.setAttribute("clientes", nCliente.listar());
        } catch (Exception e) {
            mensagem = "Erro inesperado: " + e.getMessage();
            request.setAttribute("locacoes", nLocacao.listar());
            request.setAttribute("veiculosDisponiveis", nVeiculo.listarDisponiveis());
            request.setAttribute("clientes", nCliente.listar());
            e.printStackTrace();
        }

        request.setAttribute("mensagem", mensagem);
        request.getRequestDispatcher("/listaLocacao.jsp").forward(request, response);
    }
}