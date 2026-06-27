package sn.l2gl.tbalde.daara.view;

import javax.swing.*;

import lombok.Getter;

import java.awt.*;

@Getter
public class AppDaara extends JFrame {

    private final MaitreView maitreView = new MaitreView();
    private final ClasseView classeView = new ClasseView();
    private final TalibeView talibeView = new TalibeView();
    private final ProgressionView progressionView = new ProgressionView();

    /** Panneau central qui change selon le menu sélectionné. */
    private final JPanel contentPanel;

    public AppDaara() {
        super("Gestion de la Daara");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        // ── Barre de menu ─────────────────────────────────────────────────
        setJMenuBar(buildMenuBar());

        // ── Layout principal ───────────────────────────────────────────────
        setLayout(new BorderLayout());

        // En-tête
        add(buildHeader(), BorderLayout.NORTH);

        // Zone centrale (CardLayout)
        contentPanel = new JPanel(new CardLayout());
        contentPanel.add(maitreView, "MAITRES");
        contentPanel.add(classeView, "CLASSES");
        contentPanel.add(talibeView, "TALIBES");
        contentPanel.add(progressionView, "PROGRESSIONS");
        add(contentPanel, BorderLayout.CENTER);

        // Barre de statut
        add(buildStatusBar(), BorderLayout.SOUTH);

        // Afficher la vue Maîtres par défaut
        showCard("MAITRES");
    }

    // ── Construction du menu ───────────────────────────────────────────────

    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuAffichage = new JMenu("Affichage");
        menuAffichage.setMnemonic('A');

        JMenuItem itemMaitres = new JMenuItem("Maîtres");
        JMenuItem itemClasses = new JMenuItem("Classes");
        JMenuItem itemTalibes = new JMenuItem("Talibés");
        JMenuItem itemProgressions = new JMenuItem("Progressions");

        itemMaitres.addActionListener(e -> showCard("MAITRES"));
        itemClasses.addActionListener(e -> showCard("CLASSES"));
        itemTalibes.addActionListener(e -> showCard("TALIBES"));
        itemProgressions.addActionListener(e -> showCard("PROGRESSIONS"));

        menuAffichage.add(itemMaitres);
        menuAffichage.add(itemClasses);
        menuAffichage.add(itemTalibes);
        menuAffichage.addSeparator();
        menuAffichage.add(itemProgressions);

        menuBar.add(menuAffichage);

        JMenu menuAide = new JMenu("Aide");
        JMenuItem itemAPropos = new JMenuItem("À propos");
        itemAPropos.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Système de gestion d'une Daara\nLicence 2 — Génie Logiciel\nArchitecture MVC • Hibernate • Java Swing",
                "À propos",
                JOptionPane.INFORMATION_MESSAGE));
        menuAide.add(itemAPropos);
        menuBar.add(menuAide);

        return menuBar;
    }

    // ── En-tête ────────────────────────────────────────────────────────────

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(34, 85, 51)); // vert sombre
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel title = new JLabel("🕌  Gestion de la Daara");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Système de gestion d'une école coranique");
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        subtitle.setForeground(new Color(200, 230, 200));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.CENTER);

        // Boutons de navigation rapide
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        navPanel.setOpaque(false);

        String[] labels = { "Maîtres", "Classes", "Talibés", "Progressions" };
        String[] cards = { "MAITRES", "CLASSES", "TALIBES", "PROGRESSIONS" };

        for (int i = 0; i < labels.length; i++) {
            final String card = cards[i];
            JButton btn = new JButton(labels[i]);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btn.setForeground(new Color(34, 85, 51));
            btn.setBackground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.addActionListener(e -> showCard(card));
            navPanel.add(btn);
        }

        header.add(navPanel, BorderLayout.EAST);
        return header;
    }

    // ── Barre de statut ────────────────────────────────────────────────────

    private JPanel buildStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        statusBar.setBackground(new Color(245, 245, 245));

        JLabel statusLabel = new JLabel("Prêt");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(Color.GRAY);
        statusBar.add(statusLabel, BorderLayout.WEST);

        JLabel versionLabel = new JLabel("Daara v1.0 — Java " + System.getProperty("java.version"));
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        versionLabel.setForeground(Color.GRAY);
        statusBar.add(versionLabel, BorderLayout.EAST);

        return statusBar;
    }

    // ── Navigation ─────────────────────────────────────────────────────────

    private void showCard(String name) {
        CardLayout cl = (CardLayout) contentPanel.getLayout();
        cl.show(contentPanel, name);
    }

}
