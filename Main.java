import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final ArrayList<Series> seriesList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    
    static class Series {
        String id;
        String name;
        int ageRestriction;
        int episodes;
        
        Series(String id, String name, int ageRestriction, int episodes) {
            this.id = id;
            this.name = name;
            this.ageRestriction = ageRestriction;
            this.episodes = episodes;
        }
        
        @Override
        public String toString() {
            return "---\nSERIES ID: " + id + "\nSERIES NAME: " + name + 
                   "\nSERIES AGE RESTRICTION: " + ageRestriction + 
                   "\nNUMBER OF EPISODES: " + episodes + "\n---";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("**********************************************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String launch = scanner.nextLine();
        if (launch.equals("1")) {
            menu();
        } else {
            System.out.println("Exiting application.");
        }
    }
    
    public static void menu() {
        OUTER:
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> captureSeries();
                case 2 -> searchSeries();
                case 3 -> updateSeries();
                case 4 -> deleteSeries();
                case 5 -> seriesReport();
                case 6 -> {
                    System.out.println("Exiting application. Goodbye!");
                    break OUTER;
                }
                default -> System.out.println("Invalid choice!");
            }
            if (choice != 6) {
                System.out.print("Enter (1) to launch menu or any other key to exit: ");
                String again = scanner.nextLine();
                if (!again.equals("1")) break;
            }
        }
    }
    
    public static void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES\n***************************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter the series age restriction: ");
        int age = getValidAge();
        
        System.out.print("Enter the number of episodes: ");
        int episodes = Integer.parseInt(scanner.nextLine());
        
        seriesList.add(new Series(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }
    
    public static int getValidAge() {
        while (true) {
            try {
                int age = Integer.parseInt(scanner.nextLine());
                if (age >= 2 && age <= 18) return age;
                System.out.print("Age must be 2-18. Re-enter: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Re-enter: ");
            }
        }
    }
    
    public static void searchSeries() {
        System.out.print("Enter series id to search: ");
        String id = scanner.nextLine();
        for (Series s : seriesList) {
            if (s.id.equals(id)) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("---\nSeries with Series Id: " + id + " was not found!\n---");
    }
    
    public static void updateSeries() {
        System.out.print("Enter series id to update: ");
        String id = scanner.nextLine();
        for (Series s : seriesList) {
            if (s.id.equals(id)) {
                System.out.print("Enter new name: ");
                s.name = scanner.nextLine();
                System.out.print("Enter new age restriction: ");
                s.ageRestriction = getValidAge();
                System.out.print("Enter new episodes: ");
                s.episodes = Integer.parseInt(scanner.nextLine());
                System.out.println("Series updated!");
                return;
            }
        }
        System.out.println("Series not found!");
    }
    
    public static void deleteSeries() {
        System.out.print("Enter series id to delete: ");
        String id = scanner.nextLine();
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).id.equals(id)) {
                System.out.print("Delete? (y to delete): ");
                if (scanner.nextLine().equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("---\nSeries " + id + " WAS deleted!\n---");
                }
                return;
            }
        }
        System.out.println("Series not found!");
    }
    
    public static void seriesReport() {
        int count = 1;
        for (Series s : seriesList) {
            System.out.println("Series " + count);
            System.out.println(s);
            count++;
        }
    }
}