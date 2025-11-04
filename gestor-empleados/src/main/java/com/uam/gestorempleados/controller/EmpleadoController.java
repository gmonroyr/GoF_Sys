import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import business.DepartamentoService;
import dal.entity.Empleado;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    @Autowired
    private DepartamentoService departamentoService;

    @GetMapping("/{id}")
    public ResponseEntity<List<Empleado>> getEmpleadoById(@PathVariable("id") int id) {
        List<Empleado> empleados = departamentoService.searchById(id);
        return ResponseEntity.ok(empleados);
    }

    @PostMapping
    public ResponseEntity<Empleado> createEmpleado(@RequestBody Empleado empleado) {
        // Implementar la lógica para crear un empleado
        // departamentoService.createEmpleado(empleado);
        return ResponseEntity.status(201).body(empleado); // Cambiar esto para devolver el empleado creado
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> updateEmpleado(@PathVariable("id") int id, @RequestBody Empleado empleado) {
        // Implementar la lógica para actualizar un empleado
        // departamentoService.updateEmpleado(id, empleado);
        return ResponseEntity.ok(empleado); // Cambiar esto para devolver el empleado actualizado
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpleado(@PathVariable("id") int id) {
        // Implementar la lógica para eliminar un empleado
        // departamentoService.deleteEmpleado(id);
        return ResponseEntity.noContent().build();
    }
}