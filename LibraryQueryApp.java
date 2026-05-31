import java.sql.*;
import java.util.Scanner;

public class LibraryQueryApp {

    private static final String URL = "jdbc:mysql://localhost:3306/LibraryDB";
    private static final String USER = "root";
    private static final String PASSWORD = "yourpassword";

    public static void main(String[] args) {

        try (
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("========================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("Welcome!");
            System.out.println("This database helps manage books,");
            System.out.println("members, and borrowing transactions.");

            int choice;

            do {
                System.out.println("\n===== QUERY MENU =====");
                System.out.println("1. List all books borrowed by a member");
                System.out.println("2. Count transactions in a month");
                System.out.println("3. Find members who borrowed more than 5 books");
                System.out.println("4. List books not yet returned");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter member name: ");
                        String memberName = scanner.nextLine();
                        query1(conn, memberName);
                        break;

                    case 2:
                        System.out.print("Enter month (1-12): ");
                        int month = scanner.nextInt();

                        System.out.print("Enter year: ");
                        int year = scanner.nextInt();

                        query2(conn, month, year);
                        break;

                    case 3:
                        query3(conn);
                        break;

                    case 4:
                        query4(conn);
                        break;

                    case 5:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 5);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Query 1
    public static void query1(Connection conn, String memberName)
            throws SQLException {

        String sql =
                "SELECT b.Title, b.Author " +
                "FROM Book b " +
                "JOIN `Transaction` t ON b.BookID = t.BookID " +
                "JOIN Member m ON m.MemberID = t.MemberID " +
                "WHERE m.Name = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, memberName);

        ResultSet rs = stmt.executeQuery();

        System.out.println("\nBooks borrowed by " + memberName + ":");

        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println(
                    rs.getString("Title")
                            + " - "
                            + rs.getString("Author"));
        }

        if (!found) {
            System.out.println("No records found.");
        }
    }

    // Query 2
    public static void query2(Connection conn, int month, int year)
            throws SQLException {

        String sql =
                "SELECT COUNT(*) AS TotalTransactions " +
                "FROM `Transaction` " +
                "WHERE MONTH(DateIssued)=? " +
                "AND YEAR(DateIssued)=?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, month);
        stmt.setInt(2, year);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            System.out.println(
                    "\nTransactions: "
                            + rs.getInt("TotalTransactions"));
        }
    }

    // Query 3
    public static void query3(Connection conn)
            throws SQLException {

        String sql =
                "SELECT m.Name, COUNT(*) AS BooksBorrowed " +
                "FROM Member m " +
                "JOIN `Transaction` t ON m.MemberID = t.MemberID " +
                "GROUP BY m.MemberID, m.Name " +
                "HAVING COUNT(*) > 5";

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\nMembers who borrowed more than 5 books:");

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println(
                    rs.getString("Name")
                            + " | Books Borrowed: "
                            + rs.getInt("BooksBorrowed"));
        }

        if (!found) {
            System.out.println("No members found.");
        }
    }

    // Query 4
    public static void query4(Connection conn)
            throws SQLException {

        String sql =
                "SELECT b.Title, b.Author " +
                "FROM Book b " +
                "JOIN `Transaction` t ON b.BookID = t.BookID " +
                "WHERE t.DateReturned IS NULL";

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\nBooks not yet returned:");

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println(
                    rs.getString("Title")
                            + " - "
                            + rs.getString("Author"));
        }

        if (!found) {
            System.out.println("All books have been returned.");
        }
    }
}
