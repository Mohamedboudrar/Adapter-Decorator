package com.example.decorator;

public class EncryptionDecorator extends DataSourceDecorator {
    public EncryptionDecorator(DataSource source) {
 super(source);
 }
 @Override
 public void writeData(String data) {
    String encrypted = data + " [ENCRYPTED]";
 System.out.println(" Chiffrement appliqué.");
 super.writeData(encrypted);
 }
 @Override
 public String readData() {
 String data = super.readData();
 String decrypted = data.replace(" [ENCRYPTED]", "");
 System.out.println(" Déchiffrement appliqué.");
 return decrypted;
 }
}
