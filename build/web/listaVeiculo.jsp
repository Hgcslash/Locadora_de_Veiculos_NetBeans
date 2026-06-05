<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Veiculo, util.Data" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Veículos</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <a href="menu.jsp" class="btn btn-secondary mb-3">← Voltar ao Menu</a>
    <h2 class="mb-4">🚙 Gerenciamento de Veículos</h2>

    <% String mensagem = (String) request.getAttribute("mensagem");
       if (mensagem != null && !mensagem.isEmpty()) { %>
        <div class="alert alert-info alert-dismissible fade show">
            <%= mensagem %>
            <button type="button" class="close" data-dismiss="alert">&times;</button>
        </div>
    <% } %>

    <% Veiculo ve = (Veiculo) request.getAttribute("veiculoEditar"); %>

    <div class="card shadow mb-4">
        <div class="card-header bg-success text-white">
            <%= ve != null ? "✏️ Editar Veículo" : "➕ Novo Veículo" %>
        </div>
        <div class="card-body">
            <form action="CVeiculo" method="post">
                <input type="hidden" name="acao" value="<%= ve != null ? "editar" : "cadastrar" %>">
                <% if (ve != null) { %>
                    <input type="hidden" name="codigo" value="<%= ve.getCodigo() %>">
                <% } %>

                <div class="form-row">
                    <div class="form-group col-md-3">
                        <label>Marca</label>
                        <input type="text" name="marca" class="form-control" required
                               placeholder="Ex: Toyota"
                               value="<%= ve != null ? ve.getMarca() : "" %>">
                    </div>
                    <div class="form-group col-md-3">
                        <label>Modelo</label>
                        <input type="text" name="modelo" class="form-control" required
                               value="<%= ve != null ? ve.getModelo() : "" %>">
                    </div>
                    <div class="form-group col-md-2">
                        <label>Placa</label>
                        <input type="text" name="placa" class="form-control" required
                               placeholder="ABC-1234"
                               value="<%= ve != null ? ve.getPlaca() : "" %>">
                    </div>
                    <div class="form-group col-md-2">
                        <label>Ano Fabricação</label>
                        <input type="number" name="anoFabricacao" class="form-control" required
                               value="<%= ve != null ? ve.getAnoFabricacao() : "" %>">
                    </div>
                    <div class="form-group col-md-2">
                        <label>Data Cadastro</label>
                        <input type="text" name="dataCadastro" id="dataCadastroVeiculo" class="form-control" required
                               placeholder="dd/MM/yyyy" maxlength="10"
                               value="<%= ve != null ? Data.formatarData(ve.getDataCadastro()) : "" %>">
                    </div>
                    <% if (ve != null) { %>
                    <div class="form-group col-md-2">
                        <label>Disponível?</label>
                        <select name="disponivel" class="form-control">
                            <option value="true"  <%= ve.getDisponivel() ? "selected" : "" %>>Sim</option>
                            <option value="false" <%= !ve.getDisponivel() ? "selected" : "" %>>Não</option>
                        </select>
                    </div>
                    <% } %>
                </div>

                <button type="submit" class="btn btn-success">
                    <%= ve != null ? "💾 Salvar" : "➕ Cadastrar" %>
                </button>
                <% if (ve != null) { %>
                    <a href="CVeiculo?acao=listar" class="btn btn-outline-secondary">✖ Cancelar</a>
                <% } %>
            </form>
        </div>
    </div>

    <div class="card shadow">
        <div class="card-header bg-dark text-white">📋 Lista de Veículos</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="thead-dark">
                    <tr>
                        <th>Código</th><th>Marca</th><th>Modelo</th><th>Placa</th>
                        <th>Ano</th><th>Cadastro</th><th>Disponível</th><th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <% List<Veiculo> veiculos = (List<Veiculo>) request.getAttribute("veiculos");
                       if (veiculos != null && !veiculos.isEmpty()) {
                           for (Veiculo v : veiculos) { %>
                    <tr>
                        <td><%= v.getCodigo() %></td>
                        <td><%= v.getMarca() %></td>
                        <td><%= v.getModelo() %></td>
                        <td><%= v.getPlaca() %></td>
                        <td><%= v.getAnoFabricacao() %></td>
                        <td><%= Data.formatarData(v.getDataCadastro()) %></td>
                        <td><span class="badge <%= v.getDisponivel() ? "badge-success" : "badge-danger" %>">
                            <%= v.getDisponivel() ? "Sim" : "Não" %></span></td>
                        <td>
                            <a href="CVeiculo?acao=buscar&codigo=<%= v.getCodigo() %>" class="btn btn-sm btn-warning">✏️</a>
                            <a href="CVeiculo?acao=excluir&codigo=<%= v.getCodigo() %>" class="btn btn-sm btn-danger"
                               onclick="return confirm('Excluir veículo?')">🗑️</a>
                        </td>
                    </tr>
                    <% } } else { %>
                    <tr><td colspan="8" class="text-center text-muted">Nenhum veículo cadastrado.</td></tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
<script>
function mascaraData(id) {
    document.getElementById(id).addEventListener('input', function(e) {
        let v = e.target.value.replace(/\D/g, '').substring(0, 8);
        if (v.length > 4) v = v.replace(/(\d{2})(\d{2})(\d{0,4})/, '$1/$2/$3');
        else if (v.length > 2) v = v.replace(/(\d{2})(\d{0,2})/, '$1/$2');
        e.target.value = v;
    });
}
mascaraData('dataCadastroVeiculo');
</script>
</body>
</html>