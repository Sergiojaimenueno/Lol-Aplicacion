package com.example.aplicacionlista.datos;

// Singleton "al estilo Java": constructor privado + getInstance()
public class RepositorioSingletonJ {

    private static RepositorioSingletonJ instance;
    private final RepositorioPersonajes repo;

    private RepositorioSingletonJ() {
        repo = new ListaPersonajes();
        repo.poblar();
    }

    public static synchronized RepositorioSingletonJ getInstance() {
        if (instance == null) {
            instance = new RepositorioSingletonJ();
        }
        return instance;
    }

    public RepositorioPersonajes getRepo() {
        return repo;
    }
}
