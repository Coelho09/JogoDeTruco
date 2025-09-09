public class Carta {
    private String naipe;
    private String valor;
    private Manilha manilha;
    private Jogador jogador;

    public Carta(String n, String val, Manilha t){
        naipe = n;
        valor = val;
        manilha = t;
        jogador = new Jogador("");
    }

    public Carta(Carta d){
        naipe = d.naipe;
        valor = d.valor;
        manilha = d.manilha;
    }

    public String getNaipe() {return naipe;}
    public Manilha getManilha(){return  manilha;}
    public String getValor(){return valor;}
    public Jogador getJogador(){return jogador;}
    public int getValorInt() {
        if (this.getManilha() == Manilha.Não) {
            return switch (valor) {
                case "Dama" -> 8;
                case "Valete" -> 9;
                case "Rei" -> 10;
                case "As" -> 11;
                case "2" -> 12;
                case "3" -> 13;
                case "" -> 0;
                default -> (Integer.parseInt(valor));
            };
        } else {
            return switch (naipe) {
                case "Paus" -> 20;
                case "Copas" -> 19;
                case "Espadas" -> 18;
                case "Ouros" -> 17;
                default -> -1;
            };
        }
    }

    public void SetManilha(Manilha a){manilha = a;}
    public void SetValor(String a){valor = a;}
    public void SetNaipe(String a){naipe = a;}
    public void SetJogador(Jogador b) {jogador = b;}
}
