package util; // Define que esta classe pertence ao pacote "util" (utilitários do projeto)

import java.text.DateFormat;         // Interface base para formatação de datas
import java.text.ParseException;     // Exceção lançada quando uma String não pode ser convertida em Date
import java.text.SimpleDateFormat;   // Implementação concreta para formatar/converter datas com padrões personalizados
import java.util.Calendar;           // Classe para manipulação de datas (somar dias, comparar, etc.)
import java.util.Date;               // Classe que representa um ponto no tempo (data + hora)
import java.util.GregorianCalendar;  // Implementação concreta do Calendar (calendário gregoriano padrão)

public class Data {

    // ===== MÉTODO 1: CALCULAR IDADE =====
    // Recebe uma data de nascimento e retorna a idade atual em anos
    // Usado para preencher o campo "idade" do Cliente automaticamente
    public static int calcularIdade(Date dataNascimento) {

        // Converte a data de nascimento para um objeto Calendar (permite comparações)
        Calendar dataCalendario = new GregorianCalendar();
        dataCalendario.setTime(dataNascimento);

        // Captura a data de hoje
        Calendar hoje = Calendar.getInstance();

        // Calcula a diferença de anos entre hoje e a data de nascimento
        int idade = hoje.get(Calendar.YEAR) - dataCalendario.get(Calendar.YEAR);

        // Avança a data de nascimento pela idade calculada para verificar se o aniversário já passou
        dataCalendario.add(Calendar.YEAR, idade);

        // Se o aniversário ainda não ocorreu este ano, subtrai 1 da idade
        if (hoje.before(dataCalendario)) {
            idade--;
        }

        return idade; // Retorna a idade correta em anos completos
    }

    // ===== MÉTODO 2: DATA ATUAL FORMATADA =====
    // Retorna a data de hoje como String no formato "dd/MM/yyyy"
    // Útil para preencher campos de data_cadastro automaticamente na tela
    public static String dataAtualFormatada() {
        DateFormat formatar = new SimpleDateFormat("dd/MM/yyyy"); // Define o padrão de formatação
        java.util.Date dataAtual = new java.util.Date();          // Captura a data/hora atual
        return formatar.format(dataAtual);                        // Converte para String formatada
    }

    // ===== MÉTODO 3: FORMATAR DATE → STRING =====
    // Converte um objeto Date em String legível no formato "dd/MM/yyyy"
    // Usado para exibir datas nas telas JSP (o JSP não exibe Date diretamente)
    public static String formatarData(Date parametro) {
        DateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");

        if (parametro != null)
            return formatar.format(parametro); // Converte e retorna a data formatada

        return null; // Se a data for nula, retorna null sem lançar erro
    }

    // ===== MÉTODO 4: FORMATAR STRING → DATE (para salvar no banco) =====
    // Converte uma String no formato "dd/MM/yyyy" em um objeto java.sql.Date
    // Necessário porque o banco PostgreSQL exige java.sql.Date, não java.util.Date
    // "throws ParseException" avisa que quem chamar este método deve tratar erro de formato inválido
    public static Date formatarDataSQL(String parametro) throws ParseException {
        DateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");

        if (!parametro.isEmpty()) {
            // 1. formatar.parse(parametro)     → converte String para java.util.Date
            // 2. .getTime()                    → pega os milissegundos dessa data
            // 3. new java.sql.Date(...)         → cria um Date compatível com o banco
            return new java.sql.Date(formatar.parse(parametro).getTime());
        }

        return null; // Se a String estiver vazia, retorna null
    }
}