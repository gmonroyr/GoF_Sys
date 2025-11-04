import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import dal.entity.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    // Aquí se pueden agregar métodos personalizados para consultas específicas si es necesario
}