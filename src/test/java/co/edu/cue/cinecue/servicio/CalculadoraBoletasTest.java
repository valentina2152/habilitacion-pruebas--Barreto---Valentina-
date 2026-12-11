// Habilitación individual: el uso de IA está prohibido por las reglas del curso.
package co.edu.cue.cinecue.servicio;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import co.edu.cue.cinecue.modelo.TipoSala;
import java.time.DayOfWeek;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculadoraBoletasTest {

    private final CalculadoraBoletas calculadora = new CalculadoraBoletas();

    @ParameterizedTest(name = "{0}, {1} boletas, {2} años, {3}, preferencial {4}: {5}")
    @CsvSource({
         "DOS_D, 3, 30, FRIDAY, false, 36000",    
        "DOS_D, 2, 30, THURSDAY, false, 24000",  
        "VIP, 3, 70, TUESDAY, false, 45000",     
        "TRES_D, 2, 11, FRIDAY, false, 22400",   
        "TRES_D, 2, 60, FRIDAY, false, 19200",   
        "DOS_D, 4, 30, WEDNESDAY, false, 38400", 
        "VIP, 1, 8, SATURDAY, true, 21500",      
        "DOS_D, 5, 30, THURSDAY, false, 48000",  
        "DOS_D, 10, 30, THURSDAY, false, 96000", 
        "DOS_D, 2, 8, WEDNESDAY, true, 21440"    
    })
    void calculaElTotalDeLaCompra(TipoSala sala, int cantidad, int edad, DayOfWeek dia,
                                  boolean preferencial, long esperado) {
        assertThat(calculadora.calcularTotal(sala, cantidad, edad, dia, preferencial)).isEqualTo(esperado);
    }
    @Test
void rechazaCeroBoletas() {
    assertThatThrownBy(() ->
            calculadora.calcularTotal(TipoSala.DOS_D, 0, 30, DayOfWeek.THURSDAY, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("La cantidad de boletas debe estar entre 1 y 10 ");
}

@Test
void rechazaEdadMayorA120() {
    assertThatThrownBy(() ->
            calculadora.calcularTotal(TipoSala.DOS_D, 2, 121, DayOfWeek.THURSDAY, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("La edad debe estar entre 0 y 120");
}
}
