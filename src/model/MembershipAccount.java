package model;
import model.Customer;
import java.util.*;
import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;

/**
 * This class contains all information related the membership information of a customer
 */
public class MembershipAccount {
    private final String name;
    private final int idNumber;
    private static int numOfMembers = 1;

    /**
    Constructor for MembershipAccount
    */
    public MembershipAccount (String name) {
        this.name = name;
        this.idNumber = (12050000+numOfMembers);
    }

    /**
    newMember creates a new member in members.txt
    @Customer customer - customer info
    @return no return, void
    */
    public void newMember (Customer customer) {
        try { // error message handler
            FileWriter memberList = new FileWriter("members.txt", true); // adding true turns this into append
            memberList.write(name + '\n' + (12050000 + idNumber) + '\n' + 0 + "\n\n");
            numOfMembers++;
            memberList.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    /**
    findMember sees if a user exists or not
    @int idNumber - what is the idNumber to be found
    @return true if they exist
    */
    public boolean findMember (int idNumber) {
        boolean found = false;
        File membersFile = new File("members.txt");
        // files are read as strings, so you need to get the string form of the int
        String idString = String.valueOf(idNumber);

        try (Scanner readFile = new Scanner(membersFile)) {
            while (readFile.hasNextLine()) {
                String currentLine = readFile.nextLine().trim();
                if (currentLine.equals(idString)) {
                    found = true;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No members.txt file found. Cannot check for member.");
        }
        return found;
    }

    /**
    updatePoints updates the points if the user gained any
    @int earnedPoints - how many points were earned
    @return no return, void
    */
    public void updatePoints (int earnedPoints) {
        try {
            List<String> lines = new ArrayList<>(Files.readAllLines(Paths.get("members.txt"), StandardCharsets.UTF_8));
            for (int i = 0; i < lines.size(); i++) {

                if (lines.get(i).equals(name)) {

                    // Check if there is a *next* line to replace
                    if (i + 2 < lines.size()) {
                        String oldPointsStr = lines.get(i + 2); //gets the value of membership points in string form
                        int oldPoints = Integer.parseInt(oldPointsStr.trim()); //converts string into int
                        int updatedPoints = oldPoints + earnedPoints; //updates points
                        lines.set(i + 1, String.valueOf(updatedPoints)); //makes it so that the integer becomes a string and replaces old value
                    }
                }
            }

            Files.write(Paths.get("members.txt"), lines, StandardCharsets.UTF_8);
            System.out.println("File updated successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}