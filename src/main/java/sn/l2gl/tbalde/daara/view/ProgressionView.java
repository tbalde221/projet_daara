package sn.l2gl.tbalde.daara.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import lombok.Getter;

import java.awt.*;
import java.util.List;

/**
 * Vue pour la gestion des Progressions (mémorisation du Coran).
 * <p>
 * Contrats MVC :
 * <ul>
 * <li>Expose uniquement des composants Swing via des getters.</li>
 * <li>Fournit {@link #afficher(List)}, {@link #remplir(String[])},
 * {@link #reinitialiser()}, {@link #chargerTalibes(List)}.</li>
 * <li>Permet de filtrer la table par talibé (bouton + comboFiltretalibe).</li>
 * <li>AUCUN accès base de données, AUCUNE logique métier.</li>
 * </ul>
 *
 * Colonnes table : id | talibé | sourate | nb versets | date évaluation |
 * appréciation
 */
@Getter
public class ProgressionView extends JPanel {

    // ── Constantes ─────────────────────────────────────────────────────────
    private static final String[] COLONNES = {
            "ID", "Talibé", "Sourate", "Nb versets", "Date évaluation", "Appréciation"
    };
    private static final Color ACCENT = new Color(34, 85, 51);

    // ── Composants formulaire ──────────────────────────────────────────────
    private final JTextField champId = new JTextField(8); // lecture seule
    private final JComboBox<String> comboTalibe = new JComboBox<>();
    private final JTextField champSourate = new JTextField(20);
    private final JSpinner spinnerNbVersets = new JSpinner(new SpinnerNumberModel(0, 0, 9999, 1));
    private final JTextField champDateEvaluation = new JTextField(12); // yyyy-MM-dd
    private final JTextField champAppreciation = new JTextField(24);

    // ── Composants filtre ──────────────────────────────────────────────────
    private final JComboBox<String> comboFiltreTalibe = new JComboBox<>();
    private final JButton boutonFiltrerParTalibe = new JButton("🔍  Filtrer");
    private final JButton boutonToutAfficher = new JButton("↺  Tout afficher");

    // ── Boutons d'action ───────────────────────────────────────────────────
    private final JButton boutonEnregistrer = new JButton("💾  Enregistrer");
    private final JButton boutonSupprimer = new JButton("🗑  Supprimer");
    private final JButton boutonExporter = new JButton("📄  Exporter CSV");
    private final JButton boutonNouveauForm = new JButton("✚  Nouveau");

    // ── Table ──────────────────────────────────────────────────────────────
    private final DefaultTableModel tableModel = new DefaultTableModel(COLONNES, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    // ── Constructeur ───────────────────────────────────────────────────────

    public ProgressionView() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        setBackground(new Color(250, 250, 250));

        add(buildTitreBandeau(), BorderLayout.NORTH);
        add(buildCentrePanel(), BorderLayout.CENTER);
        add(buildBoutonsBarre(), BorderLayout.SOUTH);

        configTable();
        champId.setEditable(false);
        champId.setBackground(new Color(235, 235, 235));
    }

    // ── Construction UI ────────────────────────────────────────────────────

