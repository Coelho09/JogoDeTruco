public class Time {
    private Jogador Jogador1;
    private Jogador Jogador2;
    private int Pontos;
    private int Jogos;
    private int Quedas;

    public Time(int p, int q, int j, String n1, String n2){
        Jogador1 = new Jogador(n1);
        Jogador2 = new Jogador(n2);
        Pontos = p;
        Quedas = q;
        Jogos = j;
    }

    public int getPontos(){return Pontos;}
    public int getQuedas(){return Quedas;}
    public Jogador getJogador1(){return Jogador1;}
    public Jogador getJogador2(){return Jogador2;}
    public int getJogos() {return Jogos;}
    public void setPontos(int pontos) {Pontos = pontos;}
    public void setQuedas(int quedas) {Quedas = quedas;}
    public void setJogos(int jogos) { Jogos = jogos;}

    public void verificarJogo(){
        if(this.getPontos() >= 12){
            System.out.println("O time de" + this.getJogador1().getNome()+ "ganhou o jogo");
            this.setJogos(this.getJogos() + 1);
        }
        if(this.getJogos() < 3){
            System.out.println("O time de" + this.getJogador2().getNome()+ "ganhou a queda");
            this.setQuedas(this.getQuedas() + 1);
        }
    }
}
