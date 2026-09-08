package com.quickorder;

interface ProductImage { void display(); }

class RealProductImage implements ProductImage {
    private String filename;
    public RealProductImage(String filename) {
        this.filename = filename;
        System.out.println("[RealImage] Heavy 4K Image loaded into RAM from disk: " + filename);
    }
    public void display() { System.out.println("[Render] Displaying " + filename); }
}

class ImageProxy implements ProductImage {
    private String filename;
    private RealProductImage realImage;
    public ImageProxy(String filename) { this.filename = filename; }
    public void display() {
        if (realImage == null) realImage = new RealProductImage(filename);
        realImage.display();
    }
}

public class ProxyDemo {
    public static void main(String[] args) {
        ProductImage img = new ImageProxy("exam_kit.png");
        System.out.println("[Proxy] Placeholder created (Nothing loaded yet)");
        img.display();
    }
}
