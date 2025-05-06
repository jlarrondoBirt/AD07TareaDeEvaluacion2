package eus.birt.dam.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import eus.birt.dam.domain.EstacionGeoJSON;


public interface EstacionRepository extends MongoRepository<EstacionGeoJSON, String> {
    // No declaramos métodos custom porque accederemos al array manualmente
}
