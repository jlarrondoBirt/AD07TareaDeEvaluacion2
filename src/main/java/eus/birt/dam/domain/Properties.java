package eus.birt.dam.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Properties {

    @JsonProperty("codigo")
    private String codigo;

    @JsonProperty("nombre")
    private String nombre;

    @JsonProperty("provincia")
    private String provincia;

    @JsonProperty("alertActive")
    private Boolean alertActive;

	public Boolean getAlertActive() {
		return alertActive;
	}

	public void setAlertActive(Boolean alertActive) {
		this.alertActive = alertActive;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}
    
    

    // otros campos que necesites
}

