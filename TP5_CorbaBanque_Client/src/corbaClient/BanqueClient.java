package corbaClient;

import corbaBanque.*;
import javax.naming.*;
import org.omg.CORBA.*;  // Import pour CORBA
import java.util.Properties;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            // Configuration des propriétés JNDI
            Properties props = new Properties();
            props.setProperty("java.naming.factory.initial", "com.sun.jndi.cosnaming.CNCtxFactory");
            props.setProperty("java.naming.provider.url", "iiop://localhost:900");
            
            // Connexion à l'annuaire JNDI
            Context ctx = new InitialContext(props);
            
            // Récupération de la référence
            Object ref = ctx.lookup("BanqueService");
            
            // Conversion en stub
            IBanqueRemote stub = IBanqueRemoteHelper.narrow((org.omg.CORBA.Object) ref);
            
            System.out.println("✅ Connexion au serveur établie");
            
            // Tests des méthodes
            System.out.println("\n=== CRÉATION DE COMPTES ===");
            Compte compte1 = new Compte();
            compte1.solde = 1000.0f;
            stub.creerCompte(compte1);
            
            Compte compte2 = new Compte();
            compte2.solde = 500.0f;
            stub.creerCompte(compte2);
            
            System.out.println("\n=== OPÉRATIONS BANCAIRES ===");
            stub.verser(200.0f, 1);
            stub.retirer(150.0f, 2);
            
            System.out.println("\n=== CONSULTATION ===");
            Compte c = stub.getCompte(1);
            System.out.println("Compte 1 - Code: " + c.code + ", Solde: " + c.solde);
            
            System.out.println("\n=== LISTE DES COMPTES ===");
            tabComptes liste = stub.getComptes();
            System.out.println("Nombre de comptes: " + liste.length);
            for (int i = 0; i < liste.length; i++) {
                System.out.println("Compte " + liste[i].code + " : " + liste[i].solde + " €");
            }
            
            System.out.println("\n=== CONVERSION DE DEVISES ===");
            double resultat = stub.conversion(100.0f);
            System.out.println("100 euros = " + resultat + " dinars tunisiens");
            
            System.out.println("\n✅ Tous les tests sont réussis !");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}