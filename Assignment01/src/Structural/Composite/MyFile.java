package Structural.Composite;


public class MyFile implements FileSystemComponent {
    private String name;
    private int size; // in KB

    public MyFile(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void showDetails() {
        System.out.println("File: " + name + " (Size: " + size + "KB)");
    }

    @Override
    public int getSize() {
        return size;
    }
}
