package corbaServer;

import service.BanqueImpl;
import corbaBanque.*;
import javax.naming.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // Initialisation ORB
            ORB orb = ORB.init(args, null);
            
            // Récupération et activation POA
            POA poa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            poa.the_POAManager().activate();
            
            // Création du servant
            BanqueImpl servant = new BanqueImpl();
            
            // Configuration JNDI
            Context ctx = new InitialContext();
            
            // Publication de l'objet
            ctx.rebind("BanqueService", poa.servant_to_reference(servant));
            System.out.println("✅ Serveur CORBA démarré - Service Banque disponible");
            
            // Attente des requêtes
            orb.run();
            
        } catch (Exception e) {
            System.err.println("❌ Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}