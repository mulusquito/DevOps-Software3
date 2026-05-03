package com.aeropuerto.flytrack.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Formulario de alta de pasajero con datos básicos de contacto e identificación.
 */
public class RegistroForm {

    @NotBlank(message = "Indique su nombre completo.")
    @Size(max = 160, message = "El nombre no puede superar 160 caracteres.")
    private String nombreCompleto;

    @NotBlank(message = "Indique su número de cédula o documento.")
    @Size(max = 64, message = "El documento no puede superar 64 caracteres.")
    private String documentoIdentidad;

    @NotBlank(message = "Indique su correo electrónico.")
    @Email(message = "Introduzca un correo electrónico válido.")
    @Size(max = 120, message = "El correo es demasiado largo.")
    private String email;

    @NotBlank(message = "Indique un número de teléfono de contacto.")
    @Pattern(
            regexp = "^[0-9+\\s().-]{7,20}$",
            message = "Introduzca un teléfono válido (7 a 20 dígitos o símbolos +, espacio, guion)."
    )
    private String telefono;

    @Size(max = 80, message = "La nacionalidad no puede superar 80 caracteres.")
    private String nacionalidad;

    @Size(max = 120, message = "La ciudad no puede superar 120 caracteres.")
    private String ciudadResidencia;

    @NotBlank(message = "Escriba una contraseña.")
    @Size(min = 3, max = 6, message = "La contraseña no puede superar 6 caracteres y debe tener al menos 3.")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[^A-Za-z0-9\\s]).{3,6}$",
            message = "La contraseña debe incluir una letra mayúscula, un número y un carácter especial (máximo 6 caracteres)."
    )
    private String password;

    @NotBlank(message = "Confirme la contraseña.")
    @Size(max = 6, message = "La confirmación no puede superar 6 caracteres.")
    private String confirmarPassword;

    @AssertTrue(message = "Las contraseñas no coinciden.")
    public boolean isPasswordCoincide() {
        return password != null && password.equals(confirmarPassword);
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmarPassword() {
        return confirmarPassword;
    }

    public void setConfirmarPassword(String confirmarPassword) {
        this.confirmarPassword = confirmarPassword;
    }
}
