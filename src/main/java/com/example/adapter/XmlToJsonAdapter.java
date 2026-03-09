package com.example.adapter;

public class XmlToJsonAdapter implements DataAnalyzer {
    private final JsonAnalyzer jsonAnalyzer = new JsonAnalyzer();
 // Conversion simple : extraction par chaînes
 private String xmlToJson(String xml) {
 String produit = extractTag(xml, "produit");
 String qte = extractTag(xml, "qte");
 String prix = extractTag(xml, "prix");
 return
String.format("{\"produit\":\"%s\",\"qte\":%s,\"prix\":%s}", produit,
qte, prix);
 }
 private String extractTag(String xml, String tag) {
 int start = xml.indexOf("<" + tag + ">") + tag.length() + 2;
 int end = xml.indexOf("</" + tag + ">");
 return xml.substring(start, end);
 }
 @Override
 public void analyze(String xmlData) {
 String jsonData = xmlToJson(xmlData);
 jsonAnalyzer.analyze(jsonData);
 }
}
