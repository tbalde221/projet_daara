package sn.l2gl;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import sn.l2gl.tbalde.daara.controller.ClasseController;
import sn.l2gl.tbalde.daara.controller.MaitreController;
import sn.l2gl.tbalde.daara.controller.ProgressionController;
import sn.l2gl.tbalde.daara.controller.TalibeController;
import sn.l2gl.tbalde.daara.view.AppDaara;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // try {
            // UIManager.setLookAndFeel(
            // UIManager.getSystemLookAndFeelClassName());
            // } catch (Exception e) {
            // e.printStackTrace();
            // }

            // Création de la fenêtre principale
            AppDaara app = new AppDaara();

            // Initialisation des controllers
            new MaitreController(app.getMaitreView());
            new ClasseController(app.getClasseView());
            new TalibeController(app.getTalibeView());
            new ProgressionController(app.getProgressionView());

            // Affichage
            app.setVisible(true);
        });
    }
}