package spike;

import db.DbConnectionManager;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.sql.SQLException;
//import java.util.ArrayList;

/**
 *
 * @author awi
 */
public class Spike1 {

    public static void main(String[] args) {
        // Om systemet visar fel encoding kan man behöva "tvinga fram" utf-8
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        DbConnectionManager dbConManagerSingleton = DbConnectionManager.getInstance();
        //ArrayList<Person> list = new ArrayList<>();
        String name = "";
        try {
            ResultSet resultSet = dbConManagerSingleton.excecuteQuery("SELECT id, first_name, last_name, birth_year FROM lab_people");
            while (resultSet.next()) {
                System.out.printf("Id: %d, Name: %s, Birth year: %d\n",
                        resultSet.getInt(1),
                        resultSet.getString(2).trim() + " " + resultSet.getString(3).trim(),
                        resultSet.getInt(4));
                // Debug kod har legat här
                //name = resultSet.getString(2).trim(); // används för debug för encoding
            }
            dbConManagerSingleton.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Debug kod har legat här
        

    }
}

// Platshållare för kod som hälper till att debugga encoding problem med å, ä och ö.
// Kopiera och klistar in i koden ovan under "Debug kod har legat här"
/*
    byte[] bytes = name.getBytes(StandardCharsets.UTF_8);
    StringBuilder hexString = new StringBuilder();
    for (byte b : bytes) {
        hexString.append(String.format("%02X", b));
    }
    System.out.println("Name in HEX: " + hexString);
    for (int i = 0; i < name.length(); i++) {
        char c = name.charAt(i);
        System.out.printf("Char: %c, Unicode: %04x%n", c, (int) c);
    }
    System.out.println("Default Charset: " + java.nio.charset.Charset.defaultCharset());
    System.out.println("file.encoding: " + System.getProperty("file.encoding"));
    System.out.println("println: " + name);
    System.out.printf("printf s: %s%n", name);
    System.out.printf("printf c: %c%n", name.charAt(0));
    System.out.println("System.out charset: " + System.out.charset());
  */  

// Följande är VM options som skall in under VM options i 
// Project->Properties->Run om inte Å, Ä och Ö fungerar.
// Observera att det inte fungerar om man kör run direkt på en fil
/*
    -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8

*/