package com.aeropuerto.flytrack.service;

import com.aeropuerto.flytrack.dto.ReporteCreateRequest;
import com.aeropuerto.flytrack.dto.ReporteCreateResponse;
import com.aeropuerto.flytrack.entity.Equipaje;
import com.aeropuerto.flytrack.entity.Vuelo;
import com.aeropuerto.flytrack.exception.EquipajeNoRegistradoException;
import com.aeropuerto.flytrack.exception.VueloNotFoundException;
import com.aeropuerto.flytrack.repository.EquipajeRepository;
import com.aeropuerto.flytrack.repository.ReporteEquipajeRepository;
import com.aeropuerto.flytrack.repository.VueloRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReporteEquipajeServiceTest {

    @Mock
    private ReporteEquipajeRepository reporteEquipajeRepository;
    @Mock
    private VueloRepository vueloRepository;
    @Mock
    private EquipajeRepository equipajeRepository;

    @InjectMocks
    private ReporteEquipajeService reporteEquipajeService;

    @Test
    void crear_ok_guardaYDevuelveNumero() {
        when(vueloRepository.findByNumeroVueloIgnoreCase("AV456")).thenReturn(Optional.of(new Vuelo()));
        when(equipajeRepository.findByNumeroVueloIgnoreCaseAndNumeroEquipajeIgnoreCase("AV456", "EQ-45601"))
                .thenReturn(Optional.of(new Equipaje()));
        when(reporteEquipajeRepository.existsByNumeroReporte(anyString())).thenReturn(false);

        ReporteCreateRequest req = new ReporteCreateRequest("AV456", "EQ-45601", "Maleta rayada");
        ReporteCreateResponse res = reporteEquipajeService.crear(req);

        assertThat(res.numeroReporte()).startsWith("REP-");
        assertThat(res.mensaje()).contains(res.numeroReporte());
        verify(reporteEquipajeRepository).save(any());
    }

    @Test
    void crear_vueloInexistente_lanza() {
        when(vueloRepository.findByNumeroVueloIgnoreCase("ZZ")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> reporteEquipajeService.crear(new ReporteCreateRequest("ZZ", "EQ-1", "x")))
                .isInstanceOf(VueloNotFoundException.class);
    }

    @Test
    void crear_equipajeNoRegistrado_lanza() {
        when(vueloRepository.findByNumeroVueloIgnoreCase("AV456")).thenReturn(Optional.of(new Vuelo()));
        when(equipajeRepository.findByNumeroVueloIgnoreCaseAndNumeroEquipajeIgnoreCase("AV456", "EQ-999"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> reporteEquipajeService.crear(new ReporteCreateRequest("AV456", "EQ-999", "x")))
                .isInstanceOf(EquipajeNoRegistradoException.class);
    }

    @Test
    void crear_recortaEspaciosEnBlanco() {
        when(vueloRepository.findByNumeroVueloIgnoreCase("AV456")).thenReturn(Optional.of(new Vuelo()));
        when(equipajeRepository.findByNumeroVueloIgnoreCaseAndNumeroEquipajeIgnoreCase("AV456", "EQ-45601"))
                .thenReturn(Optional.of(new Equipaje()));
        when(reporteEquipajeRepository.existsByNumeroReporte(anyString())).thenReturn(false);

        reporteEquipajeService.crear(new ReporteCreateRequest("  AV456  ", "  EQ-45601  ", "  problema  "));

        ArgumentCaptor<com.aeropuerto.flytrack.entity.ReporteEquipaje> cap =
                ArgumentCaptor.forClass(com.aeropuerto.flytrack.entity.ReporteEquipaje.class);
        verify(reporteEquipajeRepository).save(cap.capture());
        assertThat(cap.getValue().getNumeroVuelo()).isEqualTo("AV456");
        assertThat(cap.getValue().getNumeroEquipaje()).isEqualTo("EQ-45601");
        assertThat(cap.getValue().getDescripcionProblema()).isEqualTo("problema");
    }
}
