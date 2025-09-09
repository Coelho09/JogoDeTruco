import java.util.ArrayList;

public class Jogador {
    private ArrayList<Carta> mao;
    private String nome;

    public Jogador(String n){
        mao = new ArrayList<>();
        nome = n;
    }

    public void addCarta(Carta b){
        mao.add(b);
    }
    public void removerCarta(Carta a){
        mao.remove(a);
    }

    public ArrayList<Carta> getMao() {
        return mao;
    }

    public String getNome(){return nome;}
}
