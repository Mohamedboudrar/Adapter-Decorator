package com.example.adapter;

public class ApplicationStep3 {
 public static void main(String[] args) {
 System.out.println("=== ÉTAPE 3 : Analyse XML via Adaptateur ===");

 XmlDataSource xmlSource = new XmlDataSource();
 DataAnalyzer adapter = new XmlToJsonAdapter(); // Bonne utilisation

 String xmlData = xmlSource.readCommand();
 System.out.println("Données XML : " + xmlData);
 adapter.analyze(xmlData);
 }
}
