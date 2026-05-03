package com.aeropuerto.flytrack.service;

import com.aeropuerto.flytrack.dto.PuertaResponse;
import com.aeropuerto.flytrack.entity.Vuelo;
import com.aeropuerto.flytrack.exception.VueloNotFoundException;
import com.aeropuerto.flytrack.repository.VueloRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VueloServiceTest {

    @Mock
    private VueloRepository vueloRepository;

    @InjectMocks
    private VueloService vueloService;

    @Test
    void obtenerPuerta_vueloCancelado_sinPuerta() {
        when(vueloRepository.findByNumeroVueloIgnoreCase("AV555")).thenReturn(Optional.of(vueloCancelado()));

        PuertaResponse r = vueloService.obtenerPuerta("AV555");

        assertThat(r.puerta()).isNull();
        assertThat(r.mensaje()).contains("cancelado");
    }

    @Test
    void obtenerNotificacion_retrasadoSinNuevaHora_mensajeInformativo() {
        Vuelo v = new Vuelo();
        v.setNumeroVuelo("AV100");
        v.setEstado("RETRASADO");
        v.setNuevoHorario(null);
        when(vueloRepository.findByNumeroVueloIgnoreCase("AV100")).thenReturn(Optional.of(v));

        assertThat(vueloService.obtenerNotificacion("AV100").mensaje()).contains("RETRASO").contains("confirmada");
    }

    @Test
    void obtenerPuerta_cambioPuerta_devuelveNuevaPuerta() {
        Vuelo v = new Vuelo();
        v.setNumeroVuelo("AV789");
        v.setEstado("CAMBIO DE PUERTA");
        v.setPuertaEmbarque("A05");
        v.setNuevaPuerta("D03");
        when(vueloRepository.findByNumeroVueloIgnoreCase("AV789")).thenReturn(Optional.of(v));

        PuertaResponse r = vueloService.obtenerPuerta("AV789");

        assertThat(r.puerta()).isEqualTo("D03");
        assertThat(r.mensaje()).contains("D03");
    }

    @Test
    void buscar_vueloInexistente_lanza() {
        when(vueloRepository.findByNumeroVueloIgnoreCase("XX")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> vueloService.obtenerItinerario("XX"))
                .isInstanceOf(VueloNotFoundException.class);
    }

    private static Vuelo vueloCancelado() {
        Vuelo v = new Vuelo();
        v.setNumeroVuelo("AV555");
        v.setEstado("CANCELADO");
        v.setDestino("Santa Marta");
        v.setHoraLlegada(LocalDateTime.of(2025, 5, 16, 8, 0));
        v.setPuertaEmbarque("B12");
        return v;
    }
}
