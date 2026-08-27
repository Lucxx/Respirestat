package vue;

import javax.swing.table.AbstractTableModel;

import model.CoordGPS;
import model.Etablissement;

public class TableauStat1 extends AbstractTableModel{
	private static final long serialVersionUID = 1L;
	private static final CoordGPS CENTRE_PARIS = new CoordGPS(48.8600, 2.3477); // Point kilométrique 0 de Paris
	private final String[] entetes = { "", "NO2", "PM10", "PM25" };	
	private final Etablissement[] etabs;
	private final int annee;
	public TableauStat1(Etablissement[] contents, int annee) {
		etabs = contents;
		this.annee = annee;
		entetes[0]=String.valueOf(annee);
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
		return 6;
	}
	
	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		if(columnIndex==0){
			switch (rowIndex) {

			case 0:
				// Identifiant
				return "Identifiant";

			case 1:
				// Nom
				return "Nom";

			case 2:
				// Ville
				return "Ville";

			case 3:
				// Département
				return "Département";

			case 4:
				// PM25
				return "Taux";
				
			case 5:
				// Distance à Paris
				return "Distance à Paris";

			default:
				throw new IllegalArgumentException();
			}
		}else {
			switch (rowIndex) {

			case 0:
				// Identifiant
				return etabs[columnIndex-1].getIdentifiant();

			case 1:
				// Nom
				return etabs[columnIndex-1].getNomEtablissement();

			case 2:
				// Ville
				return etabs[columnIndex-1].getLieu().getVille();

			case 3:
				// Département
				return etabs[columnIndex-1].getLieu().getDepartement();

			case 4:
				// PM25
				if(columnIndex == 1) return String.valueOf(etabs[0].getPollutionNO2(annee));
				if(columnIndex == 2) return String.valueOf(etabs[1].getPollutionPM10(annee));
				return etabs[columnIndex-1].getPollutionPM25(annee);
				
			case 5:
				// Distance à Paris en km (arrondie à 2 décimales)
				double dist = etabs[columnIndex-1].getCoordonnees().distanceTo(CENTRE_PARIS);
				return String.format("%.2f km", dist);

			default:
				throw new IllegalArgumentException();
			}
		}
	}
	
	public Class<?> getColumnClass(int columnIndex) {
		return String.class;
	}
}
