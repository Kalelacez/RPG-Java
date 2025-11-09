package The_Blue;

import javax.swing.JFrame;

import Modelos.Fase;

public class Container extends JFrame {
    
    //JANELA DO JOGO + FASES
    public Container(){
        add(new Fase());

        setTitle("The Blue Bellow");    

        setSize(800, 620);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) throws Exception{
        new Container();
    }
    
}
