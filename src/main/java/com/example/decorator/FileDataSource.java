package com.example.decorator;

public class FileDataSource implements DataSource {
    private String data = "";
 @Override
 public void writeData(String data) {
 this.data = data;
 System.out.println(" Données écrites dans le fichier.");
 }
 @Override
 public String readData() {
 System.out.println(" Données lues depuis le fichier.");
 return this.data;
 }
}
