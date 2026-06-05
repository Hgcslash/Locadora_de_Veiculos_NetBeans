<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Locacao, model.Veiculo, model.Cliente, util.Data" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Locações</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <a href="menu.jsp" class="btn btn-secondary mb-3">← Voltar ao Menu</a>
    <h2 class="mb-4">📋 Gerenciamento de Locações</h2>

    <% String mensagem = (String) request.getAttribute("mensagem");
       if (mensagem != null && !mensagem.isEmpty()) { %>
        <div class="alert alert-info alert-dismissible fade show">
            <%= mensagem %>
            <button type="button" class="close" data-dismiss="alert">&times;</button>
        </div>
    <% } %>

    <% Locacao le = (Locacao) request.getAttribute("locacaoEditar");
       List<Veiculo> veiculosDisponiveis = (List<Veiculo>) request.getAttribute("veiculosDisponiveis");
       List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes"); %>

    <div class="card shadow mb-4">
        <div class="card-header bg-warning">
            <%= le != null ? "✏️ Editar Locação" : "➕ Nova Locação" %>
        </div>
        <div class="card-body">
            <form action="CLocacao" method="post">
                <input type="hidden" name="acao" value="<%= le != null ? "editar" : "cadastrar" %>">
                <% if (le != null) { %>
                    <input type="hidden" name="codigo" value="<%= le.getCodigo() %>">
                <% } %>

                <div class="form-row">
                    <!-- Cliente -->
                    <div class="form-group col-md-3">
                        <label>Cliente</label>
                        <select name="codigoCliente" class="form-control" required>
                            <option value="">Selecione...</option>
                            <% if (clientes != null) for (Cliente c : clientes) { %>
                                <option value="<%= c.getCodigo() %>"
                                    <%= (le != null && le.getCliente() != null && le.getCliente().getCodigo().equals(c.getCodigo())) ? "selected" : "" %>>
                                    <%= c.getNome() %>
                                </option>
                            <% } %>
                        </select>
                    </div>

                    <!-- Veículo — no cadastro só disponíveis, na edição todos -->
                    <div class="form-group col-md-3">
                        <label>Veículo</label>
                        <select name="codigoVeiculo" class="form-control" required>
                            <option value="">Selecione...</option>
                            <% if (le == null && veiculosDisponiveis != null) {
                                for (Veiculo v : veiculosDisponiveis) { %>
                                    <option value="<%= v.getCodigo() %>">
                                        <%= v.getMarca() %> <%= v.getModelo() %> — <%= v.getPlaca() %>
                                    </option>
                            <% } } else if (le != null && le.getVeiculo() != null) { %>
                                <option value="<%= le.getVeiculo().getCodigo() %>" selected>
                                    <%= le.getVeiculo().getMarca() %> <%= le.getVeiculo().getModelo() %> — <%= le.getVeiculo().getPlaca() %>
                                </option>
                            <% } %>
                        </select>
                    </div>

                    <!-- Data início -->
                    <div class="form-group col-md-2">
                        <label>Data Início</label>
                        <input type="text" name="dataInicio" id="dataInicioLocacao" class="form-control" required
                               placeholder="dd/MM/yyyy" maxlength="10"
                               value="<%= le != null ? Data.formatarData(le.getDataInicio()) : "" %>">
                    </div>

                    <!-- Quantidade dias -->
                    <div class="form-group col-md-1">
                        <label>Dias</label>
                        <input type="number" name="quantidadeDias" id="qtdDias" class="form-control" required min="1"
                               value="<%= le != null ? le.getQuantidadeDias() : "" %>" oninput="calcularTotal()">
                    </div>

                    <!-- Valor diária -->
                    <div class="form-group col-md-2">
                        <label>Diária (R$)</label>
                        <input type="number" step="0.01" name="valorDiaria" id="valorDiaria" class="form-control" required
                               placeholder="Ex: 150.00"
                               value="<%= le != null ? le.getValorDiaria() : "" %>" oninput="calcularTotal()">
                    </div>

                    <!-- Desconto % -->
                    <div class="form-group col-md-1">
                        <label>Desconto %</label>
                        <input type="number" step="0.01" name="desconto" id="desconto" class="form-control"
                               min="0" max="100" value="<%= le != null ? le.getDesconto() : "0" %>" oninput="calcularTotal()">
                    </div>

                    <!-- Valor total calculado automaticamente -->
                    <div class="form-group col-md-2">
                        <label>Total (R$)</label>
                        <input type="text" id="totalPreview" class="form-control" readonly
                               style="background:#e9ecef; font-weight:bold;"
                               value="<%= le != null ? String.format("%.2f", le.getValorTotal()) : "0,00" %>">
                    </div>

                    <% if (le != null) { %>
                    <div class="form-group col-md-2">
                        <label>Finalizada?</label>
                        <select name="finalizada" class="form-control">
                            <option value="false" <%= !le.getFinalizada() ? "selected" : "" %>>Não</option>
                            <option value="true"  <%= le.getFinalizada() ? "selected" : "" %>>Sim</option>
                        </select>
                    </div>
                    <% } %>
                </div>

                <button type="submit" class="btn btn-warning">
                    <%= le != null ? "💾 Salvar" : "➕ Registrar" %>
                </button>
                <% if (le != null) { %>
                    <a href="CLocacao?acao=listar" class="btn btn-outline-secondary">✖ Cancelar</a>
                <% } %>
            </form>
        </div>
    </div>

    <div class="card shadow">
        <div class="card-header bg-dark text-white">📋 Lista de Locações</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="thead-dark">
                    <tr>
                        <th>Cód</th><th>Cliente</th><th>Veículo</th><th>Início</th>
                        <th>Dias</th><th>Diária</th><th>Desconto</th><th>Total</th><th>Status</th><th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <% List<Locacao> locacoes = (List<Locacao>) request.getAttribute("locacoes");
                       if (locacoes != null && !locacoes.isEmpty()) {
                           for (Locacao l : locacoes) { %>
                    <tr>
                        <td><%= l.getCodigo() %></td>
                        <td><%= l.getCliente() != null ? l.getCliente().getNome() : "-" %></td>
                        <td><%= l.getVeiculo() != null ? l.getVeiculo().getMarca() + " " + l.getVeiculo().getModelo() + " (" + l.getVeiculo().getPlaca() + ")" : "-" %></td>
                        <td><%= Data.formatarData(l.getDataInicio()) %></td>
                        <td><%= l.getQuantidadeDias() %></td>
                        <td>R$ <%= String.format("%.2f", l.getValorDiaria()) %></td>
                        <td><%= l.getDesconto().intValue() %>%</td>
                        <td><strong>R$ <%= String.format("%.2f", l.getValorTotal()) %></strong></td>
                        <td>
                            <span class="badge <%= l.getFinalizada() ? "badge-secondary" : "badge-success" %>">
                                <%= l.getFinalizada() ? "Finalizada" : "Em andamento" %>
                            </span>
                        </td>
                        <td>
                            <a href="CLocacao?acao=buscar&codigo=<%= l.getCodigo() %>" class="btn btn-sm btn-warning">✏️</a>
                            <% if (!l.getFinalizada()) { %>
                                <a href="CLocacao?acao=finalizar&codigo=<%= l.getCodigo() %>&codigoVeiculo=<%= l.getVeiculo() != null ? l.getVeiculo().getCodigo() : 0 %>"
                                   class="btn btn-sm btn-success"
                                   onclick="return confirm('Finalizar locação?')">✅</a>
                            <% } %>
                            <a href="CLocacao?acao=excluir&codigo=<%= l.getCodigo() %>" class="btn btn-sm btn-danger"
                               onclick="return confirm('Excluir locação?')">🗑️</a>
                        </td>
                    </tr>
                    <% } } else { %>
                    <tr><td colspan="10" class="text-center text-muted">Nenhuma locação registrada.</td></tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
<script>
// Calcula total automaticamente enquanto o usuário digita
function calcularTotal() {
    let dias = parseFloat(document.getElementById('qtdDias').value) || 0;
    let diaria = parseFloat(document.getElementById('valorDiaria').value) || 0;
    let desconto = parseFloat(document.getElementById('desconto').value) || 0;
    let subtotal = dias * diaria;
    let total = subtotal - (subtotal * desconto / 100);
    document.getElementById('totalPreview').value = total.toFixed(2).replace('.', ',');
}

// Máscara de data
function mascaraData(id) {
    document.getElementById(id).addEventListener('input', function(e) {
        let v = e.target.value.replace(/\D/g, '').substring(0, 8);
        if (v.length > 4) v = v.replace(/(\d{2})(\d{2})(\d{0,4})/, '$1/$2/$3');
        else if (v.length > 2) v = v.replace(/(\d{2})(\d{0,2})/, '$1/$2');
        e.target.value = v;
    });
}
mascaraData('dataInicioLocacao');
</script>
</body>
</html>