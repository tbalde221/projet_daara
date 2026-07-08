package sn.l2gl.tbalde.daara.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

import sn.l2gl.tbalde.daara.model.models.Classe;
import sn.l2gl.tbalde.daara.model.models.Maitre;
import sn.l2gl.tbalde.daara.model.models.Progression;
import sn.l2gl.tbalde.daara.model.models.Talibe;

public class CsvExporter {

    // Export des Maitres

    public static void exporterMaitres(File fichier, List<Maitre> maitres)
            throws IOException {

        try (BufferedWriter w = Files.newBufferedWriter(
                fichier.toPath(), StandardCharsets.UTF_8)) {

            w.write("Matricule,Nom complet,Telephone");
            w.newLine();

            for (Maitre m : maitres) {

                w.write(m.getMatricule() + ","
                        + m.getNomComplet() + ","
                        + m.getTelephone());

                w.newLine();
            }
        }
    }

    // Export des Classes

    public static void exporterClasses(File fichier, List<Classe> classes)
            throws IOException {

        try (BufferedWriter w = Files.newBufferedWriter(
                fichier.toPath(), StandardCharsets.UTF_8)) {

            w.write("Code,Libelle,Niveau,Maitre");
            w.newLine();

            for (Classe c : classes) {

                w.write(c.getCodeClasse() + ","
                        + c.getLibelle() + ","
                        + c.getNiveau() + ","
                        + c.getMaitre().getNomComplet());

                w.newLine();
            }
        }
    }

    // Export des Talibes

    public static void exporterTalibes(File fichier, List<Talibe> talibes)
            throws IOException {

        try (BufferedWriter w = Files.newBufferedWriter(
                fichier.toPath(), StandardCharsets.UTF_8)) {

            w.write("Matricule,Prenom,Nom,Date naissance,Classe,Nom tuteur,Telephone");
            w.newLine();

            for (Talibe t : talibes) {

                w.write(t.getMatricule() + ","
                        + t.getPrenom() + ","
                        + t.getNom() + ","
                        + t.getDateNaissance() + ","
                        + t.getClasse().getLibelle() + ","
                        + t.getNomTuteur() + ","
                        + t.getTelephoneTuteur());

                w.newLine();
            }
        }
    }

    // Export des Progressions

    public static void exporterProgressions(File fichier,
            List<Progression> progressions)
            throws IOException {

        try (BufferedWriter w = Files.newBufferedWriter(
                fichier.toPath(), StandardCharsets.UTF_8)) {

            w.write("Id,Sourate,Nombre versets,Date evaluation,Appreciation,Talibe");
            w.newLine();

            for (Progression p : progressions) {

                w.write(p.getId() + ","
                        + p.getSourate() + ","
                        + p.getNombreVersets() + ","
                        + p.getDateEvaluation() + ","
                        + p.getAppreciation() + ","
                        + p.getTalibe().getNom());

                w.newLine();
            }
        }
    }

}
