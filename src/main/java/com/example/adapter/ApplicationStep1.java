package com.example.adapter;

public class ApplicationStep1 {
    public static void main(String[] args){
        System.out.println("=== ÉTAPE 1 : Tentative directe avec XML===");

        XmlDataSource xmlSource = new XmlDataSource();
        DataAnalyzer analyzer = new JsonAnalyzer(); // Mauvaise utilisation

        String xmlData = xmlSource.readCommand();
        System.out.println("Données XML : " + xmlData);
        analyzer.analyze(xmlData); // Échoue car ce n'est pas du JSON
    }
}
