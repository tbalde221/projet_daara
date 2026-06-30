package sn.l2gl.tbalde.daara.controller;

import java.util.List;

public interface IController<T> {

    void enregistrer();

    void supprimer();

    void rechercher();

    List<T> listerTous();

    void exporter();

    void rafraichir();
}