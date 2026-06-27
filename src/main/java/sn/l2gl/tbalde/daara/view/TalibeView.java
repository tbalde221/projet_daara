package sn.l2gl.tbalde.daara.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import lombok.Getter;

import java.awt.*;
import java.util.List;

@Getter
public class TalibeView extends JPanel {

    // ── Constantes ─────────────────────────────────────────────────────────
    private static final String[] COLONNES = {
            "Matricule", "Prénom", "Nom", "Date naissance", "Tuteur", "Tél. tuteur", "Classe"
    };
    private static final Color ACCENT = new Color(34, 85, 51);

    // ── Composants exposés ─────────────────────────────────────────────────
    private final JTextField champMatricule = new JTextField(10);
    private final JTextField champPrenom = new JTextField(18);
    private final JTextField champNom = new JTextField(18);
    private final JTextField champDateNaissance = new JTextField(12); // format yyyy-MM-dd
    private final JTextField champNomTuteur = new JTextField(18);
    private final JTextField champTelephoneTuteur = new JTextField(14);
    private final JComboBox<String> comboClasse = new JComboBox<>();
    private final JTextField champRecherche = new JTextField(18);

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

    public TalibeView() {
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
        JLabel lbl = new JLabel("Gestion des Talibés");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(ACCENT);
        p.add(lbl, BorderLayout.WEST);

        JPanel recherche = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        recherche.setOpaque(false);
        recherche.add(new JLabel("Recherche :"));
        champRecherche.setToolTipText("Nom du talibé");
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
                "Liste des talibés",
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

        GridBagConstraints lc = lCons();
        GridBagConstraints fc = fCons();
        int row = 0;

        // Matricule
        lc.gridy = row;
        form.add(label("Matricule *"), lc);
        fc.gridy = row++;
        champMatricule.setToolTipText("Ex : T0001");
        form.add(champMatricule, fc);

        // Prénom
        lc.gridy = row;
        form.add(label("Prénom *"), lc);
        fc.gridy = row++;
        form.add(champPrenom, fc);

        // Nom
        lc.gridy = row;
        form.add(label("Nom *"), lc);
        fc.gridy = row++;
        form.add(champNom, fc);

        // Date de naissance
        lc.gridy = row;
        form.add(label("Date naissance *"), lc);
        fc.gridy = row++;
        champDateNaissance.setToolTipText("Format : yyyy-MM-dd (ex : 2012-05-10)");
        form.add(champDateNaissance, fc);

        // Nom tuteur
        lc.gridy = row;
        form.add(label("Nom tuteur"), lc);
        fc.gridy = row++;
        form.add(champNomTuteur, fc);

        // Téléphone tuteur
        lc.gridy = row;
        form.add(label("Tél. tuteur"), lc);
        fc.gridy = row++;
        form.add(champTelephoneTuteur, fc);

        // Classe (JComboBox obligatoire)
        lc.gridy = row;
        form.add(label("Classe *"), lc);
        fc.gridy = row++;
        comboClasse.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboClasse.setToolTipText("Sélectionner la classe d'affectation");
        form.add(comboClasse, fc);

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

        GridBagConstraints bc = new GridBagConstraints();
        bc.gridx = 0;
        bc.gridy = row;
        bc.gridwidth = 2;
        bc.insets = new Insets(6, 0, 6, 0);
        form.add(btnPanel, bc);

        // Glue
        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx = 0;
        gc.gridy = ++row;
        gc.weighty = 1.0;
        form.add(Box.createVerticalGlue(), gc);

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
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
    }

    // ── Méthodes contractuelles ────────────────────────────────────────────

    /**
     * Remplace le contenu de la table.
     * 
     * @param lignes chaque élément :
     *               [matricule, prenom, nom, dateNaissance, nomTuteur,
     *               telephoneTuteur, codeClasse]
     */
    public void afficher(List<String[]> lignes) {
        tableModel.setRowCount(0);
        for (String[] l : lignes)
            tableModel.addRow(l);
    }

    /**
     * Pré-remplit le formulaire pour la modification.
     * 
     * @param donnees [matricule, prenom, nom, dateNaissance, nomTuteur,
     *                telephoneTuteur, codeClasse]
     */
    public void remplir(String[] donnees) {
        champMatricule.setText(donnees[0]);
        champMatricule.setEditable(false);
        champPrenom.setText(donnees[1]);
        champNom.setText(donnees[2]);
        champDateNaissance.setText(donnees[3]);
        champNomTuteur.setText(donnees.length > 4 ? donnees[4] : "");
        champTelephoneTuteur.setText(donnees.length > 5 ? donnees[5] : "");
        selectComboItem(comboClasse, donnees.length > 6 ? donnees[6] : "");
    }

    /** Vide le formulaire. */
    public void reinitialiser() {
        champMatricule.setText("");
        champMatricule.setEditable(true);
        champPrenom.setText("");
        champNom.setText("");
        champDateNaissance.setText("");
        champNomTuteur.setText("");
        champTelephoneTuteur.setText("");
        if (comboClasse.getItemCount() > 0)
            comboClasse.setSelectedIndex(0);
        table.clearSelection();
    }

    /**
     * Alimente la liste déroulante des classes.
     * 
     * @param labels ex. « CL-DEB – Halqa des débutants »
     */
    public void chargerClasses(List<String> labels) {
        comboClasse.removeAllItems();
        for (String s : labels)
            comboClasse.addItem(s);
    }

    // ── Utilitaires ────────────────────────────────────────────────────────

    private GridBagConstraints lCons() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(6, 10, 6, 6);
        return c;
    }

    private GridBagConstraints fCons() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new Insets(6, 0, 6, 10);
        return c;
    }

    private void addSeparator(JPanel form, int row) {
        GridBagConstraints sc = new GridBagConstraints();
        sc.gridx = 0;
        sc.gridy = row;
        sc.gridwidth = 2;
        sc.fill = GridBagConstraints.HORIZONTAL;
        sc.insets = new Insets(10, 8, 4, 8);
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
