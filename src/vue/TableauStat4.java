package vue;

import javax.swing.table.AbstractTableModel;

import controleur.ConvertCSV;
import controleur.StatEtab;

public class TableauStat4 extends AbstractTableModel {
	private static final long serialVersionUID = 1L;

	private final String[] entetes;
	private final int polluant; // 0=NO2, 1=PM10, 2=PM25

	public TableauStat4(int polluant) {
		this.polluant = polluant;
		String nom = polluant == 0 ? "NO2" : polluant == 1 ? "PM10" : "PM25";
		this.entetes = new String[]{
			"Département",
			nom + " 2012→2013",
			nom + " 2013→2014",
			nom + " 2014→2015",
			nom + " 2015→2016",
			nom + " 2016→2017"
		};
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
		return ConvertCSV.listeDepartements.size();
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		String dpt = ConvertCSV.listeDepartements.get(rowIndex);

		if (columnIndex == 0) return dpt;

		int anneeA = 2012 + (columnIndex - 1);
		int anneeB = 2013 + (columnIndex - 1);

		double moyA, moyB;
		if (polluant == 0) {
			moyA = StatEtab.getMoyennePolluantNO2Dpt(ConvertCSV.listeEtab, dpt, anneeA);
			moyB = StatEtab.getMoyennePolluantNO2Dpt(ConvertCSV.listeEtab, dpt, anneeB);
		} else if (polluant == 1) {
			moyA = StatEtab.getMoyennePolluantPM10Dpt(ConvertCSV.listeEtab, dpt, anneeA);
			moyB = StatEtab.getMoyennePolluantPM10Dpt(ConvertCSV.listeEtab, dpt, anneeB);
		} else {
			moyA = StatEtab.getMoyennePolluantPM25Dpt(ConvertCSV.listeEtab, dpt, anneeA);
			moyB = StatEtab.getMoyennePolluantPM25Dpt(ConvertCSV.listeEtab, dpt, anneeB);
		}

		if (moyA == 0) return "N/A";
		double evol = ((moyB - moyA) / moyA) * 100;
		return String.format("%.2f%%", evol);
	}
}