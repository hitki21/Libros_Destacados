package DAO;

import Model.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    private Connection obtenerConexion() throws SQLException {
        return Conexion.getConexion();
    }

    // Listar todos los libros
    public List<Libro> listarTodos() throws SQLException {
        List<Libro> lista = new ArrayList<>();

        String sql = "SELECT id_libro, titulo, autor, anio, editorial, destacado FROM libros";

        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Libro l = new Libro();
                l.setIdLibro(rs.getInt("id_libro"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor"));
                l.setAnio(rs.getInt("anio"));
                l.setEditorial(rs.getString("editorial"));
                l.setDestacado(rs.getInt("destacado") == 1);

                lista.add(l);
            }
        }

        return lista;
    }

    // Listar solo destacados
    public List<Libro> listarDestacados() throws SQLException {
        List<Libro> lista = new ArrayList<>();

        String sql = "SELECT id_libro, titulo, autor, anio, editorial, destacado " +
                     "FROM libros WHERE destacado = 1";

        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Libro l = new Libro();
                l.setIdLibro(rs.getInt("id_libro"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor"));
                l.setAnio(rs.getInt("anio"));
                l.setEditorial(rs.getString("editorial"));
                l.setDestacado(true);

                lista.add(l);
            }
        }

        return lista;
    }

    // Insertar libro
    public int insertar(Libro libro) throws SQLException {
        String sql = "INSERT INTO libros (titulo, autor, anio, editorial, destacado) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setInt(3, libro.getAnio());
            ps.setString(4, libro.getEditorial());
            ps.setInt(5, libro.isDestacado() ? 1 : 0);

            return ps.executeUpdate();
        }
    }

    // Actualizar libro completo
    public int actualizar(Libro libro) throws SQLException {
        String sql = "UPDATE libros " +
                     "SET titulo = ?, autor = ?, anio = ?, editorial = ?, destacado = ? " +
                     "WHERE id_libro = ?";

        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setInt(3, libro.getAnio());
            ps.setString(4, libro.getEditorial());
            ps.setInt(5, libro.isDestacado() ? 1 : 0);
            ps.setInt(6, libro.getIdLibro());

            return ps.executeUpdate();
        }
    }

    // Actualizar solo el campo destacado
    public int actualizarDestacado(int idLibro, boolean destacado) throws SQLException {
        String sql = "UPDATE libros SET destacado = ? WHERE id_libro = ?";

        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, destacado ? 1 : 0);
            ps.setInt(2, idLibro);

            return ps.executeUpdate();
        }
    }

    // Eliminar libro (opcional)
    public int eliminar(int idLibro) throws SQLException {
        String sql = "DELETE FROM libros WHERE id_libro = ?";

        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idLibro);
            return ps.executeUpdate();
        }
    }
}
