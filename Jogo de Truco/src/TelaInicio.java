import javax.swing.*;
import java.awt.*;

public class TelaInicio {
    private JLabel titulo;
    private JButton Jogar;
    private JButton Sair;
    private JFrame frame;
    private FundoPanel fundo;

    public TelaInicio(){
        frame = new JFrame("Jogo de Truco");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setSize(800, 800);
        frame.setLayout(new BorderLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        titulo = new JLabel("Jogo de Truco", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        fundo = new FundoPanel("bazpo59x0cpd.webp");
        fundo.setLayout(new BorderLayout());
        fundo.add(titulo, BorderLayout.NORTH);

        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(fundo, BorderLayout.CENTER);


        frame.setVisible(true);
    }

    public static void main(String[] args){
        new TelaInicio();
    }

}
