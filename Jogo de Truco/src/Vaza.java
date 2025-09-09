import java.util.ArrayList;

public class Vaza {
    private ArrayList<Carta> monte;

    public Vaza(){
        monte = new ArrayList<>();
    }


    public Carta maior(){
        Carta aux = new Carta("","",Manilha.Não);
        for(Carta a : monte){
            if(a.getValorInt() > aux.getValorInt()){
                aux.SetManilha(a.getManilha());
                aux.SetValor(a.getValor());
                aux.SetNaipe(a.getNaipe());
            }
        }
        return aux;
    }

    public void adicionarMonte(Carta a){
        monte.add(a);
    }

}
