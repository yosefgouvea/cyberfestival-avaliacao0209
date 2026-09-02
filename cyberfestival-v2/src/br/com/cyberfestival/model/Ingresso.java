package br.com.cyberfestival.model;

/*
 * Modelo do ingresso. E so um objeto de dados: guarda as 3 informacoes
 * e devolve quando alguem pedir. Toda a regra de negocio fica na Bilheteria.
 */
public class Ingresso {

    // private = ninguem de fora mexe direto nesses campos (encapsulamento)
    private String codigoId; // identificador unico, o "QR Code" do ingresso
    private String tipo;     // VIP ou PISTA
    private double valor;    // preco pago

    // Construtor: obriga passar os 3 dados na criacao do objeto.
    // O "this" serve para diferenciar o campo da classe do parametro recebido.
    public Ingresso(String codigoId, String tipo, double valor) {
        this.codigoId = codigoId;
        this.tipo = tipo;
        this.valor = valor;
    }

    // So getters. Nao coloquei setter de proposito: depois de vendido,
    // o ingresso nao pode ter codigo nem preco alterado.
    public String getCodigoId() {
        return codigoId;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }
}
