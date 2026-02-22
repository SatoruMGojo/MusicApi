package com.musicapi.repositorio;

import com.musicapi.model.Artista;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArtistaRepositorio {

    private final List<Artista> artistas = new ArrayList<>();

    public List<Artista> getArtistas() { return artistas; }

    public Artista buscarPorNombre(String nombre) {
        return artistas.stream() //estos metodos tuve que buscarlos pq no encontraba como hacerlo....
                .filter(a -> a.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    public Artista guardar(Artista artista) {
        artistas.add(artista);
        return artista;
    }

    public boolean eliminarPorNombre(String nombre) {
        return artistas.removeIf(a -> a.getNombre().equalsIgnoreCase(nombre));
    }

    public Artista actualizar(String nombre, Artista nuevo) {

        for (Artista a : artistas) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                a.setNombre(nuevo.getNombre());
                a.setGeneroPrincipal(nuevo.getGeneroPrincipal());
                a.setSolitsta(nuevo.getSolitsta());
                return a;
            }
        }
        return null;
    }
}
