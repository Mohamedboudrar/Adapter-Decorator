package com.example.adapter;

public class ApplicationStep0 {
    public static void main(String[] args) {
    System.out.println("=== ÉTAPE 0 : Test du système JSON ===");
    DataAnalyzer analyzer = new JsonAnalyzer();

    analyzer.analyze("{\"produit\":\"Clavier\",\"qte\":2,\"prix\":45.99}");
    }
}
