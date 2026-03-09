package com.example.decorator;

public class CompressionDecorator extends DataSourceDecorator {
    public CompressionDecorator(DataSource source) {
        super(source);
    }
    @Override
    public void writeData(String data) {
        String compressed = "COMPRESSED:" + data;
        System.out.println(" Compression appliquée.");
        super.writeData(compressed);
    }
    @Override
    public String readData() {
        String data = super.readData();
        String decompressed = data.replace("COMPRESSED:", "");
        System.out.println(" Décompression appliquée.");
        return decompressed;
    }
}
