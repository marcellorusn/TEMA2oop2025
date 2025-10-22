package ro.emanuel.cantari;

import java.util.ArrayList;

import ro.emanuel.cantari.dao.CantareDAO;
import ro.emanuel.cantari.pojo.Cantare;

public class MainCantareDAO {

	public static void main(String[] args) throws Exception {

		//  Read
		ArrayList<Cantare> cantari = CantareDAO.getAll();

		for (Cantare c : cantari) {
			System.out.println(c);
		}

		// Insert
		// Cantare noua = new Cantare("Mozart", "Austria", 1200);
		// CantareDAO.createCantare(noua);

		// Delete
		// boolean deleted = CantareDAO.deleteCantare(5);
		// if (deleted) {
		// System.out.println("Cantarea a fost ștearsa!");
		// } else {
		// System.out.println("Cantarea nu a fost gasita!");
		// }

		// Update
		// Cantare c = new Cantare(2, "Beethoven", "Germania", 2300);
		// CantareDAO.update(c);
	}
}