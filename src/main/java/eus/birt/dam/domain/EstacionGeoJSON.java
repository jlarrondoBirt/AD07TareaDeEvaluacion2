package eus.birt.dam.domain;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.mongodb.client.model.geojson.Geometry;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Document(collection = "estaciones")  // la colección de MongoDB
public class EstacionGeoJSON {

    @Id
    @JsonProperty("_id")
    private String id;

    @JsonProperty("type")
    private String type;

    @JsonProperty("name")
    private String name;

    @JsonProperty("features")
    private List<Estacion> features;

	public List<Estacion> getFeatures() {
		return features;
	}

	public void setFeatures(List<Estacion> features) {
		this.features = features;
	}
    
    
}
