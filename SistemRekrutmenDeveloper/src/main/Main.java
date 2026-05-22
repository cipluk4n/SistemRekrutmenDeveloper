package main;
import view.MainView;
import controller.Controller;

public class Main {
    public static void main(String[] args){
        
        // IF-D_123240099_Bani
        
        java.awt.EventQueue.invokeLater(() -> {
            MainView view = new MainView();
            Controller controller = new Controller(view);
            view.setVisible(true);
        });
    }
}
