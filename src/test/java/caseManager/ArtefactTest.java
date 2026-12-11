package caseManager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import org.junit.jupiter.api.BeforeEach;

class ArtefactTest {

    private ArrayList<Case> cases;

    // Runs before EVERY test, so each test gets a fresh list of 2 cases
    @BeforeEach
    void setUp(){
        cases = new ArrayList<>();
        cases.add(new Case(1, "Login bug", "Users can't log in", "Matthew", Status.active));
        cases.add(new Case(2, "Crash on save", "App crashes when saving", "Sam", Status.in_testing));
    }
    
    //All tests relating to creating cases
    //Create a case from scatch
    @Test
    void CreateACase(){
        Scanner input = new Scanner("Printer error\nWon't print reports\nSam\n");
        Artefact.createCase(input, cases);
        assertEquals(3, cases.size());// the 2 cases from setUp, plus the new one
        Case newCase = cases.get(2);// the new case is added at the end of the list
        assertEquals(3, newCase.getCaseNumber());
        assertEquals("Printer error", newCase.getCaseTitle());
        assertEquals("Won't print reports", newCase.getCaseDescription());
        assertEquals("Sam", newCase.getCaseDev());
        assertEquals(Status.active, newCase.getCaseStatus());
        assertEquals(LocalDate.now(), newCase.getCaseDate());
    }

    //Creating a case with blank responses
    @Test
    void createCaseWithEmptyResponses(){
        Scanner input = new Scanner("\nPrinter error\n\nWon't print reports\n\nSam\n");
        Artefact.createCase(input, cases);
        assertEquals(3, cases.size());
        Case newCase = cases.get(2);// the new case is added at the end of the list
        assertEquals(3, newCase.getCaseNumber());
        assertEquals("Printer error", newCase.getCaseTitle());
        assertEquals("Won't print reports", newCase.getCaseDescription());
        assertEquals("Sam", newCase.getCaseDev());
        assertEquals(Status.active, newCase.getCaseStatus());
        assertEquals(LocalDate.now(), newCase.getCaseDate());
    }
    @Test
    void createCaseWithMissingNumbers(){
        cases.remove(0);
        Scanner input = new Scanner("Printer error\nWon't print reports\nSam\n");
        Artefact.createCase(input, cases);
        assertEquals(2, cases.size());// the 2 cases from setUp, plus the new one, minus the removed case
        Case newCase = cases.get(1);// the new case is added at the end of the list
        assertEquals(3, newCase.getCaseNumber());
        assertEquals("Printer error", newCase.getCaseTitle());
        assertEquals("Won't print reports", newCase.getCaseDescription());
        assertEquals("Sam", newCase.getCaseDev());
        assertEquals(Status.active, newCase.getCaseStatus());
        assertEquals(LocalDate.now(), newCase.getCaseDate());
    }
    @Test
    void addingToEmptyList(){
        cases.remove(0);
        cases.remove(0);
        Scanner input = new Scanner("Printer error\nWon't print reports\nSam\n");
        Artefact.createCase(input, cases);
        assertEquals(1, cases.size());
        Case newCase = cases.get(0);// the new case is added at the end of the list
        assertEquals(1, newCase.getCaseNumber());
        assertEquals("Printer error", newCase.getCaseTitle());
        assertEquals("Won't print reports", newCase.getCaseDescription());
        assertEquals("Sam", newCase.getCaseDev());
        assertEquals(Status.active, newCase.getCaseStatus());
        assertEquals(LocalDate.now(), newCase.getCaseDate());
    }

    //All tests relating to finding cases
    //Find Case via number 
    @Test 
    void findCaseViaNumberWithMatchingCase(){
        Scanner input = new Scanner("number\n2\n");
        Case found = Artefact.findCase(input, cases);
        assertEquals("Crash on save", found.getCaseTitle());
    }
    //Find Case via case number
    @Test 
    void findCaseViaCaseNumberWithMatchingCase(){
        Scanner input = new Scanner("case number\n2\n");
        Case found = Artefact.findCase(input, cases);
        assertEquals("Crash on save", found.getCaseTitle());
    }
    //Find case via title
    @Test
    void findCaseViaTitle(){
        Scanner input = new Scanner("title\nCrash\n");
        Case found = Artefact.findCase(input, cases);
        assertEquals("Crash on save", found.getCaseTitle());
    }
    //Find case via title in capitals
    @Test
    void findCaseViaCapitalTitle(){
        Scanner input = new Scanner("title\nCRASH\n");
        Case found = Artefact.findCase(input, cases);
        assertEquals("Crash on save", found.getCaseTitle());
    }
    //Enter letters when asked for case number
    @Test
    void enterLettersIntoFindCaseViaNumber(){
        Scanner input = new Scanner("abc\n");
        Case found = Artefact.findCaseViaTitle(input, cases);
        assertNull(found);
    }
    //Enter a case number that doesn't exist
    @Test
    void enterWrongNumbersToFindCase(){
        Scanner input = new Scanner("12\n");
        Case found = Artefact.findCaseViaNumber(input, cases);
        assertNull(found);
    }
    //Enters a phrase that doesn't exist in any title
    @Test
    void enterWrongCaseTitle(){
        Scanner input = new Scanner("Temp\n");
        Case found = Artefact.findCaseViaNumber(input, cases);
        assertNull(found);
    }
    //enters something not right when asked how to search
    @Test
    void wrongSearchOption(){
        Scanner input = new Scanner("colour\n");
        Case found = Artefact.findCase(input, cases);
        assertNull(found);
    }

    //All tests relating to editing a case
    //Renaming a case Title validly
    @Test
    void renameCaseTitle(){
        Scanner input = new Scanner("number\n1\nname\nLogin Page Bug\n");
        Artefact.editCase(input, cases);
        assertEquals("Login Page Bug", cases.get(0).getCaseTitle());
    }
    //Renaming a case Description validly
    @Test
    void renameCaseDescription(){
        Scanner input = new Scanner("number\n1\ndescription\nJunit temp test\n");
        Artefact.editCase(input, cases);
        assertEquals("Junit temp test", cases.get(0).getCaseDescription());
    }
    //Renaming a case Dev validly
    @Test
    void renameCaseDev(){
        Scanner input = new Scanner("number\n1\nDev\nBen\n");
        Artefact.editCase(input, cases);
        assertEquals("Ben", cases.get(0).getCaseDev());
    }
    //Renaming a case Status validly
    @Test
    void renameCaseStatus(){
        Scanner input = new Scanner("number\n1\nStatus\nin development\n");
        Artefact.editCase(input, cases);
        assertEquals(Status.in_development, cases.get(0).getCaseStatus());
    }
    //Try to close a case through edit menu
    @Test
    void tryToCloseCaseViaEdit(){
        Scanner input = new Scanner("number\n1\nStatus\nclosed\n");
        Artefact.editCase(input, cases);
        assertEquals(Status.active, cases.get(0).getCaseStatus());
    }
    //Renaming a case Status to one that doesn't exist
    @Test
    void renameCaseStatus2(){
        Scanner input = new Scanner("number\n1\nStatus\ndonezo\n");
        Artefact.editCase(input, cases);
        assertEquals(Status.active, cases.get(0).getCaseStatus());
    }
    //Edit field that doesn't exist, then edit real field
    @Test
    void renameWrongField(){
        Scanner input = new Scanner("number\n1\ncolour\nname\nJunit temp test\n");
        Artefact.editCase(input, cases);
        assertEquals("Junit temp test", cases.get(0).getCaseTitle());
    }
    //All Tests relating to closing a test
    //

}
