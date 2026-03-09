package com.example.decorator;

public class ApplicationSecureSave {
    public static void main(String[] args) {
 System.out.println("=== SAUVEGARDE SÉCURISÉE D'UNE COMMANDE ===");
 // Commande issue de l'analyse (ex. : après adaptation XML → JSON)
 String commandeJson ="{\"produit\":\"Écran\",\"qte\":1,\"prix\":299.99}";
 // Empilement des décorateurs
 DataSource secureSource = new EncryptionDecorator(
 new CompressionDecorator(
 new FileDataSource()
 )
 );

// Écriture sécurisée
 System.out.println("\n Écriture de la commande...");
 secureSource.writeData(commandeJson);
 // Lecture sécurisée
 System.out.println("\n Lecture de la commande...");
 String retrieved = secureSource.readData();
 // Vérification
 System.out.println("\n Résultat final :");
 System.out.println("Commande originale : " + commandeJson);
 System.out.println("Commande récupérée : " + retrieved);
 System.out.println("Identiques ? " +
commandeJson.equals(retrieved));
 }
}
