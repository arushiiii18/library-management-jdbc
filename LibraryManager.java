import java.sql.*;
import java.util.Scanner;

public class LibraryManager {

    static Scanner sc = new Scanner(System.in);

    public static void viewBooks() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM books");

        System.out.println("\n--- All Books ---");
        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("title") + " | " +
                rs.getString("author") + " | " +
                (rs.getBoolean("available") ? "Available" : "Issued")
            );
        }
        con.close();
    }

    public static void addBook() throws Exception {
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO books(title, author) VALUES (?, ?)"
        );
        ps.setString(1, title);
        ps.setString(2, author);
        ps.executeUpdate();

        System.out.println("Book Added Successfully!");
        con.close();
    }

    public static void issueBook() throws Exception {
        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();
        sc.nextLine();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET available = FALSE WHERE id = ?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Book Issued!");
        con.close();
    }

    public static void returnBook() throws Exception {
        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();
        sc.nextLine();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET available = TRUE WHERE id = ?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Book Returned!");
        con.close();
    }
}
