public class Main {
    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = LibraryManager.sc.nextInt();
            LibraryManager.sc.nextLine();

            switch (choice) {
                case 1: LibraryManager.viewBooks(); break;
                case 2: LibraryManager.addBook(); break;
                case 3: LibraryManager.issueBook(); break;
                case 4: LibraryManager.returnBook(); break;
                case 5: System.exit(0);
            }
        }
    }
}
