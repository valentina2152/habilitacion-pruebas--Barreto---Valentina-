// Habilitación individual: el uso de IA está prohibido por las reglas del curso.
package co.edu.cue.cinecue.servicio;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import co.edu.cue.cinecue.modelo.Funcion;
import co.edu.cue.cinecue.modelo.TipoSala;
import co.edu.cue.cinecue.modelo.Venta;
import co.edu.cue.cinecue.repositorio.FuncionRepositorio;
import co.edu.cue.cinecue.repositorio.VentaRepositorio;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(ServicioVentas.class)
class VentaIntegracionTest {

    @Autowired
    private ServicioVentas servicio;

    @Autowired
    private FuncionRepositorio funciones;

    @Autowired
    private VentaRepositorio ventas;

    @Test
    void anularUnaVentaDevuelveLasSillasALaFuncion() {
        crearFuncion("F-900", TipoSala.VIP, LocalDate.of(2026, 12, 19), 10);
        DetalleVenta venta = servicio.vender("F-900", 2, 30, false, "luis@correo.com");

        DetalleVenta anulada = servicio.anular(venta.id());

        assertThat(anulada.estado()).isEqualTo("ANULADA");
        assertThat(ventas.findById(venta.id()).orElseThrow().estaAnulada()).isTrue();
        assertThat(funciones.findById("F-900").orElseThrow().getSillasDisponibles()).isEqualTo(10);
    }

    @Test
    void guardaLaVentaYDescuentaLasSillas() {
        crearFuncion("F-501", TipoSala.DOS_D, LocalDate.of(2026, 12, 18), 50);
        DetalleVenta venta = servicio.vender("F-501", 3, 30, false, "ana@correo.com");

        assertThat(venta.total()).isEqualTo(36000L);

        
        Venta ventaGuardada = ventas.findById(venta.id()).orElseThrow();
        assertThat(ventaGuardada.getTotal()).isEqualTo(36000L);
        assertThat(ventaGuardada.getCantidad()).isEqualTo(3);
        assertThat(ventaGuardada.getCorreo()).isEqualTo("ana@correo.com");

      
        Funcion funcion = funciones.findById("F-501").orElseThrow();
        assertThat(funcion.getSillasDisponibles()).isEqualTo(47);
    }

    @Test
void rechazaLaVentaSiNoAlcanzanLasSillas() {
    
    crearFuncion("F-502", TipoSala.DOS_D, LocalDate.of(2026, 12, 18), 4);

    assertThatThrownBy(() ->
            servicio.vender("F-502", 5, 30, false, "ana@correo.com"))
            .isInstanceOf(OperacionNoPermitidaException.class)
            .hasMessage("Solo quedan 4 sillas para la función F-502");

    assertThat(ventas.count()).isEqualTo(0L);
    Funcion funcion = funciones.findById("F-502").orElseThrow();
    assertThat(funcion.getSillasDisponibles()).isEqualTo(4);
}

@Test
void aplicaElDescuentoDelMiercoles() {
   
    crearFuncion("F-503", TipoSala.TRES_D, LocalDate.of(2026, 12, 16), 30);

    DetalleVenta venta = servicio.vender("F-503", 2, 30, false, "ana@correo.com");
    assertThat(venta.total()).isEqualTo(25600L);

    Venta ventaGuardada = ventas.findById(venta.id()).orElseThrow();
    assertThat(ventaGuardada.getTotal()).isEqualTo(25600L);
}
@Test
void quedanCeroSillas() {
    crearFuncion("F-504", TipoSala.DOS_D, LocalDate.of(2026, 12, 18), 2);

    servicio.vender("F-504", 2, 30, false, "ana@correo.com");

    Funcion funcion = funciones.findById("F-504").orElseThrow();
    assertThat(funcion.getSillasDisponibles()).isEqualTo(0);
}
    private Funcion crearFuncion(String codigo, TipoSala sala, LocalDate fecha, int sillas) {
        return funciones.save(new Funcion(codigo, "Película de prueba", sala, fecha, sillas));
    }
}