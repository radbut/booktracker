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
            insertDatasetIfEmpty();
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

    private static void insertDatasetIfEmpty() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM User");
        if (rs.next() && rs.getInt(1) == 0) {
            // === REAL DATASET FROM EXCEL (65 users + 100 habits) ===
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (1, 24, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (2, 32, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (3, 18, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (4, 45, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (5, 29, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (6, 40, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (7, 21, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (8, 36, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (9, 50, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (10, 27, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (11, 34, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (12, 22, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (13, 48, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (14, 31, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (15, 25, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (16, 39, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (17, 30, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (18, 44, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (19, 20, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (20, 29, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (21, 41, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (22, 23, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (23, 38, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (24, 46, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (25, 28, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (26, 35, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (27, 19, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (28, 42, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (29, 37, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (30, 33, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (31, 26, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (32, 47, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (33, 21, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (34, 49, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (35, 22, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (36, 43, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (37, 24, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (38, 50, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (39, 19, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (40, 45, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (41, 23, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (42, 39, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (43, 32, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (44, 20, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (45, 48, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (46, 27, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (47, 38, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (48, 34, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (49, 28, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (50, 31, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (51, 40, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (52, 25, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (53, 22, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (54, 36, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (55, 26, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (56, 42, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (57, 29, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (58, 41, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (59, 23, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (60, 47, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (61, 35, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (62, 20, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (63, 33, 'f')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (64, 30, 'm')");
            stmt.executeUpdate("INSERT INTO User (userID, age, gender) VALUES (65, 44, 'f')");

            // ReadingHabit data (100 rows)
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (1, 'Data Analysis Using R (Low Priced Edition): A Primer for Data Scientist', 2, 44965.82608796296, 41)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (2, 'Head First Data Analysis: A learner''s guide to big numbers, statistics, and good decisions', 107, 45153.9390625, 46)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (3, 'Python for Data Analysis: Data Wrangling with Pandas, NumPy, and IPython', 31, 45114.08074074074, 25)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (4, 'Python for Data Analysis: Data Wrangling with Pandas, NumPy, and IPython', 139, 45243.50038194445, 48)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (5, 'Excel Data Analysis For Dummies (For Dummies (Computer/Tech))', 22, 44928.922951388886, 44)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (6, 'Getting Started with Natural Language Processing', 19, 44987.174108796295, 1)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (7, 'SQL for Data Analysis: Advanced Techniques for Transforming Data into Insights', 89, 45177.88563657407, 13)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (8, 'Qualitative Data Analysis: A Methods Sourcebook', 117, 45048.89879629629, 37)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (9, 'Topological Data Analysis with Applications', 143, 44991.38945601852, 32)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (10, 'R in Action, Third Edition: Data analysis and graphics with R and Tidyverse', 82, 45173.863969907405, 16)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (11, 'R in Action, Third Edition: Data analysis and graphics with R and Tidyverse', 54, 45182.349328703705, 7)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (12, 'SQL for Data Analytics: Perform efficient and fast data analysis with the power of SQL', 18, 44970.28380787037, 33)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (13, 'Topological Data Analysis with Applications', 133, 45031.87688657407, 4)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (14, 'Getting Started with Natural Language Processing', 83, 45074.690300925926, 59)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (15, 'Getting Started with Natural Language Processing', 137, 45211.73972222222, 35)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (16, 'SQL QuickStart Guide: The Simplified Beginner''s Guide to Managing, Analyzing, and Manipulating Data With SQL', 24, 45221.06893518518, 6)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (17, 'Getting Started with Natural Language Processing', 13, 45082.00958333333, 62)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (18, 'Python in easy steps', 107, 45246.46818287037, 2)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (19, 'Think Python: How to Think Like a Computer Scientist', 100, 44935.47825231482, 51)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (20, 'Quantum Machine Learning and Optimisation in Finance: On the Road to Quantum Advantage', 146, 45035.06842592593, 10)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (21, 'Python Tricks: A Buffet of Awesome Python Features', 12, 45124.37877314815, 2)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (22, 'Think Bayes: Bayesian Statistics in Python (O''reilly)', 36, 45137.03795138889, 63)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (23, 'Think Bayes: Bayesian Statistics in Python (O''reilly)', 143, 44985.14630787037, 34)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (24, 'Python Data Science Handbook: Essential Tools for Working with Data', 62, 45108.297997685186, 14)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (25, 'Data Science for Supply Chain Forecasting', 106, 45262.21434027778, 50)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (26, 'Analyzing Social Networks Using R', 44, 45171.31912037037, 15)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (27, 'Fluent Python: Clear, Concise, and Effective Programming', 6, 45094.813993055555, 64)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (28, 'Getting Started with Natural Language Processing', 66, 45193.15230324074, 22)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (29, 'Boa Vs. Python', 43, 44992.50568287037, 36)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (30, 'Practical Linear Algebra for Data Science: From Core Concepts to Applications Using Python', 98, 44948.013194444444, 61)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (31, 'Preparing For A Data Interview: Learn Enough Python For A Project Or An Interview', 12, 44981.438784722224, 25)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (32, 'Coding Games in Python (Computer Coding for Kids)', 48, 45261.84570601852, 2)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (33, 'Python for Everybody: Exploring Data in Python 3', 144, 45074.08489583333, 55)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (34, 'Think Python: How to Think Like a Computer Scientist', 107, 45078.97826388889, 19)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (35, 'Categorical Data Analysis', 86, 45141.34274305555, 56)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (36, 'Software Architecture: The Hard Parts: Modern Trade-Off Analyses for Distributed Architectures', 59, 45143.94457175926, 37)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (37, 'Analyzing Social Networks Using R', 21, 44961.44778935185, 8)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (38, 'Python for Everybody: Exploring Data in Python 3', 31, 44946.26329861111, 53)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (39, 'Intro to Python for Computer Science and Data Science: Learning to Program with AI, Big Data and The Cloud', 121, 45066.19021990741, 33)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (40, 'Practical Linear Algebra for Data Science: From Core Concepts to Applications Using Python', 46, 45155.98579861111, 44)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (41, 'Thematic Analysis: A Practical Guide', 57, 45080.111226851855, 47)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (42, 'Statistics and Data Analysis for Financial Engineering: with R examples (Springer Texts in Statistics)', 68, 45092.44101851852, 59)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (43, 'Analyzing Social Networks Using R', 116, 45043.80395833333, 62)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (44, 'Think Bayes: Bayesian Statistics in Python (O''reilly)', 23, 45046.33453703704, 51)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (45, 'Categorical Data Analysis', 10, 45224.88359953704, 24)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (46, 'Qualitative Data Analysis: A Methods Sourcebook', 85, 44948.238969907405, 64)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (47, 'Statistical Analysis of Network Data with R (Use R!)', 38, 45200.626064814816, 57)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (48, 'Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems', 18, 45100.59695601852, 1)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (49, 'Categorical Data Analysis', 38, 45229.56328703704, 21)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (50, 'Bite-Size Python: An Introduction to Python Programming', 25, 45136.72372685185, 7)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (51, 'Data Science for Supply Chain Forecasting', 98, 45100.85472222222, 57)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (52, 'Bite-Size Python: An Introduction to Python Programming', 146, 44964.86140046296, 53)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (53, 'Topological Data Analysis with Applications', 68, 45142.223078703704, 38)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (54, 'Topological Data Analysis with Applications', 32, 45035.74818287037, 64)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (55, 'Qualitative Data Analysis: A Methods Sourcebook', 96, 45165.02546296296, 65)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (56, 'Topological Data Analysis with Applications', 7, 45015.75608796296, 25)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (57, 'Bite-Size Python: An Introduction to Python Programming', 127, 44993.394791666666, 22)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (58, 'Boa Vs. Python', 83, 45003.370416666665, 62)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (59, 'Time Series Forecasting in Python', 72, 45117.19267361111, 64)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (60, 'Python in easy steps', 94, 44970.46575231481, 55)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (61, 'Spatial Analysis with R', 104, 44965.922638888886, 41)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (62, 'R Graphics Cookbook: Practical Recipes for Visualizing Data', 52, 45113.64314814815, 47)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (63, 'A History of Data Visualization and Graphic Communication', 81, 45182.014340277776, 31)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (64, 'Murach''s R for Data Analysis', 136, 44971.16155092593, 50)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (65, 'Topological Data Analysis with Applications', 14, 45183.367430555554, 42)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (66, 'The Data Lakehouse Architecture', 9, 45094.423101851855, 10)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (67, 'Topological Data Analysis with Applications', 93, 45153.124502314815, 14)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (68, 'Boa Vs. Python', 41, 45049.4462037037, 12)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (69, 'Qualitative Data Analysis: A Methods Sourcebook', 98, 45239.24855324074, 58)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (70, 'Everyday Adventures with Unruly Data', 53, 44941.852314814816, 34)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (71, 'Machine Learning: A First Course for Engineers and Scientists', 19, 45203.66079861111, 25)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (72, 'Python Data Analysis - Second Edition', 91, 45129.93067129629, 30)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (73, 'Exploratory Data Analysis with MATLAB (Chapman & Hall/CRC Computer Science & Data Analysis)', 106, 45217.45788194444, 36)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (74, 'Essential R For Data Analysis: Data manipulation and visualization using R for beginning and intermediate users', 104, 44934.97615740741, 61)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (75, 'R in Action: Data Analysis and Graphics with R', 120, 45214.024189814816, 59)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (76, 'R in Action: Data Analysis and Graphics with R', 37, 45222.52675925926, 61)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (77, 'Qualitative Data Analysis: A Methods Sourcebook', 93, 45248.726585648146, 58)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (78, 'Longitudinal Data Analysis', 72, 45233.59150462963, 62)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (79, 'Topological Data Analysis with Applications', 87, 45019.32612268518, 47)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (80, 'Statistical Analysis of Network Data with R (Use R!)', 143, 45265.42791666667, 63)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (81, 'Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems', 33, 45112.495844907404, 19)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (82, 'Boa Vs. Python', 4, 45171.16972222222, 32)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (83, 'Designing Cloud Data Platforms', 29, 45255.2650462963, 12)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (84, 'Multivariate Data Analysis', 86, 45024.45931712963, 20)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (85, 'Bite-Size Python: An Introduction to Python Programming', 41, 45270.68952546296, 60)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (86, 'Data Analysis with Python and PySpark', 18, 45153.14984953704, 46)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (87, 'Boas and Pythons of the World', 124, 45030.04224537037, 46)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (88, 'Qualitative Data Analysis: A Methods Sourcebook', 117, 44956.01834490741, 43)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (89, 'Qualitative Data Analysis: A Methods Sourcebook', 21, 45208.48473379629, 55)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (90, 'Bayesian Data Analysis for the Behavioral and Neural Sciences', 150, 44940.99982638889, 9)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (91, 'Root Cause Analysis', 62, 45215.14954861111, 30)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (92, 'Python Crash Course', 138, 45024.18821759259, 21)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (93, 'The Pythons'' Autobiography By The Pythons', 44, 45276.08322916667, 55)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (94, 'Boa Vs. Python', 2, 45045.01648148148, 50)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (95, 'Topological Data Analysis with Applications', 100, 45052.50865740741, 40)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (96, 'Data Analysis with Python and PySpark', 75, 44987.873391203706, 14)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (97, 'Topological Data Analysis with Applications', 136, 45267.365335648145, 39)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (98, 'Topological Data Analysis with Applications', 100, 45280.141689814816, 2)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (99, 'Statistical Analysis of Network Data with R (Use R!)', 124, 44958.7349537037, 19)");
            stmt.executeUpdate("INSERT INTO ReadingHabit (habitID, book, pagesRead, submissionMoment, user) VALUES (100, 'Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems', 95, 45162.3618287037, 32)");

            System.out.println("Real dataset inserted successfully (65 users + 100 habits).");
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

    // (The rest of the methods are unchanged - addUser, provideReadingHabitsForUser, etc.)
    private static void addUser(Scanner scanner) throws SQLException {
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter gender (f/m): ");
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