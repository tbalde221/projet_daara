package sn.l2gl.tbalde.daara.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import lombok.Getter;

@Getter
public class AppDaara extends JFrame {

    private MaitreView maitreView;
    private ClasseView classeView;
    private TalibeView talibeView;
    private ProgressionView progressionView;

    private JPanel contentPanel;

    public AppDaara() {

        setTitle("Gestion Daara");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        maitreView = new MaitreView();
        classeView = new ClasseView();
        talibeView = new TalibeView();
        progressionView = new ProgressionView();

        setLayout(new BorderLayout());

        // -----------------------------------
        // Menu
        // -----------------------------------
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Navigation");

        JMenuItem itemMaitre = new JMenuItem("Maîtres");
        JMenuItem itemClasse = new JMenuItem("Classes");
        JMenuItem itemTalibe = new JMenuItem("Talibés");
        JMenuItem itemProgression = new JMenuItem("Progressions");

        menu.add(itemMaitre);
        menu.add(itemClasse);
        menu.add(itemTalibe);
        menu.add(itemProgression);

        menuBar.add(menu);

        setJMenuBar(menuBar);

        // -----------------------------------
        // Panel central
        // -----------------------------------
        contentPanel = new JPanel(new CardLayout());

        contentPanel.add(maitreView, "MAITRES");
        contentPanel.add(classeView, "CLASSES");
        contentPanel.add(talibeView, "TALIBES");
        contentPanel.add(progressionView, "PROGRESSIONS");

        add(contentPanel, BorderLayout.CENTER);
        // -----------------------------------
        // Navigation entre les vues
        // -----------------------------------
        itemMaitre.addActionListener(e -> showCard("MAITRES"));

        itemClasse.addActionListener(e -> showCard("CLASSES"));

        itemTalibe.addActionListener(e -> showCard("TALIBES"));

        itemProgression.addActionListener(e -> showCard("PROGRESSIONS"));

        // -----------------------------------
        // Vue par défaut
        // -----------------------------------
        showCard("MAITRES");

        setVisible(true);
    }

    /**
     * Change la vue affichée
     */
    private void showCard(String nomVue) {

        CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
        cardLayout.show(contentPanel, nomVue);

    }

}