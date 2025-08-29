package edu.uca.club.service;

import edu.uca.club.domain.Juego;
import edu.uca.club.domain.Sesion;
import edu.uca.club.domain.Socio;
import edu.uca.club.repo.ClubRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

@Service
public class ClubService {
    private final ClubRepo repo;

    public ClubService(ClubRepo repo) {
        this.repo = repo;
    }
    public Socio crearSocio(String nombre) {
        // TODO: validar no vacío, trim, longitud razonable, normalización
        if (null == nombre) {
            throw new IllegalStateException("El nombre esta bacio");
        }
        String nombreaguardar = nombre.toLowerCase().trim();
        if (nombreaguardar.length() < 2 || nombreaguardar.length() > 50) {
            throw new IllegalStateException("Extencion del nombre no corresponde");
        }
        // TODO: prohibir duplicados exactos por nombre

        boolean repetido = repo.socios().stream()
                .anyMatch(socio -> socio.getNombre().toLowerCase().trim().equals(nombreaguardar));
        if (repetido) {
            throw new IllegalStateException("El nombre ya existe");
        }
        String nom_devolver = nombreaguardar.substring(0, 1).toUpperCase() + nombreaguardar.substring(1);

        //throw new UnsupportedOperationException("TODO");
        return repo.save(new Socio(nom_devolver));
    }

    public Juego crearJuego(String nombre) {
        // TODO: validaciones similares
        // TODO: validar no vacío, trim, longitud razonable, normalización
        if (null == nombre) {
            throw new IllegalStateException("El nombre esta vacio");
        }
        String juegoaguardar = nombre.toLowerCase().trim();
        if (juegoaguardar.length() < 2 || juegoaguardar.length() > 50) {
            throw new IllegalStateException("Extencion del nombre no corresponde");
        }
        // TODO: prohibir duplicados exactos por nombre
        boolean repetido = repo.juegos().stream()
                .anyMatch(juego -> juego.getNombre().toLowerCase().trim().equals(juegoaguardar));
        if (repetido) {
            throw new IllegalStateException("El nombre ya existe");
        }
        String nom_devolver = juegoaguardar.substring(0, 1).toUpperCase() + juegoaguardar.substring(1);

        //throw new UnsupportedOperationException("TODO");
        return repo.save(new Juego(nom_devolver));
        //throw new UnsupportedOperationException("TODO");
    }

    public Sesion crearSesion(LocalDate fecha, UUID juegoId) {
        // TODO: validar que el juego exista
        // TODO: no permitir fecha futura excesiva (p.ej. > 30 días)
        throw new UnsupportedOperationException("TODO");
    }

    public Sesion cargarResultado(UUID sesionId, UUID socioId, int puntos) {
        // TODO: validar sesión/socio existen
        // TODO: validar puntos en rango (-100..100)
        // TODO: invocar Sesion.cargarResultado con regla "un socio por sesión"
        throw new UnsupportedOperationException("TODO");
    }

    public List<Map<String, Object>> rankingMensual(UUID juegoId, YearMonth mes) {
        // Debe devolver: [{socioId, nombre, puntosTotales}], orden desc por puntos
        // Sugerencia:
        // - Obtener sesiones del repo.sesionesPorJuegoYMes
        // - Acumular por socioId
        // - Mapear a estructura con nombre de socio
        throw new UnsupportedOperationException("TODO");
    }
}