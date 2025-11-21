package rmiService;

import rmiService.ConversionImpl;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            // 1. Activer l’annuaire RMI
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println(">>> RMI Registry démarré sur le port 1099");

            // 2. Créer l'objet distant
            ConversionImpl obj = new ConversionImpl();

            // 3. Publier la référence dans le registre
            registry.rebind("conversion", obj);

            System.out.println(">>> Service Conversion publié avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
