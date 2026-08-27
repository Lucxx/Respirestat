package vue;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import controleur.ConvertCSV;

public class TableauStat2 extends AbstractTableModel{
	private static final long serialVersionUID = 1L;
	private final String[] entetes = { "Villes", "NO2", "PM10", "PM25" };	
	private final HashMap<String, Double> moyenneVillesNO2;
	private final HashMap<String, Double> moyenneVillesPM10;
	private final HashMap<String, Double> moyenneVillesPM25;
	private final List<String> villesTrie;
	
	public TableauStat2(HashMap<String, Double> moyenneVillesNO2, HashMap<String, Double> moyenneVillesPM10, HashMap<String, Double> moyenneVillesPM25) {
		this.moyenneVillesNO2 = moyenneVillesNO2;
		this.moyenneVillesPM10 = moyenneVillesPM10;
		this.moyenneVillesPM25 = moyenneVillesPM25;

		// Tri des villes par somme des 3 polluants, de la plus polluée à la moins polluée
		villesTrie = new ArrayList<>(ConvertCSV.listeVilles);
		Collections.sort(villesTrie, new Comparator<String>() {
			public int compare(String v1, String v2) {
				double total1 = moyenneVillesNO2.getOrDefault(v1, 0.0)
						+ moyenneVillesPM10.getOrDefault(v1, 0.0)
						+ moyenneVillesPM25.getOrDefault(v1, 0.0);
				double total2 = moyenneVillesNO2.getOrDefault(v2, 0.0)
						+ moyenneVillesPM10.getOrDefault(v2, 0.0)
						+ moyenneVillesPM25.getOrDefault(v2, 0.0);
				return Double.compare(total2, total1); // Décroissant
			}
		});
	}
	
	@Override
	public int getColumnCount() {
		return entetes.length;
	}
	@Override
	public String getColumnName(int columnIndex) {
		return entetes[columnIndex];
	}

	@Override
	public int getRowCount() {
		return ConvertCSV.listeVilles.size();
	}
	

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {

			switch (columnIndex) {
			case 0:
				return ConvertCSV.listeVilles.get(rowIndex);
			case 1:
				return moyenneVillesNO2.get(ConvertCSV.listeVilles.get(rowIndex));

			case 2:
				return moyenneVillesPM10.get(ConvertCSV.listeVilles.get(rowIndex));

			case 3:
				return moyenneVillesPM25.get(ConvertCSV.listeVilles.get(rowIndex));

			default:
				throw new IllegalArgumentException();
			}
					
		

	}
	
}
