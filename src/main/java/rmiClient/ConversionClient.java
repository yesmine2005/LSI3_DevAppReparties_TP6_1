package rmiClient;

import rmiService.IConversion;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            // 1. Connexion au registre RMI
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // 2. Récupération de l'objet distant
            IConversion stub = (IConversion) registry.lookup("conversion");

            // 3. Appel de la méthode distante
            double montant = 500;
            double resultat = stub.convertirMontant(montant);

            System.out.println("Montant envoye : " + montant);
            System.out.println("Resultat de la conversion : " + resultat);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
