import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class FundoPanel extends JPanel{
    private BufferedImage imagem;

    public FundoPanel(String nomeArquivo){

         try{
            InputStream is = getClass().getResourceAsStream("imagens/bazpo59x0cpd.webp");
            if (is == null) {
               System.err.println("Arquivo não encontrado no classpath: " + nomeArquivo);
                return;
            }
            imagem = ImageIO.read(is);

            if(imagem == null){
                System.out.println("Ta nula");
            }
        }
        catch (IOException e){
            System.err.println("Erro ao carregar a imagem de fundo: " + e.getMessage());
            e.printStackTrace();
        }

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagem != null) {
            g.drawImage(imagem, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }
}


