package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import model.Veiculo;
import negocio.NVeiculo;
import util.Data;

@WebServlet(name = "CVeiculo", urlPatterns = {"/CVeiculo"})
public class CVeiculo extends HttpServlet {

    private NVeiculo nVeiculo = new NVeiculo();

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
                request.setAttribute("veiculos", nVeiculo.listar());

            } else if (acao.equals("cadastrar")) {
                Veiculo veiculo = new Veiculo();
                
                
                
                veiculo.setMarca(request.getParameter("marca"));
                
                veiculo.setModelo(request.getParameter("modelo"));
                veiculo.setPlaca(request.getParameter("placa"));
                veiculo.setAnoFabricacao(Integer.parseInt(request.getParameter("anoFabricacao")));
                veiculo.setDataCadastro(Data.formatarDataSQL(request.getParameter("dataCadastro")));
                mensagem = nVeiculo.cadastrar(veiculo);
                request.setAttribute("veiculos", nVeiculo.listar());

            } else if (acao.equals("buscar")) {
                Long codigo = Long.parseLong(request.getParameter("codigo"));
                request.setAttribute("veiculoEditar", nVeiculo.buscarPorCodigo(codigo));
                request.setAttribute("veiculos", nVeiculo.listar());

            } else if (acao.equals("editar")) {
                Veiculo veiculo = new Veiculo();
                veiculo.setCodigo(Long.parseLong(request.getParameter("codigo")));
                
                
                
                veiculo.setMarca(request.getParameter("marca"));
                
                veiculo.setModelo(request.getParameter("modelo"));
                veiculo.setPlaca(request.getParameter("placa"));
                veiculo.setAnoFabricacao(Integer.parseInt(request.getParameter("anoFabricacao")));
                veiculo.setDisponivel(Boolean.parseBoolean(request.getParameter("disponivel")));
                veiculo.setDataCadastro(Data.formatarDataSQL(request.getParameter("dataCadastro")));
                mensagem = nVeiculo.editar(veiculo);
                request.setAttribute("veiculos", nVeiculo.listar());

            } else if (acao.equals("excluir")) {
                mensagem = nVeiculo.excluir(Long.parseLong(request.getParameter("codigo")));
                request.setAttribute("veiculos", nVeiculo.listar());
            }

        } catch (ParseException e) {
            mensagem = "Erro no formato da data! Use dd/MM/yyyy.";
            request.setAttribute("veiculos", nVeiculo.listar());
        } catch (Exception e) {
            mensagem = "Erro inesperado: " + e.getMessage();
            request.setAttribute("veiculos", nVeiculo.listar());
            e.printStackTrace();
        }

        request.setAttribute("mensagem", mensagem);
        request.getRequestDispatcher("/listaVeiculo.jsp").forward(request, response);
    }
}