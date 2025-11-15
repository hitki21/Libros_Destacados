package Service;

import DAO.LibroDAO;
import Model.Libro;
import java.sql.SQLException;
import java.util.List;

public class LibroService {

    private LibroDAO libroDAO;

    public LibroService() {
        this.libroDAO = new LibroDAO();
    }

    public List<Libro> listarTodos() throws SQLException {
        return libroDAO.listarTodos();
    }

    public List<Libro> listarDestacados() throws SQLException {
        return libroDAO.listarDestacados();
    }

    public int guardar(Libro libro) throws SQLException {
        if (libro.getIdLibro() == 0) {
            return libroDAO.insertar(libro);
        } else {
            return libroDAO.actualizar(libro);
        }
    }

    public int actualizarDestacado(int idLibro, boolean destacado) throws SQLException {
        return libroDAO.actualizarDestacado(idLibro, destacado);
    }

    public int eliminar(int idLibro) throws SQLException {
        return libroDAO.eliminar(idLibro);
    }
}
