package eus.birt.dam.controller;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eus.birt.dam.domain.Estacion;
import eus.birt.dam.domain.EstacionGeoJSON;
import eus.birt.dam.repository.EstacionRepository;

@CrossOrigin(origins = {"http://localhost:4200"})
@RestController
@RequestMapping("/api")
public class EstacionController {

    @Autowired
    private EstacionRepository repository;

    /**
     * Devuelve todas las estaciones del único documento.
     */
    @GetMapping("/estaciones")
    public ResponseEntity<List<Estacion>> getTodasEstaciones() {
        Optional<EstacionGeoJSON> geo = repository.findAll().stream().findFirst();
        return geo.map(g -> new ResponseEntity<>(g.getFeatures(), HttpStatus.OK))
                  .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Devuelve las provincias únicas de las estaciones.
     */
    @GetMapping("/estaciones/provincia")
    public ResponseEntity<List<String>> getProvincias() {
        Optional<EstacionGeoJSON> geo = repository.findAll().stream().findFirst();

        if (geo.isPresent()) {
            Set<String> provincias = geo.get().getFeatures().stream()
                .map(e -> e.getProperties().getProvincia())
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            List<String> result = new ArrayList<>(provincias);
            Collections.sort(result);
            return new ResponseEntity<>(result, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    /**
     * Devuelve las estaciones por provincia.
     */
    @GetMapping("/estaciones/provincia/{provincia}")
    public ResponseEntity<List<Estacion>> getEstacionesPorProvincia(@PathVariable String provincia) {
        Optional<EstacionGeoJSON> geo = repository.findAll().stream().findFirst();

        if (geo.isPresent()) {
            List<Estacion> estacionesFiltradas = geo.get().getFeatures().stream()
                .filter(e -> provincia.equalsIgnoreCase(e.getProperties().getProvincia()))
                .collect(Collectors.toList());

            return new ResponseEntity<>(estacionesFiltradas, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Devuelve estaciones con alerta activa.
     */
    @GetMapping("/estaciones/alertas")
    public ResponseEntity<List<Estacion>> getEstacionesConAlerta() {
        Optional<EstacionGeoJSON> geo = repository.findAll().stream().findFirst();

        if (geo.isPresent()) {
            List<Estacion> estacionesConAlerta = geo.get().getFeatures().stream()
                .filter(e -> Boolean.TRUE.equals(e.getProperties().getAlertActive()))
                .collect(Collectors.toList());

            return new ResponseEntity<>(estacionesConAlerta, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
