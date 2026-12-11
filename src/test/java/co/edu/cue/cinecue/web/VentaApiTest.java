// Habilitación individual: el uso de IA está prohibido por las reglas del curso.
package co.edu.cue.cinecue.web;

import org.springframework.http.MediaType;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class VentaApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void consultaUnaFuncionQueExiste() throws Exception {
        mockMvc.perform(get("/api/funciones/F-101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pelicula").value("El último faro"))
                .andExpect(jsonPath("$.sala").value("3D"))
                .andExpect(jsonPath("$.fecha").value("2026-12-16"))
                .andExpect(jsonPath("$.sillasDisponibles").value(40));
    }
    @Test
void creaUnaVenta() throws Exception {
    String datos = """
            {
                "codigoFuncion": "F-102",
                "cantidad": 2,
                "edad": 30,
                "correo": "ana@correo.com"
            }
            """;

    mockMvc.perform(post("/api/ventas")
            .contentType(MediaType.APPLICATION_JSON)
            .content(datos))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", matchesPattern("/api/ventas/\\d+")))
            .andExpect(jsonPath("$.codigoFuncion").value("F-102"))
            .andExpect(jsonPath("$.total").value(24000))
            .andExpect(jsonPath("$.estado").value("ACTIVA"));
}
@Test
void rechazaVentaSinCorreo() throws Exception {
    String datos = """
            {
                "codigoFuncion": "F-102",
                "cantidad": 2,
                "edad": 30
            }
            """;

    mockMvc.perform(post("/api/ventas")
            .contentType(MediaType.APPLICATION_JSON)
            .content(datos))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.mensaje").value("El correo es obligatorio"));
}

@Test
void rechazaVentaConOnceBoletas() throws Exception {
    String datos = """
            {
                "codigoFuncion": "F-102",
                "cantidad": 11,
                "edad": 30,
                "correo": "ana@correo.com"
            }
            """;

    mockMvc.perform(post("/api/ventas")
            .contentType(MediaType.APPLICATION_JSON)
            .content(datos))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.mensaje").value("La cantidad de boletas debe estar entre 1 y 10"));
}
}
