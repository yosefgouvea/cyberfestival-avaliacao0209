package br.com.cyberfestival.model;

/*
 * Excecao criada por mim para o caso do ingresso duplicado.
 * Estende RuntimeException, ou seja, e unchecked: o compilador
 * nao exige try-catch, o erro so aparece quando o codigo roda.
 */
public class IngressoInvalidoException extends RuntimeException {

    public IngressoInvalidoException() {
        // super() chama o construtor da RuntimeException levando a mensagem.
        // E ela que vai voltar depois no getMessage() la no catch.
        super("Erro de Seguranca: Ingresso ja validado ou codigo duplicado!");
    }
}