    private JPanel buildTitreBandeau() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);

        JLabel lbl = new JLabel("Progressions — Mémorisation du Coran");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(ACCENT);
        p.add(lbl, BorderLayout.WEST);

        // Filtre par talibé
        JPanel filtrePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        filtrePanel.setOpaque(false);
        filtrePanel.add(new JLabel("Talibé :"));
        comboFiltreTalibe.setPreferredSize(new Dimension(180, 26));
        comboFiltreTalibe.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        filtrePanel.add(comboFiltreTalibe);
        filtrePanel.add(boutonFiltrerParTalibe);
        filtrePanel.add(boutonToutAfficher);
        p.add(filtrePanel, BorderLayout.EAST);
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
                "Liste des progressions",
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

        // ID (auto-généré, lecture seule)
        lc.gridy = row;
        form.add(label("ID (auto)"), lc);
        fc.gridy = row++;
        champId.setToolTipText("Généré automatiquement");
        form.add(champId, fc);

        // Talibé (JComboBox obligatoire)
        lc.gridy = row;
        form.add(label("Talibé *"), lc);
        fc.gridy = row++;
        comboTalibe.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboTalibe.setToolTipText("Sélectionner le talibé évalué");
        form.add(comboTalibe, fc);

        // Sourate
        lc.gridy = row;
        form.add(label("Sourate *"), lc);
        fc.gridy = row++;
        champSourate.setToolTipText("Ex : Al-Baqara");
        form.add(champSourate, fc);

        // Nombre de versets (≥ 0)
        lc.gridy = row;
        form.add(label("Nb versets * (≥ 0)"), lc);
        fc.gridy = row++;
        spinnerNbVersets.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        form.add(spinnerNbVersets, fc);

        // Date d'évaluation
        lc.gridy = row;
        form.add(label("Date évaluation *"), lc);
        fc.gridy = row++;
        champDateEvaluation.setToolTipText("Format : yyyy-MM-dd");
        form.add(champDateEvaluation, fc);

        // Appréciation
        lc.gridy = row;
        form.add(label("Appréciation"), lc);
        fc.gridy = row++;
        champAppreciation.setToolTipText("Ex : Maîtrise complète");
        form.add(champAppreciation, fc);

        // Note validation
        lc.gridy = row;
        lc.gridwidth = 2;
        JLabel note = new JLabel("* Sourate non vide et nb versets ≥ 0 (sinon ProgressionInvalideException)");
        note.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        note.setForeground(Color.GRAY);
        form.add(note, lc);
        lc.gridwidth = 1;
        row++;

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
        // Colonne ID étroite
        table.getColumnModel().getColumn(0).setPreferredWidth(45);
        table.getColumnModel().getColumn(0).setMaxWidth(60);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
    }

    // ── Méthodes contractuelles ────────────────────────────────────────────

    /**
     * Remplace le contenu de la table.
     * 
     * @param lignes chaque élément :
     *               [id, matriculeTalibe, sourate, nombreVersets, dateEvaluation,
     *               appreciation]
     */
    public void afficher(List<String[]> lignes) {
        tableModel.setRowCount(0);
        for (String[] l : lignes)
            tableModel.addRow(l);
    }

    /**
     * Pré-remplit le formulaire pour la modification.
     * 
     * @param donnees [id, matriculeTalibe, sourate, nombreVersets, dateEvaluation,
     *                appreciation]
     */
    public void remplir(String[] donnees) {
        champId.setText(donnees[0]);
        selectComboItem(comboTalibe, donnees[1]);
        champSourate.setText(donnees[2]);
        try {
            spinnerNbVersets.setValue(Integer.parseInt(donnees[3]));
        } catch (NumberFormatException ignored) {
            spinnerNbVersets.setValue(0);
        }
        champDateEvaluation.setText(donnees[4]);
        champAppreciation.setText(donnees.length > 5 ? donnees[5] : "");
    }

    /** Vide le formulaire. */
    public void reinitialiser() {
        champId.setText("");
        if (comboTalibe.getItemCount() > 0)
            comboTalibe.setSelectedIndex(0);
        champSourate.setText("");
        spinnerNbVersets.setValue(0);
        champDateEvaluation.setText("");
        champAppreciation.setText("");
        table.clearSelection();
    }

    /**
     * Alimente les deux listes déroulantes de talibés (formulaire ET filtre).
     * 
     * @param labels ex. « T0001 – Modou Fall »
     */
    public void chargerTalibes(List<String> labels) {
        comboTalibe.removeAllItems();
        comboFiltreTalibe.removeAllItems();
        comboFiltreTalibe.addItem("-- Tous --");
        for (String s : labels) {
            comboTalibe.addItem(s);
            comboFiltreTalibe.addItem(s);
        }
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

    // ── Getters ────────────────────────────────────────────────────────────

    // public JTextField getChampId() {
    // return champId;
    // }

    // public JComboBox<String> getComboTalibe() {
    // return comboTalibe;
    // }

    // public JTextField getChampSourate() {
    // return champSourate;
    // }

    // public JSpinner getSpinnerNbVersets() {
    // return spinnerNbVersets;
    // }

    // public JTextField getChampDateEvaluation() {
    // return champDateEvaluation;
    // }

    // public JTextField getChampAppreciation() {
    // return champAppreciation;
    // }

    // public JComboBox<String> getComboFiltreTalibe() {
    // return comboFiltreTalibe;
    // }

    // public JButton getBoutonFiltrerParTalibe() {
    // return boutonFiltrerParTalibe;
    // }

    // public JButton getBoutonToutAfficher() {
    // return boutonToutAfficher;
    // }

    // public JButton getBoutonEnregistrer() {
    // return boutonEnregistrer;
    // }

    // public JButton getBoutonSupprimer() {
    // return boutonSupprimer;
    // }

    // public JButton getBoutonExporter() {
    // return boutonExporter;
    // }

    // public JButton getBoutonNouveauForm() {
    // return boutonNouveauForm;
    // }

    // public JTable getTable() {
    // return table;
    // }

    // public DefaultTableModel getTableModel() {
    // return tableModel;
    // }
}
