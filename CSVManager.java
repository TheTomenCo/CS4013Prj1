import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CSVManager {
    private static final String DATA_FOLDER = "data";

    public static void initialiseFiles() throws IOException {
        // creating a new folder to store all the data
        Files.createDirectories(Paths.get(DATA_FOLDER));

        // adding the students if the system can't find them
        createIfMissing("students.csv",
                "studentID,name,programme\n" +
                        "250001,Jane Doe,Systems\n" +
                        "250002,Alice Liddle,Accounting\n" +
                        "250003,Tingle Burberry,Systems\n" +
                        "250004,Bryan Hodukavich,Accounting\n");

        // adding all of the modules if the system cant find them
       createIfMissing("modules.csv",
                "moduleCode,moduleName,programme,semester,credits\n" +
                        "CS1001,Representation and Modelling,Systems,1,6\n" +
                        "CS1002,Introduction to Programming, Systems,1,6\n" +
                        "CS1003,Fundamentals of Computer Organisation,Systems,1,6\n" +
                        "CS1004,Discrete Mathematics,Systems,1,6\n" +
                        "CS1005,Foundations of Computer Science,Systems,1,6\n" +

                        "CS2001,Software Development,Systems,1,6\n" +
                        "CS2002,Games Modelling and Design,Systems,1,6\n" +
                        "CS2003,Computer System Organisation,Systems,1,6\n" +
                        "CS2004,Computer Mathematics,Systems,1,6\n" +
                        "CS2005,Foundations of Computer Science 2,Systems,1,6\n" +

                        "CS3001,Operating Systems,Systems,3,6\n" +
                        "CS3002,Software Testing and Inspection,Systems,3,6\n" +
                        "CS3003,Database Systems,Systems,3,6\n" +
                        "CS3004,Object Oriented Development,Systems,3,6\n" +
                        "CS3005,Software Requirements and Modelling,Systems,3,6\n" +

                        "AC1001,Financial Information Analysis,Accounting,1,6\n" +
                        "AC1002,Corporate Finance,Accounting,1,6\n" +
                        "AC1003,Taxation Theory and Practice,Accounting,1,6\n" +
                        "AC1004,Finance,Accounting,1,6\n" +
                        "AC1005,Capital Taxation,Accounting,1,6\n");

        createIfMissing("results.csv",
                "studentID,moduleCode,semester,academicYear,grade\n" +
                        "250001,CS1001,1,2026,59\n" +
                        "250001,CS1002,1,2026,62\n" +
                        "250001,CS1003,1,2026,74\n" +
                        "250001,CS1004,1,2026,68\n" +
                        "250001,CS1005,1,2026,80\n" +

                        "250001,CS2001,2,2026,85\n" +
                        "250001,CS2002,2,2026,74\n" +
                        "250001,CS2003,2,2026,56\n" +
                        "250001,CS2004,2,2026,73\n" +
                        "250001,CS2005,2,2026,81\n" +

                        "250001,CS3001,3,2026,78\n" +
                        "250001,CS3002,3,2026,72\n" +
                        "250001,CS3003,3,2026,56\n" +
                        "250001,CS3004,3,2026,45\n" +
                        "250001,CS3005,3,2026,66\n" +
                        
                        "250002,AC1001,1,2026,24\n" +
                        "250002,AC1002,1,2026,22\n" +
                        "250002,AC1003,1,2026,79\n" +
                        "250002,AC1004,1,2026,0\n" +
                        "250002,AC1005,1,2026,98\n" +

                        "250003,CS1001,1,2026,98\n" +
                        "250003,CS1002,1,2026,86\n" +
                        "250003,CS1003,1,2026,78\n" +
                        "250003,CS1004,1,2026,93\n" +
                        "250003,CS1005,1,2026,89\n" +

                        "250003,CS2001,2,2026,96\n" +
                        "250003,CS2002,2,2026,84\n" +
                        "250003,CS2003,2,2026,85\n" +
                        "250003,CS2004,2,2026,79\n" +
                        "250003,CS2005,2,2026,76\n" +
                        
                        "250003,CS3001,3,2026,89\n" +
                        "250003,CS3002,3,2026,78\n" +
                        "250003,CS3003,3,2026,90\n" +
                        "250003,CS3004,3,2026,75\n" +
                        "250003,CS3005,3,2026,76\n" +
                        
                        "250004,AC1001,1,2026,45\n" +
                        "250004,AC1002,1,2026,43\n" +
                        "250004,AC1003,1,2026,36\n" +
                        "250004,AC1004,1,2026,38\n" +
                        "250004,AC1005,1,2026,35\n");

        // adding the progression decision of the system can't find it
        createIfMissing("examBoardDecisions.csv",
                "studentID,academicYear,decision,comments\n");
    }

    // checks if a csv file exists already. makes a csv file if it doesn't exist yet
    private static void createIfMissing(String filename, String contents)
            throws IOException {
        Path path = Paths.get(DATA_FOLDER, filename);
        if (!Files.exists(path)) {
            Files.write(path, contents.getBytes());
        }
    }

    // reads the csv file and turns it into a list
    public static List<String[]> read(String filename) throws IOException {
        List<String[]> rows = new ArrayList<>();
        Path path = Paths.get(DATA_FOLDER, filename);

        if (!Files.exists(path)) return rows;

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            boolean header = true;
            while ((line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }
                if (!line.trim().isEmpty()) rows.add(parseLine(line));
            }
        }
        return rows;
    }

    // adds data to the csv file
    public static void write(String filename, String header,
                             List<String[]> rows) throws IOException {
        Path path = Paths.get(DATA_FOLDER, filename);
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write(header);
            writer.newLine();
            for (String[] row : rows) {
                for (int i = 0; i < row.length; i++) {
                    if (i > 0) writer.write(",");
                    writer.write(escape(row[i]));
                }
                writer.newLine();
            }
        }
    }

    // proccesses data so quotes and commas dont break the csv file
    private static String escape(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") ||
                value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    // seperates every line into its own values and storing those into arrays
    private static String[] parseLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (quoted && i + 1 < line.length() &&
                        line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (c == ',' && !quoted) {
                values.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        values.add(current.toString());
        return values.toArray(new String[0]);
    }
}
