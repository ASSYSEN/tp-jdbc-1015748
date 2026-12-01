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
        System.out.println(gc.ajouter(new Compte("771234567", "Awa Diop", "STD", 200000)));
        System.out.println(gc.ajouter(new Compte("781112233", "Moussa Fall", "PRM", 300000)));
        System.out.println(gc.ajouter(new Compte("701234500", "Fatou Sarr", "MAR", 15000)));
        System.out.println(gc.ajouter(new Compte("761010101", "Ibrahima Ndiaye", "STD", 0)));
        System.out.println(gc.ajouter(new Compte("751112222", "Khady Ba", "PRM", 0)));
        System.out.println(gc.ajouter(new Compte("771234567", "Doublon", "STD", 0)));

        gc.lister().forEach(System.out::println);

        System.out.println("Recherche 781112233 : " + gc.trouver("781112233"));
        System.out.println("Recherche 700000000 : " + gc.trouver("700000000"));

        System.out.println("Comptes STD :");
        gc.listerParType("STD").forEach(System.out::println);

        System.out.println("Solde >= 100000 :");
        gc.soldeAuMoins(100000).forEach(System.out::println);

        for (Map.Entry<String, long[]> e : gc.statistiquesParType().entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue()[0]
                    + " compte(s), " + e.getValue()[1] + " FCFA");
        }
    }
}