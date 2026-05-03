package com.aeropuerto.flytrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Datos editables del perfil del pasajero y cambio opcional de contraseña.
 */
public class PerfilForm {

    @NotBlank(message = "Indique su nombre completo.")
    @Size(max = 160, message = "El nombre no puede superar 160 caracteres.")
    private String nombreCompleto;

    @NotBlank(message = "Indique su cédula o documento.")
    @Size(max = 64, message = "El documento no puede superar 64 caracteres.")
    private String documentoIdentidad;

    @NotBlank(message = "Indique un teléfono de contacto.")
    @Pattern(
            regexp = "^[0-9+\\s().-]{7,20}$",
            message = "Introduzca un teléfono válido (7 a 20 dígitos o símbolos +, espacio, guion)."
    )
    private String telefono;

    @Size(max = 80, message = "La nacionalidad no puede superar 80 caracteres.")
    private String nacionalidad;

    @Size(max = 120, message = "La ciudad no puede superar 120 caracteres.")
    private String ciudadResidencia;

    /** Solo si desea cambiar la contraseña. */
    private String passwordActual;

    /** Nueva contraseña (validación de longitud en el servicio si se completa). */
    private String nuevaPassword;

    private String confirmarNuevaPassword;

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(String documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getCiudadResidencia() {
        return ciudadResidencia;
    }

    public void setCiudadResidencia(String ciudadResidencia) {
        this.ciudadResidencia = ciudadResidencia;
    }

    public String getPasswordActual() {
        return passwordActual;
    }

    public void setPasswordActual(String passwordActual) {
        this.passwordActual = passwordActual;
    }

    public String getNuevaPassword() {
        return nuevaPassword;
    }

    public void setNuevaPassword(String nuevaPassword) {
        this.nuevaPassword = nuevaPassword;
    }

    public String getConfirmarNuevaPassword() {
        return confirmarNuevaPassword;
    }

    public void setConfirmarNuevaPassword(String confirmarNuevaPassword) {
        this.confirmarNuevaPassword = confirmarNuevaPassword;
    }
}
