package menu;


import database.ProductDAO;
import model.Clothing;
import java.util.Scanner;


public class StoreMenu implements Menu {
    private Scanner scanner = new Scanner(System.in);
    private ProductDAO dao = new ProductDAO();


    @Override
    public void start() {
        while (true) {
            System.out.println("1. Add clothing");
            System.out.println("2. View all clothing");
            System.out.println("3. Delete clothing");
            System.out.println("0. Exit");


            int choice = scanner.nextInt();
            scanner.nextLine();


            switch (choice) {
                case 1 -> add();
                case 2 -> dao.getAllClothing().forEach(System.out::println);
                case 3 -> delete();
                case 0 -> System.exit(0);
            }
        }
    }


    private void add() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Size: ");
        String size = scanner.nextLine();
        System.out.print("Brand: ");
        String brand = scanner.nextLine();


        dao.addClothing(new Clothing(name, price, size, brand));
    }


    private void delete() {
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        dao.deleteClothing(id);
    }
}