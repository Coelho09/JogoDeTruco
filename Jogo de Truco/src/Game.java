import java.util.Random;

public class Game {
    private Baralho baralho;
    private Time time1;
    private Time time2;
    private Vaza vaza;


    public Game(String j1, String j2, String j3, String j4, int p1, int p2, int q1, int q2){
        baralho = new Baralho();
        time1 = new Time(p1, q1, 0,  j1, j2);
        time2 = new Time(p2, q2, 0,  j3, j4);
        vaza = new Vaza();
    }

    public void JogarCarta(Carta a){
        vaza.adicionarMonte(a);
    }

    public void ContarPonto(int pontos){
        Carta m = vaza.maior();
        if (m.getJogador() == time1.getJogador1()){
            time1.setPontos(time1.getPontos() + pontos);
            time1.verificarJogo();
        } else if(m.getJogador() == time1.getJogador2()){
            time1.setPontos(time1.getPontos() + pontos);
            time1.verificarJogo();
        } else if(m.getJogador() == time2.getJogador1()){
            time2.setPontos(time2.getPontos() + pontos);
            time2.verificarJogo();
        } else{
            time2.setPontos(time2.getPontos() + pontos);
            time2.verificarJogo();
        }
    }

    public void entregarCartas(){
        Random random = new Random();
        for(int j = 0; j < 2; j++) {
            if(time1.getJogador1().getMao().size() <= 3){
            for (int i = 0; i < 3; i++) {
                int indiceAleatorio = random.nextInt(baralho.getCartas().size());
                Carta b = new Carta(baralho.getCartas().get(indiceAleatorio));
                b.SetJogador(time1.getJogador1());
                time1.getJogador1().addCarta(b);
                }
            } else {
                for (int i = 0; i < 3; i++) {
                    int indiceAleatorio = random.nextInt(baralho.getCartas().size());
                    Carta b = new Carta(baralho.getCartas().get(indiceAleatorio));
                    b.SetJogador(time1.getJogador2());
                    time1.getJogador2().addCarta(b);
                }
            }


            for(int l = 0; l < 2; l++) {
                if(time2.getJogador1().getMao().size() <= 3){
                    for (int i = 0; i < 3; i++) {
                        int indiceAleatorio2 = random.nextInt(baralho.getCartas().size());
                        Carta c = new Carta(baralho.getCartas().get(indiceAleatorio2));
                        c.SetJogador(time2.getJogador1());
                        time2.getJogador1().addCarta(c);
                    }
                } else {
                    for (int i = 0; i < 3; i++) {
                        int indiceAleatorio2 = random.nextInt(baralho.getCartas().size());
                        Carta c = new Carta(baralho.getCartas().get(indiceAleatorio2));
                        c.SetJogador(time2.getJogador2());
                        time2.getJogador2().addCarta(c);
                    }
                }
            }
        }
    }
}

