package com.example.adapter;

public class JsonAnalyzer implements DataAnalyzer{
    @Override
    public void analyze(String jsonData) {
    // Extraction manuelle simple (pas de dépendance)
    try {
    String produit = extractValue(jsonData, "produit");
    int qte = Integer.parseInt(extractValue(jsonData, "qte"));
    double prix = Double.parseDouble(extractValue(jsonData, "prix"));
    double total = qte * prix;
    System.out.printf(" Analyse JSON réussie !\n");
    System.out.printf(" Produit : %s | Qté : %d | Prix : %.2f € → Total : %.2f €\n",produit, qte, prix, total);
 } catch (Exception e) {
 System.out.println(" Erreur : données JSON invalides.");
 }
 }
 private String extractValue(String json, String key) {

    String search = "\"" + key + "\":";
    int start = json.indexOf(search) + search.length();

    // String value
    if (json.charAt(start) == '"') {
        start++;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    // Numeric value
    int endComma = json.indexOf(",", start);
    int endBrace = json.indexOf("}", start);

    int end;
    if (endComma == -1) {
        end = endBrace;
    } else {
        end = Math.min(endComma, endBrace);
    }

    return json.substring(start, end).trim();
}
}

