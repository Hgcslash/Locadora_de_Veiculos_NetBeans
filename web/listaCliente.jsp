<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Cliente, util.Data" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Clientes</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <a href="menu.jsp" class="btn btn-secondary mb-3">← Voltar ao Menu</a>
    <h2 class="mb-4">👤 Gerenciamento de Clientes</h2>

    <% String mensagem = (String) request.getAttribute("mensagem");
       if (mensagem != null && !mensagem.isEmpty()) { %>
        <div class="alert alert-info alert-dismissible fade show">
            <%= mensagem %>
            <button type="button" class="close" data-dismiss="alert">&times;</button>
        </div>
    <% } %>

    <% Cliente ce = (Cliente) request.getAttribute("clienteEditar"); %>

    <div class="card shadow mb-4">
        <div class="card-header bg-primary text-white">
            <%= ce != null ? "✏️ Editar Cliente" : "➕ Novo Cliente" %>
        </div>
        <div class="card-body">
            <form action="CCliente" method="post">
                <input type="hidden" name="acao" value="<%= ce != null ? "editar" : "cadastrar" %>">
                <% if (ce != null) { %>
                    <input type="hidden" name="codigo" value="<%= ce.getCodigo() %>">
                <% } %>

                <div class="form-row">
                    <div class="form-group col-md-4">
                        <label>Nome</label>
                        <input type="text" name="nome" class="form-control" required
                               value="<%= ce != null ? ce.getNome() : "" %>">
                    </div>
                    <div class="form-group col-md-3">
                        <label>CPF</label>
                        <!-- cpfMask aplica máscara automática 000.000.000-00 -->
                        <input type="text" name="cpf" id="cpf" class="form-control" required
                               placeholder="000.000.000-00" maxlength="14"
                               value="<%= ce != null ? ce.getCpf() : "" %>">
                    </div>
                    <div class="form-group col-md-2">
                        <label>Data de Nascimento</label>
                        <input type="text" name="dataNascimento" id="dataNascimento" class="form-control" required
                               placeholder="dd/MM/yyyy" maxlength="10"
                               value="<%= ce != null ? Data.formatarData(ce.getDataNascimento()) : "" %>">
                    </div>
                    <% if (ce != null) { %>
                    <div class="form-group col-md-2">
                        <label>Data de Cadastro</label>
                        <input type="text" name="dataCadastro" id="dataCadastroCliente" class="form-control" required
                               placeholder="dd/MM/yyyy" maxlength="10"
                               value="<%= ce != null ? Data.formatarData(ce.getDataCadastro()) : "" %>">
                    </div>
                    <% } %>
                    <div class="form-group col-md-1">
                        <label>Regular?</label>
                        <select name="regular" class="form-control">
                            <option value="true"  <%= (ce != null && ce.getRegular()) ? "selected" : "" %>>Sim</option>
                            <option value="false" <%= (ce != null && !ce.getRegular()) ? "selected" : "" %>>Não</option>
                        </select>
                    </div>
                </div>

                <button type="submit" class="btn btn-primary">
                    <%= ce != null ? "💾 Salvar" : "➕ Cadastrar" %>
                </button>
                <% if (ce != null) { %>
                    <a href="CCliente?acao=listar" class="btn btn-outline-secondary">✖ Cancelar</a>
                <% } %>
            </form>
        </div>
    </div>

    <div class="card shadow">
        <div class="card-header bg-dark text-white">📋 Lista de Clientes</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="thead-dark">
                    <tr>
                        <th>Código</th><th>Nome</th><th>CPF</th><th>Idade</th>
                        <th>Nascimento</th><th>Cadastro</th><th>Regular</th><th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <% List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
                       if (clientes != null && !clientes.isEmpty()) {
                           for (Cliente c : clientes) { %>
                    <tr>
                        <td><%= c.getCodigo() %></td>
                        <td><%= c.getNome() %></td>
                        <td><%= c.getCpf() %></td>
                        <td><%= c.getIdade() %></td>
                        <td><%= Data.formatarData(c.getDataNascimento()) %></td>
                        <td><%= Data.formatarData(c.getDataCadastro()) %></td>
                        <td><span class="badge <%= c.getRegular() ? "badge-success" : "badge-danger" %>">
                            <%= c.getRegular() ? "Sim" : "Não" %></span></td>
                        <td>
                            <a href="CCliente?acao=buscar&codigo=<%= c.getCodigo() %>" class="btn btn-sm btn-warning">✏️</a>
                            <a href="CCliente?acao=excluir&codigo=<%= c.getCodigo() %>" class="btn btn-sm btn-danger"
                               onclick="return confirm('Excluir cliente?')">🗑️</a>
                        </td>
                    </tr>
                    <% } } else { %>
                    <tr><td colspan="8" class="text-center text-muted">Nenhum cliente cadastrado.</td></tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
<script>
// Máscara automática de CPF: 000.000.000-00
document.getElementById('cpf').addEventListener('input', function(e) {
    let v = e.target.value.replace(/\D/g, '').substring(0, 11);
    if (v.length > 9) v = v.replace(/(\d{3})(\d{3})(\d{3})(\d{0,2})/, '$1.$2.$3-$4');
    else if (v.length > 6) v = v.replace(/(\d{3})(\d{3})(\d{0,3})/, '$1.$2.$3');
    else if (v.length > 3) v = v.replace(/(\d{3})(\d{0,3})/, '$1.$2');
    e.target.value = v;
});

// Máscara automática de data dd/MM/yyyy
function mascaraData(id) {
    document.getElementById(id).addEventListener('input', function(e) {
        let v = e.target.value.replace(/\D/g, '').substring(0, 8);
        if (v.length > 4) v = v.replace(/(\d{2})(\d{2})(\d{0,4})/, '$1/$2/$3');
        else if (v.length > 2) v = v.replace(/(\d{2})(\d{0,2})/, '$1/$2');
        e.target.value = v;
    });
}
mascaraData('dataNascimento');
<% if (ce != null) { %>mascaraData('dataCadastroCliente');<% } %>
</script>
</body>
</html>