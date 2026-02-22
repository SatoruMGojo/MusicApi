package com.musicapi.servicio;

import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaServicio {

    private final ArtistaRepositorio artistaRepositorio;

    public ArtistaServicio(ArtistaRepositorio artistaRepositorio) {
        this.artistaRepositorio = artistaRepositorio; }


    public List<Artista> getArtistas() {
        return artistaRepositorio.getArtistas(); }

    public Artista buscarArtista(String nombre) {
        return artistaRepositorio.buscarPorNombre(nombre);}

    public Artista guardarArtista(Artista artista) {
        return artistaRepositorio.guardar(artista);
    }

    public boolean eliminarPorNombre(String nombre) {
        return artistaRepositorio.eliminarPorNombre(nombre);
    }

    public Artista actualizar(String nombre, Artista nuevo) {
        return artistaRepositorio.actualizar(nombre, nuevo);
    }

}
