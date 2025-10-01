package Structural.Composite;

public class Main {
    public static void main(String[] args) {
        // Create files
        MyFile file1 = new MyFile("Resume.pdf", 100);
        MyFile file2 = new MyFile("Photo.png", 200);
        MyFile file3 = new MyFile("Notes.txt", 50);

        // Create folders
        Folder folder1 = new Folder("Documents");
        Folder folder2 = new Folder("Pictures");

        // Add files to folders
        folder1.addComponent(file1);
        folder1.addComponent(file3);
        folder2.addComponent(file2);

        // Create main folder
        Folder mainFolder = new Folder("Root");
        mainFolder.addComponent(folder1);
        mainFolder.addComponent(folder2);

        // Display folder structure
        mainFolder.showDetails();

        // Display total size
        System.out.println("Total Size: " + mainFolder.getSize() + "KB");
    }
}
