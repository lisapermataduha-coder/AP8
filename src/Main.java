import model.Character;
import model.CharacterManager;
import view.MainWindow;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(new Character("Luffy", "Fighter", 80));
        manager.addCharacter(new Character("Zoro", "Swordsman", 75));
        manager.addCharacter(new Character("Nami", "Navigator", 60));
        manager.addCharacter(new Character("Sanji", "Fighter", 72));
        manager.addCharacter(new Character("Chopper", "Support", 55));

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}
 