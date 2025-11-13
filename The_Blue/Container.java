package The_Blue;

import javax.swing.JFrame;

import Modelos.Fase;
import Modelos.MenuFase;

public class Container extends JFrame implements MenuFase.MenuListener {
    
    private Fase fase;
    private MenuFase menu;
    
    //JANELA DO JOGO + FASES
    public Container(){
        menu = new MenuFase(this);
        add(menu);

        setTitle("The Blue Bellow");    

        setSize(800, 620);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    @Override
    public void onStartGame() {
        remove(menu);
        
        fase = new Fase();
        add(fase);
        
        revalidate();
        repaint();
        
        fase.requestFocus();
    }
    
    @Override
    public void onExit() {
        System.exit(0);
    }

    public static void main(String[] args) throws Exception{
        new Container();
    }
    
}
