import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import vue.FenetrePrincipale;

public class App {
    public static void main(String[] args) {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                System.out.println("Lancement de l'interface de Gestion de Stock...");
                FenetrePrincipale fenetre = new FenetrePrincipale();
                fenetre.setVisible(true);
            }
        });
    }
}