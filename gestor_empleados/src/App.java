import business.DepartamentoService;
import dal.entity.Empleado;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.SwingUtilities;
import pl.AppUI;

public class App {
    private final DepartamentoService service = new DepartamentoService();
    private final DefaultListModel<Empleado> listModel = new DefaultListModel<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppUI().createAndShowGui());
    }

}
