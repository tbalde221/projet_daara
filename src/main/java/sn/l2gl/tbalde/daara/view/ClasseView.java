package sn.l2gl.tbalde.daara.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import lombok.Getter;

import java.awt.*;
import java.util.List;

@Getter
public class ClasseView extends JPanel {

    // ── Constantes ─────────────────────────────────────────────────────────
    private static final String[] COLONNES = { "Code", "Libellé", "Niveau", "Maître" };
    private static final Color ACCENT = new Color(34, 85, 51);
    private static final String[] NIVEAUX = { "Débutant", "Intermédiaire", "Avancé" };

    // ── Composants exposés ─────────────────────────────────────────────────
    private final JTextField champCode = new JTextField(10);
    private final JTextField champLibelle = new JTextField(22);
    private final JComboBox<String> comboNiveau = new JComboBox<>(NIVEAUX);
    private final JComboBox<String> comboMaitre = new JComboBox<>();
    private final JTextField champRecherche = new JTextField(20);

    private final JButton boutonEnregistrer = new JButton("💾  Enregistrer");
    private final JButton boutonSupprimer = new JButton("🗑  Supprimer");
    private final JButton boutonChercher = new JButton("🔍  Rechercher");
    private final JButton boutonToutAfficher = new JButton("↺  Tout afficher");
    private final JButton boutonExporter = new JButton("📄  Exporter CSV");
    private final JButton boutonNouveauForm = new JButton("✚  Nouveau");

    private final DefaultTableModel tableModel = new DefaultTableModel(COLONNES, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    // ── Constructeur ───────────────────────────────────────────────────────

    public ClasseView() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        setBackground(new Color(250, 250, 250));

        add(buildTitreBandeau(), BorderLayout.NORTH);
        add(buildCentrePanel(), BorderLayout.CENTER);
        add(buildBoutonsBarre(), BorderLayout.SOUTH);

        configTable();
    }

    // ── Construction UI ────────────────────────────────────────────────────

    private JPanel buildTitreBandeau() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel lbl = new JLabel("Gestion des Classes (Halqas)");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(ACCENT);
        p.add(lbl, BorderLayout.WEST);

