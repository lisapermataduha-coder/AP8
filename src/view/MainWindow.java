package view;

import model.Character;
import model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private final CharacterManager characterManager;
    private final JPanel characterPanel;
    private final JLabel statisticsLabel;

    public MainWindow(CharacterManager characterManager) {
        this.characterManager = characterManager;

        setTitle("Character Manager - TP8");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel(
            "Daftar Karakter",
            SwingConstants.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 10, 10)
        );

        add(titleLabel, BorderLayout.NORTH);

        characterPanel = new JPanel();
        characterPanel.setLayout(
            new BoxLayout(characterPanel, BoxLayout.Y_AXIS)
        );
        characterPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        JScrollPane scrollPane = new JScrollPane(characterPanel);
        add(scrollPane, BorderLayout.CENTER);

        statisticsLabel = new JLabel("", SwingConstants.CENTER);
        statisticsLabel.setFont(new Font("Arial", Font.BOLD, 15));
        statisticsLabel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 15, 10)
        );

        add(statisticsLabel, BorderLayout.SOUTH);

        refreshCharacters();

        setSize(450, 400);
        setMinimumSize(new Dimension(350, 300));
        setLocationRelativeTo(null);
    }

    private void refreshCharacters() {
        characterPanel.removeAll();

        List<Character> characters =
            characterManager.getAllCharacters();

        int totalLevel = 0;

        for (Character character : characters) {
            JLabel characterLabel = new JLabel(
                character.getName()
                + " | Tipe: " + character.getType()
                + " | Level: " + character.getLevel()
            );

            characterLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            characterLabel.setBorder(
                BorderFactory.createEmptyBorder(8, 5, 8, 5)
            );

            characterPanel.add(characterLabel);
            totalLevel += character.getLevel();
        }

        double averageLevel = characters.isEmpty()
            ? 0.0
            : (double) totalLevel / characters.size();

        statisticsLabel.setText(
            String.format(
                java.util.Locale.US,
                "Total Karakter: %d | Rata-rata Level: %.2f",
                characters.size(),
                averageLevel
            )
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}
