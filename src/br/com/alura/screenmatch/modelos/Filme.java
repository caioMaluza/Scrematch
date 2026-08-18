public class Filme {
    String nome;
    int anoDeLancamento;
    boolean incluidoNoPlano;
    private double somaDasAvaliacao;
    private int totalDeAvaliacoes;
    int duracaoEmMinutos;

    int getTotalDeAvaliacoes(){
        return totalDeAvaliacoes;
    }

    void exibeFichaTecnica(){
        System.out.printf("""
         Nome do Filme:              %s
         Ano De Lançamento:          %s
         Incluido no seu plano:      %s
         Avaliaçao:                  %s
         Total de Avaliações:        %s
         Duração do filme (minutos): %s
         """, nome, anoDeLancamento, incluidoNoPlano, somaDasAvaliacao, totalDeAvaliacoes, duracaoEmMinutos);
    }

    void avalia(double nota){
        somaDasAvaliacao += nota;
        totalDeAvaliacoes++;
    }

    double pegaMedia() {
        return somaDasAvaliacao / totalDeAvaliacoes;
    }
}
