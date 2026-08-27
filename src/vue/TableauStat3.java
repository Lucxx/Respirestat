package vue;

import javax.swing.table.AbstractTableModel;

import controleur.ConvertCSV;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class TableauStat3 extends AbstractTableModel{
	private static final long serialVersionUID = 1L;
	private final String[] entetes = { "Départements", "NO2", "PM10", "PM25" };
	private final HashMap<String, Double> moyenneDptsNO2;
	private final HashMap<String, Double> moyenneDptsPM10;
	private final HashMap<String, Double> moyenneDptsPM25;
	private final List<String> dptsTrie;
	
	public TableauStat3(HashMap<String, Double> moyenneDptsNO2,
		HashMap<String, Double> moyenneDptsPM10,
		HashMap<String, Double> moyenneDptsPM25) {
		this.moyenneDptsNO2 = moyenneDptsNO2;
		this.moyenneDptsPM10 = moyenneDptsPM10;
		this.moyenneDptsPM25 = moyenneDptsPM25;

	// Tri des départements par somme des 3 polluants, du plus pollué au moins pollué
		dptsTrie = new ArrayList<>(ConvertCSV.listeDepartements);
		Collections.sort(dptsTrie, new Comparator<String>() {
			public int compare(String d1, String d2) {
				double total1 = moyenneDptsNO2.getOrDefault(d1, 0.0)
						+ moyenneDptsPM10.getOrDefault(d1, 0.0)
						+ moyenneDptsPM25.getOrDefault(d1, 0.0);
				double total2 = moyenneDptsNO2.getOrDefault(d2, 0.0)
						+ moyenneDptsPM10.getOrDefault(d2, 0.0)
						+ moyenneDptsPM25.getOrDefault(d2, 0.0);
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
		return dptsTrie.size();
	}
	

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch (columnIndex) {
		case 0:
			return dptsTrie.get(rowIndex);
		case 1:
			return moyenneDptsNO2.get(dptsTrie.get(rowIndex));
		case 2:
			return moyenneDptsPM10.get(dptsTrie.get(rowIndex));
		case 3:
			return moyenneDptsPM25.get(dptsTrie.get(rowIndex));
		default:
			throw new IllegalArgumentException();
		}
	}
}
