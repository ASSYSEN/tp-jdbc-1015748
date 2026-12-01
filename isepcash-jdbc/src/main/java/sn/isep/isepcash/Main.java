package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.util.Map;

public class Main {
    public static void main (String[] args) throws Exception{
        // System.out.println("Bonjour IsepCash");
    

        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
        try (Connection cx = bd.ouvrir()) {
            DatabaseMetaData meta = cx.getMetaData();
            System.out.println("Connecte a " + meta.getDatabaseProductName() + " " + 
                meta.getDatabaseProductVersion());
        }

        GestionComptes gc = new GestionComptes(bd);

        gc.creerTable();
        gc.ajouter(new Compte("771234567", "Awa Diop", "STD", 200000));
        gc.ajouter(new Compte("781112233", "Moussa Fall", "PRM", 300000));
        gc.ajouter(new Compte("701234500", "Fatou Sarr", "MAR", 15000));
        gc.ajouter(new Compte("761010101", "Ibrahima Ndiaye", "STD", 0));
        gc.ajouter(new Compte("751112222", "Khady Ba", "PRM", 0));

        System.out.println("Depot sur 761010101 : " + gc.deposer("761010101", 50000) + " ligne(s)");
        System.out.println("Depot sur 700000000 : " + gc.deposer("700000000", 50000) + " ligne(s)");
        System.out.println("Nouveau titulaire : "
                + gc.changerTitulaire("701234500", "Fatou Sarr Diallo") + " ligne(s)");
        System.out.println("Bonus PRM : " + gc.bonusParType("PRM", 1000) + " ligne(s)");

        gc.lister().forEach(System.out::println);

        
    }
}