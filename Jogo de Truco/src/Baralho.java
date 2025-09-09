import java.util.ArrayList;
import java.util.NavigableMap;

public class Baralho {
    ArrayList<Carta> cartas;

    public Baralho(){
        cartas = new ArrayList<>();

        String[] naipes = {"Paus", "Copas", "Espadas", "Ouros"};
        String[] valores = {"4", "5", "6", "7", "Dama", "Valete", "Rei", "As", "2", "3"};

        for(String n : naipes){
            for(String v : valores){
                cartas.add(new Carta(n, v, Manilha.Não));
            }
        }

        ArrayList<Carta> manilhas = new ArrayList<>();
        manilhas.add(new Carta("Paus","4",Manilha.Sim));
        manilhas.add(new Carta("Copas","7",Manilha.Sim));
        manilhas.add(new Carta("Espadas","As",Manilha.Sim));
        manilhas.add(new Carta("Ouros","7",Manilha.Sim));

        for(Carta m : manilhas){
            for(Carta c : cartas){
            if(m.getNaipe().equals(c.getNaipe()) && m.getValor() == c.getValor()){
                c.SetManilha(Manilha.Sim);
                }
            }
        }
    }

    public ArrayList<Carta> getCartas(){return cartas;}
    public void Embaralhar(){
        java.util.Collections.shuffle(cartas);
    }
}

