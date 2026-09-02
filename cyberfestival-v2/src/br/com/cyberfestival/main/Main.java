package br.com.cyberfestival.main;

import br.com.cyberfestival.model.Bilheteria;
import br.com.cyberfestival.model.Ingresso;
import br.com.cyberfestival.model.IngressoInvalidoException;

/*
 * Simulacao do dia de venda: duas vendas boas, uma fraudada e o fechamento.
 */
public class Main {

    public static void main(String[] args) {

        // sobe o motor de vendas
        Bilheteria caixa = new Bilheteria();

        // ingressos legitimos
        Ingresso vip = new Ingresso("A-01", "VIP", 500.00);
        Ingresso pista = new Ingresso("A-02", "PISTA", 200.00);

        // ingresso do cambista: repete o codigo A-01
        Ingresso clonado = new Ingresso("A-01", "PISTA", 200.00);

        // essas duas passam, os codigos ainda nao estao no mapa
        caixa.venderIngresso(vip);
        caixa.venderIngresso(pista);
        System.out.println("Vendas confirmadas: A-01 e A-02");

        /*
         * Aqui o try-catch e obrigatorio para o programa nao morrer.
         * O metodo lanca a excecao, o catch intercepta e imprime so o texto.
         */
        try {
            caixa.venderIngresso(clonado);
            System.out.println("Passou o clone - regra falhou");
        } catch (IngressoInvalidoException erro) {
            System.out.println("ALERTA: " + erro.getMessage());
        }

        // fechamento pela Stream: soma so o VIP, entao deve sair 500.0
        double receita = caixa.calcularReceitaVIP();
        System.out.println("Receita VIP: " + receita);
    }
}
