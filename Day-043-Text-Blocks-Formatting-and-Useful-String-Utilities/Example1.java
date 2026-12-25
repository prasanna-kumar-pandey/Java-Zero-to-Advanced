// Day 043 · Text Blocks, Formatting and Useful String Utilities
// Text blocks for JSON, SQL and HTML
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        String name = "Prasanna Kumar Pandey";
        String json = """
                {
                  "name": "%s",
                  "institute": "NIT Kurukshetra",
                  "skills": ["Java", "Python", "MATLAB"]
                }
                """.formatted(name);
        System.out.print(json);

        String sql = """
                SELECT feeder, SUM(kwh) AS energy
                FROM meter_readings
                WHERE reading_date >= '2026-11-01'
                GROUP BY feeder
                ORDER BY energy DESC;
                """;
        System.out.print(sql);

        String oneLine = """
                This text block is \
                joined into one line.\s
                """;
        System.out.println("[" + oneLine.strip() + "] lines in sql: " + sql.lines().count());
    }
}
