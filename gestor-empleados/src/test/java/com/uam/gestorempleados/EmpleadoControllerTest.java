import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.uam.gestorempleados.controller.EmpleadoController;
import com.uam.gestorempleados.dto.EmpleadoDto;
import com.uam.gestorempleados.service.DepartamentoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

@WebMvcTest(EmpleadoController.class)
public class EmpleadoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private DepartamentoService departamentoService;

    @InjectMocks
    private EmpleadoController empleadoController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetEmpleadoById() throws Exception {
        EmpleadoDto empleadoDto = new EmpleadoDto(1, "John", "Doe", "IT");
        when(departamentoService.searchById(1)).thenReturn(Collections.singletonList(empleadoDto));

        mockMvc.perform(get("/empleados/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("John"))
                .andExpect(jsonPath("$[0].apellido").value("Doe"));
    }

    @Test
    public void testCreateEmpleado() throws Exception {
        EmpleadoDto empleadoDto = new EmpleadoDto(2, "Jane", "Doe", "HR");
        when(departamentoService.createEmpleado(any(EmpleadoDto.class))).thenReturn(empleadoDto);

        mockMvc.perform(post("/empleados")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nombre\":\"Jane\",\"apellido\":\"Doe\",\"departamento\":\"HR\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Jane"))
                .andExpect(jsonPath("$.apellido").value("Doe"));
    }

    @Test
    public void testUpdateEmpleado() throws Exception {
        EmpleadoDto empleadoDto = new EmpleadoDto(1, "John", "Smith", "IT");
        when(departamentoService.updateEmpleado(anyInt(), any(EmpleadoDto.class))).thenReturn(empleadoDto);

        mockMvc.perform(put("/empleados/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nombre\":\"John\",\"apellido\":\"Smith\",\"departamento\":\"IT\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.apellido").value("Smith"));
    }

    @Test
    public void testDeleteEmpleado() throws Exception {
        doNothing().when(departamentoService).deleteEmpleado(1);

        mockMvc.perform(delete("/empleados/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }
}