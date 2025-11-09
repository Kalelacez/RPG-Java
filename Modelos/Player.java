package Modelos;

//import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Player extends JPanel {
    private int x, y;
    private int dx, dy;
    private int velocidade=6;
    private Image imagem;
    private int altura= 150, largura= 150;

    private Image[] andandoDireita;
    private Image[] andandoEsquerda;
    private Image[] andandoCostas;
    private Image[] andandoFrente;

    private boolean olhandoDireita = true;
    private int frame = 0;
    private boolean olhandoCostas= true;


    //COORDENADAS DO SPAWN
    public Player(){
        this.x=100;
        this.y=100;
    }

    //IMAGEM DO PERSONAGEM
    public void loadImg(){
        andandoDireita = new Image[]{
            new ImageIcon("res/P/PlayerR.png").getImage().getScaledInstance(altura, largura , Image.SCALE_SMOOTH),
        };

        andandoEsquerda = new Image[]{
            new ImageIcon("res/P/PlayerL.png").getImage().getScaledInstance(altura, largura , Image.SCALE_SMOOTH),
        };

        andandoCostas = new Image[]{
            new ImageIcon("res/P/PlayerCos.png").getImage().getScaledInstance(altura, largura , Image.SCALE_SMOOTH),
        };
        
        andandoFrente = new Image[]{
            new ImageIcon("res/P/PlayerFre.png").getImage().getScaledInstance(altura, largura , Image.SCALE_SMOOTH),
        };

        imagem= andandoDireita[0];
        
    }

    //IMAGEM + DIREÇÃO
    public void update(){
        x+=dx;
        y+=dy;

        if(dx>0){
            olhandoDireita=true;
            frame=(frame+1)% andandoDireita.length;
            imagem = andandoDireita[frame];
        }
        else if(dx<0){
            olhandoDireita=false;
            frame=(frame+1)% andandoEsquerda.length;
            imagem= andandoEsquerda[frame];
        }
        else if(dy<0){
            olhandoCostas=true;
            frame=(frame+1)% andandoCostas.length;
            imagem= andandoCostas[frame];
        }
        else if(dy>0){
            olhandoCostas=false;
            frame=(frame+1)% andandoFrente.length;
            imagem= andandoFrente[frame];
        }

    }

    //MOVIMENTAÇÃO
    public void keyPressed(KeyEvent e){
        int tecla = e.getKeyCode();

        if(tecla == KeyEvent.VK_W){
            dy = -velocidade;
        }
        if(tecla == KeyEvent.VK_S){
            dy = +velocidade;
        }
        if(tecla == KeyEvent.VK_A){
            dx = -velocidade;
        }
        if(tecla == KeyEvent.VK_D){
            dx = +velocidade;
        }
    }

    public void keyReleased(KeyEvent e){
        int tecla = e.getKeyCode();

        if(tecla == KeyEvent.VK_W || tecla == KeyEvent.VK_S){
            dy= 0;
        }
        if(tecla == KeyEvent.VK_A || tecla == KeyEvent.VK_D){
            dx= 0;
        }
        
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Image getImagem() {
        return imagem;
    }
}