package br.com.cyberfestival.model;

import java.util.HashMap;
import java.util.Map;

/*
 * Onde fica a regra do negocio: registra venda e fecha o caixa do VIP.
 */
public class Bilheteria {

    /*
     * Map = estrutura de chave/valor. Usei aqui porque preciso saber
     * rapido se um codigo ja foi vendido, e a consulta pela chave no
     * HashMap e direta (nao percorre a colecao inteira como numa List).
     * chave -> codigoId | valor -> o proprio Ingresso
     */
    private Map<String, Ingresso> ingressosVendidos = new HashMap<>();

    public void venderIngresso(Ingresso ingresso) {
        // pergunta ao mapa se essa chave ja existe
        boolean jaVendido = ingressosVendidos.containsKey(ingresso.getCodigoId());

        // se existe, e tentativa de cambista: interrompe o metodo aqui
        if (jaVendido) {
            throw new IngressoInvalidoException();
        }

        // chave livre, entao guarda o ingresso indexado pelo codigo
        ingressosVendidos.put(ingresso.getCodigoId(), ingresso);
    }

    /*
     * Receita apenas dos VIPs, montada em cadeia de Stream.
     * Nao tem for nem if aqui: quem faz o papel do if e o filter.
     */
    public double calcularReceitaVIP() {
        return ingressosVendidos.values()   // 1) so os valores do mapa, sem as chaves
                .stream()                    // 2) vira um fluxo de Ingresso
                .filter(t -> "VIP".equals(t.getTipo())) // 3) deixa passar so o tipo VIP
                .mapToDouble(Ingresso::getValor)        // 4) troca o objeto pelo double do valor
                .sum();                      // 5) terminal: soma e devolve o total
    }
}