        JPanel recherche = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        recherche.setOpaque(false);
        recherche.add(new JLabel("Recherche :"));
        champRecherche.setToolTipText("Libellé de la classe");
        recherche.add(champRecherche);
        recherche.add(boutonChercher);
        recherche.add(boutonToutAfficher);
        p.add(recherche, BorderLayout.EAST);
        return p;
    }

    private JSplitPane buildCentrePanel() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                buildTablePanel(), buildFormPanel());
        split.setDividerLocation(580);
        split.setResizeWeight(0.65);
        split.setBorder(null);
        split.setOpaque(false);
        return split;
    }

    private JScrollPane buildTablePanel() {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ACCENT, 1),
                "Liste des classes",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), ACCENT));
        return scroll;
    }

    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ACCENT, 1),
                "Détail / Formulaire",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), ACCENT));
        form.setBackground(Color.WHITE);

        GridBagConstraints lc = labelConstraints();
        GridBagConstraints fc = fieldConstraints();
        int row = 0;

        // Code
        lc.gridy = row;
        form.add(label("Code *"), lc);
        fc.gridy = row++;
        champCode.setToolTipText("Ex : CL-DEB");
        form.add(champCode, fc);

        // Libellé
        lc.gridy = row;
        form.add(label("Libellé *"), lc);
        fc.gridy = row++;
        form.add(champLibelle, fc);

        // Niveau (enum)
        lc.gridy = row;
        form.add(label("Niveau *"), lc);
        fc.gridy = row++;
        comboNiveau.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        form.add(comboNiveau, fc);

        // Maître (JComboBox alimentée depuis la BDD via le contrôleur)
        lc.gridy = row;
        form.add(label("Maître *"), lc);
        fc.gridy = row++;
        comboMaitre.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboMaitre.setToolTipText("Sélectionner le maître encadrant");
        form.add(comboMaitre, fc);

        // Séparateur
        addSeparator(form, row++);

        // Boutons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setOpaque(false);
        styleButton(boutonNouveauForm, new Color(108, 117, 125));
        styleButton(boutonEnregistrer, new Color(40, 167, 69));
        styleButton(boutonSupprimer, new Color(220, 53, 69));
        btnPanel.add(boutonNouveauForm);
        btnPanel.add(boutonEnregistrer);
        btnPanel.add(boutonSupprimer);

        GridBagConstraints btnC = new GridBagConstraints();
        btnC.gridx = 0;
        btnC.gridy = row;
        btnC.gridwidth = 2;
        btnC.insets = new Insets(6, 0, 6, 0);
        form.add(btnPanel, btnC);

        // Glue
        GridBagConstraints fillC = new GridBagConstraints();
        fillC.gridx = 0;
        fillC.gridy = ++row;
        fillC.weighty = 1.0;
        form.add(Box.createVerticalGlue(), fillC);

        return form;
    }

    private JPanel buildBoutonsBarre() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        bar.setOpaque(false);
        styleButton(boutonExporter, new Color(23, 162, 184));
        bar.add(boutonExporter);
        return bar;
    }

    private void configTable() {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(ACCENT);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(220, 220, 220));
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(200);
        table.getColumnModel().getColumn(2).setPreferredWidth(110);
        table.getColumnModel().getColumn(3).setPreferredWidth(160);
    }

    // ── Méthodes contractuelles ────────────────────────────────────────────

    /**
     * Remplace le contenu de la table.
     * 
     * @param lignes chaque élément : [code, libelle, niveau, nomMaitre]
     */
    public void afficher(List<String[]> lignes) {
        tableModel.setRowCount(0);
        for (String[] l : lignes)
            tableModel.addRow(l);
    }

    /**
     * Pré-remplit le formulaire pour la modification.
     * 
     * @param donnees [code, libelle, niveau, matriculeMaitre]
     */
    public void remplir(String[] donnees) {
        champCode.setText(donnees[0]);
        champCode.setEditable(false);
        champLibelle.setText(donnees[1]);
        comboNiveau.setSelectedItem(donnees[2]);
        // Le contrôleur sélectionnera le bon maître dans comboMaitre
        selectComboItem(comboMaitre, donnees.length > 3 ? donnees[3] : "");
    }

    /** Vide le formulaire. */
    public void reinitialiser() {
        champCode.setText("");
        champCode.setEditable(true);
        champLibelle.setText("");
        comboNiveau.setSelectedIndex(0);
        if (comboMaitre.getItemCount() > 0)
            comboMaitre.setSelectedIndex(0);
        table.clearSelection();
    }

    /**
     * Alimente la liste déroulante des maîtres.
     * Appelé par le contrôleur à l'initialisation et après chaque modification.
     * 
     * @param labels liste des libellés affichés, ex. « M001 – Moussa Diallo »
     */
    public void chargerMaitres(List<String> labels) {
        comboMaitre.removeAllItems();
        for (String s : labels)
            comboMaitre.addItem(s);
    }

    // ── Utilitaires ────────────────────────────────────────────────────────

    private GridBagConstraints labelConstraints() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(8, 10, 8, 6);
        return c;
    }

    private GridBagConstraints fieldConstraints() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new Insets(8, 0, 8, 10);
        return c;
    }

    private void addSeparator(JPanel form, int row) {
        GridBagConstraints sc = new GridBagConstraints();
        sc.gridx = 0;
        sc.gridy = row;
        sc.gridwidth = 2;
        sc.fill = GridBagConstraints.HORIZONTAL;
        sc.insets = new Insets(12, 8, 4, 8);
        form.add(new JSeparator(), sc);
    }

    private JLabel label(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return l;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void selectComboItem(JComboBox<String> combo, String value) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).startsWith(value)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

}
