package ro.emanuel.scoala;

import java.util.ArrayList;

import ro.emanuel.scoala.dao.ElevDAO;
import ro.emanuel.scoala.pojo.Elev;

public class MainElevDAO {

	public static void main(String[] args) throws Exception {

		// Read

		ArrayList<Elev> elevi = ElevDAO.getAll();
		for (Elev e : elevi)
			System.out.println(e);
		// Insert

		// Elev e1 = new Elev("Marius", "fotbal", 10);
		// ElevDAO.createElev(e1);

		// Delete

		//boolean deleted = ElevDAO.deleteElev(4);
		//if (deleted)
			//System.out.println("Elevul cu ID 4 a fost sters.");
		//else
			//System.out.println("Nu s-a gasit elevul de sters.");

		// Update

		// Elev elevModificat = new Elev(2, "Sasha", "volei", 8);
		// ElevDAO.updateElev(elevModificat);

	}
}