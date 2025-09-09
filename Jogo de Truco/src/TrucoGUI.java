import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;

public class TrucoGUI {
    private JFrame frame;
    private JTextField Jogador1;
    private JTextField Jogador2;
    private JTextField Jogador3;
    private JTextField Jogador4;
    private JTextField TentosTF;
    private JTextField QuedasTF;
    private JTextField Tentos2TF;
    private JTextField Quedas2TF;
    private JPanel southPanel;
    private JPanel centerPanel;
    private JLabel Time1;
    private JLabel Time2;
    private JLabel TentosLbl;
    private JLabel QuedasLbl;
    private JLabel Tentos2Lbl;
    private JLabel Quedas2Lbl;
    private JButton salvar;
    private JButton limpar;
    private JButton carregar;
    private JButton OK;
    private Scanner scanner = new Scanner(System.in);

    public TrucoGUI(){
        frame = new JFrame("JogoDeTruco");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(400,400);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout(3,3));

        Jogador1 = new JTextField(16);
        Jogador2 = new JTextField(16);
        Jogador3 = new JTextField(16);
        Jogador4 = new JTextField(16);
        TentosTF = new JTextField(5);
        QuedasTF = new JTextField(5);
        Tentos2TF = new JTextField(5);
        Quedas2TF = new JTextField(5);

        TentosLbl = new JLabel("Tentos:");
        QuedasLbl = new JLabel("Quedas:");
        Tentos2Lbl = new JLabel("Tentos:");
        Quedas2Lbl = new JLabel("Quedas:");
        Time1 = new JLabel("Time 1:");
        Time2 = new JLabel("Time 2:");

        southPanel = new JPanel();
        centerPanel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        salvar = new JButton("Salvar");
        limpar = new JButton("Limpar");
        carregar = new JButton("Carregar");
        OK = new JButton("OK");

        southPanel.setLayout(new FlowLayout());

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        centerPanel.add(Time1, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 0.0;
        centerPanel.add(Jogador1, gbc);

        gbc.gridx = 2;
        centerPanel.add(Jogador2, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        centerPanel.add(TentosLbl, gbc);

        gbc.gridy = 2;
        gbc.gridx = 1;
        centerPanel.add(TentosTF, gbc);

        gbc.gridy = 2;
        gbc.gridx = 2;
        centerPanel.add(QuedasLbl, gbc);

        gbc.gridy = 2;
        gbc.gridx = 3;
        centerPanel.add(QuedasTF, gbc);

        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.gridx = 0;
        gbc.gridwidth = 4;
        centerPanel.add(new JPanel(), gbc);
        gbc.gridy = 4;
        centerPanel.add(new JPanel(), gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        centerPanel.add(Time2, gbc);


        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        centerPanel.add(Jogador3, gbc);

        gbc.gridy = 6;
        gbc.gridx = 2;
        centerPanel.add(Jogador4, gbc);
        gbc.gridwidth = 1;

        gbc.gridy = 7;
        gbc.gridx = 0;
        centerPanel.add(Tentos2Lbl, gbc);

        gbc.gridy = 7;
        gbc.gridx = 1;
        centerPanel.add(Tentos2TF, gbc);

        gbc.gridx = 2;
        centerPanel.add(Quedas2Lbl, gbc);

        gbc.gridx = 3;
        centerPanel.add(Quedas2TF, gbc);

        gbc.gridy = 8;
        gbc.weighty = 1.0;
        centerPanel.add(Box.createVerticalGlue(), gbc);

        southPanel.add(salvar);
        southPanel.add(limpar);
        southPanel.add(carregar);

        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(southPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        limpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Jogador1.setText("");
                Jogador2.setText("");
                Jogador3.setText("");
                Jogador4.setText("");
                TentosTF.setText("");
                Tentos2TF.setText("");
                QuedasTF.setText("");
                Quedas2TF.setText("");
            }
        });


        carregar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                System.out.println("Digite o nome do arquivo que vôce deseja carregar(.txt): ");
                String a = scanner.nextLine();

                try{
                    var br = new BufferedReader(new FileReader(a));
                    Jogador1.setText(br.readLine());
                    Jogador2.setText(br.readLine());
                    Jogador3.setText(br.readLine());
                    Jogador4.setText(br.readLine());
                    TentosTF.setText(br.readLine());
                    Tentos2TF.setText(br.readLine());
                    QuedasTF.setText(br.readLine());
                    Quedas2TF.setText(br.readLine());
                }
                catch (IOException f){
                    System.out.println("Erro ao carregar o arquivo.");
                }
            }
        });

    }

    public static void main(String[] args){
        new TrucoGUI();
    }

}
