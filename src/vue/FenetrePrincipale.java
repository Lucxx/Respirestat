package vue;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.io.File;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

import controleur.ConvertCSV;
import controleur.StatEtab;
import model.Etablissement;

public class FenetrePrincipale extends JFrame{
	private static final long serialVersionUID = 1L;
	private String csvPath;
	private static String csvFileName = "ecoles-creches-idf.csv";
	public FenetrePrincipale(){
		super();
		build();
	}

	private void build(){
		File f;
		String message="";
        do {
        	csvPath = JOptionPane.showInputDialog( "Entrez le chemin vers le fichier : "+csvFileName );
			f = new File(csvPath+"/"+csvFileName);
			if(!f.exists())
				message = "Le fichier n'a pas été trouvé.";
			else
				message = "Le fichier a été trouvé.";
			JOptionPane.showMessageDialog(null, message+"\n"+csvPath+"/"+csvFileName);	
        }while(!f.exists());
		ConvertCSV.chargerEtablissements(csvPath+"/"+csvFileName);
		
		setTitle("RespireStat");
		setSize(960,720);
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setContentPane(buildContentPaneHomePage());
	}
	private JPanel buildContentPaneHomePage(){
		System.out.println("Build content pane");
		JPanel panel = new JPanel();
		panel.setLayout(new FlowLayout());

		//ONGLETS
		JTabbedPane onglets = new JTabbedPane(SwingConstants.TOP);
		onglets.setPreferredSize(new Dimension(900,680));

		//ONGLET 1
		JPanel onglet1 = new JPanel();
		JLabel label;
		label = new JLabel();
		label.setText("<html><body><p style='text-align:center'>Ouverture du fichier"+csvPath+"/"+csvFileName+"<br>Bienvenue sur l'application RespireStat<br /><br />Cliquez sur un des onglets pour accéder aux statistiques</p></body></html>");
		panel.add(label);
		onglet1.add(label);


		onglets.addTab("Accueil", onglet1);


		//ONGLET 2
		JPanel onglet2 = new JPanel();
		JLabel labelTableau=new JLabel();
		Etablissement etabNO2,etabPM10,etabPM25;
		JTable table;
		JScrollPane spane;
		TableauStat1 tab1;

		onglet2.setLayout(new GridBagLayout());
		GridBagConstraints c = new GridBagConstraints();
		c.gridy = 0;
		c.fill = GridBagConstraints.HORIZONTAL; // Permet au tableau d'occuper toute la largeur
		c.weightx = 1.0; // Donne un poids horizontal pour forcer l'étirement
		c.weighty = 0.0; // Ne pas étirer verticalement chaque tableau individuellement
		c.insets = new java.awt.Insets(5, 5, 5, 5); // Ajoute un peu de marge entre les années pour la lisibilité
		for(int annee=2012; annee<=2017; annee++) {

			labelTableau.setText(" "+annee);

			etabNO2 = StatEtab.getPlusPolluantNO2(ConvertCSV.listeEtab, annee);
			etabPM10 = StatEtab.getPlusPolluantPM10(ConvertCSV.listeEtab, annee);			
			etabPM25 = StatEtab.getPlusPolluantPM25(ConvertCSV.listeEtab, annee);
			
			if(etabNO2!=null && etabPM10!=null && etabPM25!=null) {
				Etablissement[] etabs = new Etablissement[3];
				etabs[0] = etabNO2;
				etabs[1] = etabPM10;
				etabs[2] = etabPM25;tab1 = new TableauStat1(etabs, annee);

				table = new JTable(tab1);
				spane =new JScrollPane(table);

				table.setCellSelectionEnabled(false);

				spane.setPreferredSize(new Dimension(850, 150)); 
				spane.setMinimumSize(new Dimension(850, 150));
				table.setFillsViewportHeight(true);

				//onglet2.add(labelTableau,c);
				onglet2.add(spane,c);
				c.gridy++;
			}
			
		}
		onglets.addTab("Les plus pollués", onglet2);

		//ONGLET 3
		JPanel onglet3 = new JPanel();

		HashMap<String, Double> moyenneVillesNO2 = new HashMap<String, Double>();
		HashMap<String, Double> moyenneVillesPM10 = new HashMap<String, Double>();
		HashMap<String, Double> moyenneVillesPM25 = new HashMap<String, Double>();
		for(String ville : ConvertCSV.listeVilles) {
			moyenneVillesNO2.put(ville, StatEtab.getMoyennePolluantNO2Ville(ConvertCSV.listeEtab, ville, 2017));
			moyenneVillesPM10.put(ville, StatEtab.getMoyennePolluantPM10Ville(ConvertCSV.listeEtab, ville, 2017));
			moyenneVillesPM25.put(ville, StatEtab.getMoyennePolluantPM25Ville(ConvertCSV.listeEtab, ville, 2017));
		}

		TableauStat2 tab2 = new TableauStat2(moyenneVillesNO2, moyenneVillesPM10,moyenneVillesPM25);

		table = new JTable(tab2);
		spane = new JScrollPane(table);

		onglet3.add(spane);

		onglets.addTab("Moyenne par ville 2017", onglet3);

		//ONGLET 4
		JPanel onglet4 = new JPanel();
		HashMap<String, Double> moyenneDptsNO2 = new HashMap<String, Double>();
		HashMap<String, Double> moyenneDptsPM10 = new HashMap<String, Double>();
		HashMap<String, Double> moyenneDptsPM25 = new HashMap<String, Double>();
	
		for(String dpt : ConvertCSV.listeDepartements) {
			moyenneDptsNO2.put(dpt, StatEtab.getMoyennePolluantNO2Dpt(ConvertCSV.listeEtab, dpt, 2017));
			moyenneDptsPM10.put(dpt, StatEtab.getMoyennePolluantPM10Dpt(ConvertCSV.listeEtab, dpt, 2017));
			moyenneDptsPM25.put(dpt, StatEtab.getMoyennePolluantPM25Dpt(ConvertCSV.listeEtab, dpt, 2017));
		}

		TableauStat3 tab3 = new TableauStat3(moyenneDptsNO2, moyenneDptsPM10, moyenneDptsPM25);
		
		table = new JTable(tab3);
		spane = new JScrollPane(table);

		onglet4.add(spane);

		onglets.addTab("Moyenne par département 2017", onglet4);


		panel.add(onglets);

		//ONGLET 5 - F04 : Évolution par département
		JPanel onglet5 = new JPanel();
		onglet5.setLayout(new GridBagLayout());
		GridBagConstraints c5 = new GridBagConstraints();
		c5.gridy = 0;
		c5.fill = GridBagConstraints.HORIZONTAL;
		c5.weightx = 1.0;
		c5.insets = new java.awt.Insets(5, 5, 5, 5);
 
		for (int polluant = 0; polluant < 3; polluant++) {
			TableauStat4 tab4 = new TableauStat4(polluant);
			table = new JTable(tab4);
			spane = new JScrollPane(table);
			spane.setPreferredSize(new Dimension(850, 150));
			spane.setMinimumSize(new Dimension(850, 150));
			table.setFillsViewportHeight(true);
			onglet5.add(spane, c5);
			c5.gridy++;
		}
 
		onglets.addTab("Taux d'évolution de tous les établissements de 2012 à 2017", onglet5);
 
		panel.add(onglets);

		return panel;
	}


}
