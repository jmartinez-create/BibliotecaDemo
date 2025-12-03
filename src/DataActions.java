import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access methods using JDBC.
 * Código original del usuario: sólo se aplicaron correcciones mínimas.
 */
public class DataActions {

	public static List<DTOMainformLlibre> GetAllLlibres() throws SQLException {

		try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/biblioteca", "root", "")) {

			// --- CORRECCIÓN: añadir espacio al final de FROM per evitar "llibreLEFT"
			String sql = "SELECT title, categoria.nom as nomcategoria, npagines, preu FROM llibre "
					+ "LEFT JOIN categoria ON llibre.Categoria = categoria.id";

			// Usar try-with-resources para Statement y ResultSet
			try (Statement statment = con.createStatement();
			     ResultSet result = statment.executeQuery(sql)) {

				List<DTOMainformLlibre> llibres = new ArrayList<>();

				while (result.next()) {
					DTOMainformLlibre llibre = new DTOMainformLlibre();
					llibre.setTitol(result.getString("title"));
					llibre.setCategoria(result.getString("nomcategoria"));
					llibre.setNumPagines(result.getString("npagines"));
					llibre.setPreu(result.getString("preu"));
					llibres.add(llibre);
				}

				return llibres;
			}
		}
	}

	public static List<DTOMainformLlibre> GetLlibresPerCategoria(String categoria) throws SQLException {

		try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/biblioteca", "root", "")) {

			String sql = "SELECT title, categoria.nom as nomcategoria, npagines, preu FROM llibre "
					+ "LEFT JOIN categoria ON llibre.Categoria = categoria.id WHERE categoria.nom = ?";

			try (PreparedStatement statment = con.prepareStatement(sql)) {
				statment.setString(1, categoria);

				try (ResultSet result = statment.executeQuery()) {
					List<DTOMainformLlibre> llibres = new ArrayList<>();

					while (result.next()) {
						DTOMainformLlibre llibre = new DTOMainformLlibre();
						llibre.setTitol(result.getString("title"));
						llibre.setCategoria(result.getString("nomcategoria"));
						llibre.setNumPagines(result.getString("npagines"));
						llibre.setPreu(result.getString("preu"));
						llibres.add(llibre);
					}

					return llibres;
				}
			}
		}
	}

	public static int DoblaPreu() throws SQLException {
		try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/biblioteca", "root", "")) {

			String sql = "UPDATE llibre SET preu = preu * 2";

			try (Statement statment = con.createStatement()) {
				int result = statment.executeUpdate(sql);
				return result;
			}
		}
	}

}
