package Modelos;


import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.Timer;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Fase extends JPanel implements ActionListener{

    private Image fundo;
    private Player player;
    private Timer timer;

    
    public Fase(){
        setFocusable(true);
        setDoubleBuffered(true);

        //IMAGEM E DIMENÇÕES-BACKGROUND
        ImageIcon refe = new ImageIcon("res/BackgroundPrinc.png");
        fundo = refe.getImage();
        fundo = fundo.getScaledInstance(1536, 1024, Image.SCALE_SMOOTH);

        player= new Player();
        player.loadImg(); 

        addKeyListener(new TecladoAdapter());

        timer= new Timer(12, this);
        timer.start();

        }
    

    //EXIBINDO IMAGEM NA TELA
    public void paint(Graphics g){
        Graphics2D graficos =(Graphics2D) g;

        graficos.drawImage(fundo, 0, 0, null);
        graficos.drawImage(player.getImagem(), player.getX(), player.getY(), this);

        g.dispose();
    }

    //UPDATE DO PLAYER NA TELA
    @Override
    public void actionPerformed(ActionEvent e){
        player.update();
        repaint();
    }


    //UPDATE DO TECLADO
    private class TecladoAdapter extends KeyAdapter{

        @Override
        public void keyPressed(KeyEvent e){
            player.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e){
            player.keyReleased(e);
        }
    }
}
