<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Locadora de Veículos</title>
    <!-- Bootstrap 4 via CDN -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        /* Fundo escuro na página do menu */
        body { background-color: #f8f9fa; }
        .card-menu {
            transition: transform 0.2s; /* Efeito de hover nos cards */
        }
        .card-menu:hover {
            transform: scale(1.05); /* Aumenta levemente ao passar o mouse */
        }
    </style>
</head>
<body>

<div class="container mt-5">

    <!-- Cabeçalho -->
    <div class="text-center mb-5">
        <h1 class="display-4">🚗 Locadora de Veículos</h1>
        <p class="lead text-muted">Selecione uma opção para continuar</p>
    </div>

    <!-- Cards de navegação -->
    <div class="row justify-content-center">

        <!-- Card Clientes -->
        <div class="col-md-3 mb-4">
            <a href="CCliente?acao=listar" class="text-decoration-none">
                <div class="card card-menu text-white bg-primary shadow">
                    <div class="card-body text-center py-4">
                        <h2>👤</h2>
                        <h5 class="card-title">Clientes</h5>
                        <p class="card-text small">Cadastrar e gerenciar clientes</p>
                    </div>
                </div>
            </a>
        </div>

        <!-- Card Veículos -->
        <div class="col-md-3 mb-4">
            <a href="CVeiculo?acao=listar" class="text-decoration-none">
                <div class="card card-menu text-white bg-success shadow">
                    <div class="card-body text-center py-4">
                        <h2>🚙</h2>
                        <h5 class="card-title">Veículos</h5>
                        <p class="card-text small">Cadastrar e gerenciar veículos</p>
                    </div>
                </div>
            </a>
        </div>

        <!-- Card Locações -->
        <div class="col-md-3 mb-4">
            <a href="CLocacao?acao=listar" class="text-decoration-none">
                <div class="card card-menu text-white bg-warning shadow">
                    <div class="card-body text-center py-4">
                        <h2>📋</h2>
                        <h5 class="card-title">Locações</h5>
                        <p class="card-text small">Registrar e gerenciar locações</p>
                    </div>
                </div>
            </a>
        </div>

    </div>
</div>

</body>
</html>