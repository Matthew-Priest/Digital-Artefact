package caseManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Artefact { // This class holds the menu and all the actions on the list of cases as Case.java only knows about a single instance of Case
    public static void main(String[] args) {
        ArrayList<Case> caseList = loadCases(); // Cases are loaded on startup and saved once per exit so the file doesn't need to be read and written to after every action
        System.out.println("This is a case management system");
        String answer = "";
        Scanner scanner = new Scanner(System.in);

        while (!answer.equals("no")) {
            System.out.println("Would you like to create a case, edit a case, close a case or view a case?");
            answer = scanner.nextLine().toLowerCase();

            switch (answer) { // switch used instead of ifs because one value is compared against a fixed set of options, which is easier to read and add to
                case "create":
                    createCase(scanner, caseList);
                    break;
                case "edit":
                    editCase(scanner, caseList);
                    break;
                case "close":
                    closeCase(scanner, caseList);
                    break;
                case "view":
                    viewCase(scanner, caseList);
                    break;
                default:
                    System.out.println("That isn't an option");
                    break;
            }

            System.out.println("Would you like to continue?");
            answer = scanner.nextLine().toLowerCase();
        }

        saveCases(caseList);
        scanner.close();
    }

    public static void createCase(Scanner scanner, ArrayList<Case> caseList) {
        String caseName = "";
        String caseDescription = "";
        String caseDeveloper = "";
        Status status;
        int highestCaseNumber = 0;

        for (Case c : caseList) { // size()+1 isn't used: if case 2 of 3 was removed, size()+1 gives 3, which case 3 already uses (TC-003)
            if (c.getCaseNumber() > highestCaseNumber) {
                highestCaseNumber = c.getCaseNumber();
            }
        }
        while (caseName.equals("")) {
            System.out.println("What should the case be called");
            caseName = scanner.nextLine().trim(); // stops an answer made of spaces being inputted
        }
        while (caseDescription.equals("")) {
            System.out.println("What is the problem");
            caseDescription = scanner.nextLine().trim();
        }
        while (caseDeveloper.equals("")) {
            System.out.println("Who will be in charge of the case");
            caseDeveloper = scanner.nextLine().trim();
        }

        status = Status.active;

        Case newCase = new Case(highestCaseNumber + 1, caseName, caseDescription, caseDeveloper, status);
        caseList.add(newCase);
    }

    public static void editCase(Scanner scanner, ArrayList<Case> caseList) {
        String answer = "";
        Case selectedCase = findCase(scanner, caseList); // shared by view, edit and close so the search logic isn't written three times

        if (selectedCase == null) {
            System.out.println("No case found");
            return;
        }

        while (!answer.equals("name") && !answer.equals("developer") && !answer.equals("description")
                && !answer.equals("status")) {
            System.out.println("What part of the case would you like to edit?");
            answer = scanner.nextLine().toLowerCase();
        }

        if (answer.equals("status")) {
            System.out.println("Pick a status from these options");
            for (Status possibleStatus : Status.values()) {
                System.out.println(possibleStatus);
            }
        }

        String change = "";
        while (change.equals("")) {
            System.out.println("What would you like to change it to");
            change = scanner.nextLine().trim();
        }

        if (answer.equals("status")) {
            change = change.trim().toLowerCase().replace(" ", "_"); // enums don't allow spaces so must be replaced with underscores
        }

        switch (answer) {
            case "name":
                selectedCase.setCaseTitle(change);
                break;
            case "description":
                selectedCase.setCaseDescription(change);
                break;
            case "developer":
                selectedCase.setCaseDev(change);
                break;
            case "status":
                if (change.equals("closed")) { // Blocking the closed option so that every closed case has a reason behind it
                    System.out.println(
                            "Cannot close a case from this menu. To close a case, you must do it through the close case option and specify why");
                } else {
                    try {
                        selectedCase.setCaseStatus(Status.valueOf(change));
                    } catch (IllegalArgumentException e) {
                        System.out.println("That isn't a valid status, so nothing was changed."); // Validation so that program doesn't crash if the input doesn't match a value of Status
                    }
                }
                break;
            default:
                break;
        }
    }

    public static void closeCase(Scanner scanner, ArrayList<Case> caseList) {
        Case selectedCase = findCase(scanner, caseList);
        if (selectedCase == null) {
            return;
        } else if (selectedCase.getCaseStatus().equals(Status.closed)) { // validation so that cases that are already closed can't be closed again
            System.out.println("Case has already been closed. Exiting now.");
            return;
        }
        String answer = "";
        while (answer.equals("")) { // loops until a reason for the case being closed is given
            System.out.println("Why is this case being closed?");
            answer = scanner.nextLine().trim(); // trim prevents an answer just being spaces
        }
        selectedCase.closeCase(answer);
        System.out.println("Case " + selectedCase.getCaseNumber() + " closed.");
    }

    public static void viewCase(Scanner scanner, ArrayList<Case> caseList) {
        Case selectedCase = findCase(scanner, caseList);
        if (selectedCase == null) {
            System.out.println("No case found");
            return;
        }
        System.out.println(selectedCase);
    }

    public static ArrayList<Case> loadCases() {
        ArrayList<Case> caseList = new ArrayList<Case>(); // ArrayList isn't fixed, and as it is unknown how many cases must be added, this is better than an array, which has a fixed size
        String[] fields = new String[7]; // up to 7 fields: the close reason only exists for closed cases, otherwise it stays null
        int count = 0;
        Case newCase;

        try ( // This try closes the file automatically, even if an error occurs
                BufferedReader myBufferedReader = new BufferedReader(new FileReader("caseList.txt"))) {
            String line;
            while ((line = myBufferedReader.readLine()) != null) {
                if (line.equals("--------------------")) { // dashed line marks the end of the case and start of the new one
                    newCase = new Case(fields[0], fields[1], fields[2], fields[3], fields[4], Status.valueOf(fields[5]),
                            fields[6]);
                    caseList.add(newCase);
                    count = 0;
                    fields = new String[7]; // new array for each case so an open case doesn't keep the close reason from the case before it
                } else {
                    int startOfValue = line.indexOf(":");
                    if (startOfValue != -1) { // Validation here in the case a line doesn't contain a colon
                        fields[count] = line.substring(startOfValue + 2); // starts reading value after the colon and the space
                        count += 1;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
        return caseList;
    }

    public static void saveCases(ArrayList<Case> caseList) {
        try {
            new FileWriter("caseList.txt", false).close(); // append is false so wipes out caseList.txt of all cases so cases don't appear twice
        } catch (Exception e) {
            System.out.println("Error creating file writer");
        }
        for (int i = 0; i < caseList.size(); i++) {
            caseList.get(i).writeToFile();
        }
        System.out.println("Successfully saved " + caseList.size() + " cases");
    }

    // menu to decide how the user wants to find their case in case they can't remember either case number or title
    public static Case findCase(Scanner scanner, ArrayList<Case> caseList) {
        System.out.println("Would you like to find your case through the case number or title"); 
        String answer = scanner.nextLine().toLowerCase();
        Case c;
        switch (answer) {
            case "case number":
                c = findCaseViaNumber(scanner, caseList);
                break;
            case "number":
                c = findCaseViaNumber(scanner, caseList);
                break;
            case "title":
                c = findCaseViaTitle(scanner, caseList);
                break;
            default:
                c = null;
                break;
        }
        return c;
    }

    public static Case findCaseViaNumber(Scanner scanner, ArrayList<Case> caseList) {
        int answer = -1; //-1 matches no case, so invalid input safely returns null
        try { // error handling for non int inputs
            System.out.println("What  case number do you want to look for");
            answer = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Input error");
        }

        for (Case c : caseList) {
            if (c.getCaseNumber() == answer) {
                return c;
            }
        }
        return null;
    }

    public static Case findCaseViaTitle(Scanner scanner, ArrayList<Case> caseList) { // Finds first case with that phrase in the title
        System.out.println("What search phrase do you want to look for in the title?");
        String answer = scanner.nextLine().toLowerCase();
        for (Case c : caseList) {
            if (c.getCaseTitle().toLowerCase().contains(answer)) { // not case sensitive, compares input to title, regardless of position in title
                return c;
            }
        }
        return null;
    }

}