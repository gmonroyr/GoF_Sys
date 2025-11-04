import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoService {

    @Autowired
    private EmpleadoService empleadoService; // Assuming there's an EmpleadoService for business logic

    @GetMapping("/{id}/empleados")
    public ResponseEntity<List<EmpleadoDto>> getEmpleadosByDepartamentoId(@PathVariable Long id) {
        List<EmpleadoDto> empleados = empleadoService.searchByDepartamentoId(id);
        return ResponseEntity.ok(empleados);
    }

    @PostMapping("/{id}/empleados")
    public ResponseEntity<EmpleadoDto> createEmpleado(@PathVariable Long id, @RequestBody EmpleadoDto empleadoDto) {
        EmpleadoDto createdEmpleado = empleadoService.createEmpleado(id, empleadoDto);
        return ResponseEntity.status(201).body(createdEmpleado);
    }

    @PutMapping("/empleados/{empleadoId}")
    public ResponseEntity<EmpleadoDto> updateEmpleado(@PathVariable Long empleadoId, @RequestBody EmpleadoDto empleadoDto) {
        EmpleadoDto updatedEmpleado = empleadoService.updateEmpleado(empleadoId, empleadoDto);
        return ResponseEntity.ok(updatedEmpleado);
    }

    @DeleteMapping("/empleados/{empleadoId}")
    public ResponseEntity<Void> deleteEmpleado(@PathVariable Long empleadoId) {
        empleadoService.deleteEmpleado(empleadoId);
        return ResponseEntity.noContent().build();
    }
}