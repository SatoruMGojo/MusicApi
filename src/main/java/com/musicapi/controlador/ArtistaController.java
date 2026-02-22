package com.musicapi.controlador;

import com.musicapi.model.Artista;
import com.musicapi.servicio.ArtistaServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaServicio artistaServicio;

    public ArtistaController(ArtistaServicio artistaServicio) {
        this.artistaServicio = artistaServicio;
    }

    @GetMapping
    public ResponseEntity<List<Artista>> getArtistas(){
        List<Artista> artistas = artistaServicio.getArtistas();
        return  new ResponseEntity<>(artistas, HttpStatus.OK);
    }

    @GetMapping("{nombre}")
    public ResponseEntity<Artista> getArtista(@PathVariable String nombre) {
        Artista artista = artistaServicio.buscarArtista(nombre);
        if (artista == null) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(artista, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> guardarArtista(@RequestBody Artista artista){
        Artista nuevo = artistaServicio.guardarArtista(artista);
        return new ResponseEntity<>("Artista guardado", HttpStatus.CREATED);
    }

    @DeleteMapping("{nombre}")
    public ResponseEntity<String> borrarArtista(@PathVariable String nombre){
        boolean eliminado = artistaServicio.eliminarPorNombre(nombre);

        if (!eliminado) {
            return new ResponseEntity<String>("no se encontro el artista", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<String>("Artista eliminado", HttpStatus.OK);

    }

    @PutMapping("{nombre}")
    public ResponseEntity<String> actualizarArtista(@PathVariable String nombre, @RequestBody Artista artista){
        Artista actualizado = artistaServicio.actualizar(nombre, artista);

        if (actualizado == null) {
            return new ResponseEntity<String>("no se encontro el artista", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Artista actualizado", HttpStatus.OK); //me di cuenta justo en esta linea que poner otra vez <String> es redundante lol

    }
}
