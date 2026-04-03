import java.sql.*;
import java.util.Scanner;

public class BookTracker {
    private static final String DB_URL = "jdbc:sqlite:booktracker.db";
    private static Connection conn;

    public static void main(String[] args) {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(DB_URL);
            createTables();
            insertSampleDataIfEmpty();
            showMenu();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    private static void createTables() throws SQLException {
        String userSql = "CREATE TABLE IF NOT EXISTS User (" +
                "userID INTEGER PRIMARY KEY, " +
                "age INTEGER, " +
                "gender TEXT" +
                ")";
        String habitSql = "CREATE TABLE IF NOT EXISTS ReadingHabit (" +
                "habitID INTEGER PRIMARY KEY, " +
                "book TEXT, " +
                "pagesRead INTEGER, " +
                "submissionMoment DATETIME, " +
                "user INTEGER, " +
                "FOREIGN KEY (user) REFERENCES User(userID)" +
                ")";
        Statement stmt = conn.createStatement();
        stmt.execute(userSql);
        stmt.execute(habitSql);
        stmt.close();
    }

    private static void insertSampleDataIfEmpty() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM User");
        if (rs.next() && rs.getInt(1) == 0) {
            // Sample users
            stmt.executeUpdate("INSERT INTO User (age, gender) VALUES (25, 'Male')");
            stmt.executeUpdate("INSERT INTO User (age, gender) VALUES (30, 'Female')");
            stmt.executeUpdate("INSERT INTO User (age, gender) VALUES (22, 'Male')");
            stmt.executeUpdate("INSERT INTO User (age, gender) VALUES (35, 'Female')");
            stmt.executeUpdate("INSERT INTO User (age, gender) VALUES (28, 'Male')");

            // Sample reading habits (user 1 and user 2 have more than 1 book)
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('1984', 300, '2023-01-10 12:00:00', 1)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('Dune', 450, '2023-02-15 14:30:00', 1)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('To Kill a Mockingbird', 280, '2023-03-20 09:15:00', 2)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('Pride and Prejudice', 320, '2023-04-05 11:45:00', 3)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('The Great Gatsby', 220, '2023-05-12 16:00:00', 4)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('Harry Potter', 400, '2023-06-01 10:00:00', 5)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (book, pagesRead, submissionMoment, user) VALUES ('The Hobbit', 350, '2023-07-10 13:20:00', 2)");

            System.out.println("Sample data inserted successfully.");
        }
        rs.close();
        stmt.close();
    }

    private static void showMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Booktracker Menu ===");
            System.out.println("1. Add a user to the database");
            System.out.println("2. Provide all the reading habit data for a certain user");
            System.out.println("3. Change the title of a book in the database");
            System.out.println("4. Delete a record/row from the ReadingHabit table");
            System.out.println("5. Provide the mean age of the users");
            System.out.println("6. Provide the total number of users that have read pages from a specific book");
            System.out.println("7. Provide the total number of pages read by all users");
            System.out.println("8. Provide the total number of users that have read more than one book");
            System.out.println("9. Add a column to the User table named \"Name\" which contains TEXT data");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1: addUser(scanner); break;
                    case 2: provideReadingHabitsForUser(scanner); break;
                    case 3: changeBookTitle(scanner); break;
                    case 4: deleteReadingHabit(scanner); break;
                    case 5: provideMeanAge(); break;
                    case 6: provideUsersForSpecificBook(scanner); break;
                    case 7: provideTotalPagesRead(); break;
                    case 8: provideUsersWithMoreThanOneBook(); break;
                    case 9: addNameColumn(); break;
                    case 0:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void addUser(Scanner scanner) throws SQLException {
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter gender (Male/Female/Other): ");
        String gender = scanner.nextLine();
        String sql = "INSERT INTO User (age, gender) VALUES (?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, age);
        pstmt.setString(2, gender);
        pstmt.executeUpdate();
        pstmt.close();
        System.out.println("User added successfully.");
    }

    private static void provideReadingHabitsForUser(Scanner scanner) throws SQLException {
        System.out.print("Enter userID: ");
        int userId = scanner.nextInt();
        scanner.nextLine();
        String sql = "SELECT * FROM ReadingHabit WHERE user = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, userId);
        ResultSet rs = pstmt.executeQuery();
        System.out.println("Reading habits for user " + userId + ":");
        boolean hasData = false;
        while (rs.next()) {
            hasData = true;
            System.out.println("HabitID: " + rs.getInt("habitID") +
                    ", Book: " + rs.getString("book") +
                    ", Pages Read: " + rs.getInt("pagesRead") +
                    ", Submission Moment: " + rs.getString("submissionMoment"));
        }
        if (!hasData) System.out.println("No reading habits found.");
        rs.close();
        pstmt.close();
    }

    private static void changeBookTitle(Scanner scanner) throws SQLException {
        System.out.print("Enter the current book title: ");
        String oldTitle = scanner.nextLine();
        System.out.print("Enter the new book title: ");
        String newTitle = scanner.nextLine();
        String sql = "UPDATE ReadingHabit SET book = ? WHERE book = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, newTitle);
        pstmt.setString(2, oldTitle);
        int rows = pstmt.executeUpdate();
        pstmt.close();
        System.out.println(rows + " book title(s) changed.");
    }

    private static void deleteReadingHabit(Scanner scanner) throws SQLException {
        System.out.print("Enter habitID to delete: ");
        int habitId = scanner.nextInt();
        scanner.nextLine();
        String sql = "DELETE FROM ReadingHabit WHERE habitID = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, habitId);
        int rows = pstmt.executeUpdate();
        pstmt.close();
        System.out.println(rows > 0 ? "Record deleted successfully." : "No record found.");
    }

    private static void provideMeanAge() throws SQLException {
        String sql = "SELECT AVG(age) as meanAge FROM User";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        if (rs.next()) System.out.println("Mean age of users: " + rs.getDouble("meanAge"));
        rs.close();
        stmt.close();
    }

    private static void provideUsersForSpecificBook(Scanner scanner) throws SQLException {
        System.out.print("Enter book title: ");
        String book = scanner.nextLine();
        String sql = "SELECT COUNT(DISTINCT user) as userCount FROM ReadingHabit WHERE book = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, book);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) System.out.println("Users who read '" + book + "': " + rs.getInt("userCount"));
        rs.close();
        pstmt.close();
    }

    private static void provideTotalPagesRead() throws SQLException {
        String sql = "SELECT SUM(pagesRead) as totalPages FROM ReadingHabit";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        if (rs.next()) System.out.println("Total pages read by all users: " + rs.getInt("totalPages"));
        rs.close();
        stmt.close();
    }

    private static void provideUsersWithMoreThanOneBook() throws SQLException {
        String sql = "SELECT COUNT(*) as userCount FROM (SELECT user FROM ReadingHabit GROUP BY user HAVING COUNT(*) > 1)";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        if (rs.next()) System.out.println("Users who read more than one book: " + rs.getInt("userCount"));
        rs.close();
        stmt.close();
    }

    private static void addNameColumn() throws SQLException {
        try {
            String sql = "ALTER TABLE User ADD COLUMN Name TEXT";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            stmt.close();
            System.out.println("Column 'Name' added successfully.");
        } catch (SQLException e) {
            if (e.getMessage().contains("duplicate column name")) {
                System.out.println("Column 'Name' already exists.");
            } else {
                throw e;
            }
        }
    }
}