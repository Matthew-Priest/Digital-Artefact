package caseManager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import org.junit.jupiter.api.BeforeEach;

class CaseTest {
    //Case has no close reason until status = closed
    @Test 
    void openCaseCloseReason(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        String closeReason = newCase.getCloseReason();
        assertEquals("", closeReason);
    }
    //To String works
    @Test 
    void caseToString(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        String output = newCase.toString();
        assertEquals("Case Number: 2\n" + //
                        "Title: testing\n" + //
                        "Description: Junit Test\n" + //
                        "Developer: Junit\n" + //
                        "Date Created: "+LocalDate.now()+"\n" + //
                        "Status: active", output);
    }
    //Both constructors work, based on number of parameters passed in
    @Test
    void constructor1(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        assertEquals(2, newCase.getCaseNumber());
        assertEquals("testing", newCase.getCaseTitle());
        assertEquals("Junit Test", newCase.getCaseDescription());
        assertEquals("Junit", newCase.getCaseDev());
        assertEquals(Status.active, newCase.getCaseStatus());
    }
    @Test
    void constructor2(){
        Case newCase = new Case("2", "testing", "Junit Test", "Junit", "2026-12-05", Status.active, "");
        assertEquals(2, newCase.getCaseNumber());   // checks the String "2" was turned into the int 2
        assertEquals("testing", newCase.getCaseTitle());
        assertEquals(Status.active, newCase.getCaseStatus());
        assertEquals(LocalDate.parse("2026-12-05"), newCase.getCaseDate());
        assertEquals("", newCase.getCloseReason());
    }

    @Test 
    void nullReason(){
        Case newCase = new Case("2", "testing", "Junit Test", "Junit", "2026-12-05", Status.active, null);
        assertEquals("", newCase.getCloseReason());
    }

    //close a case with a reason
    @Test
    void closeCase(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.closeCase("fixed in v2");
        assertEquals(Status.closed, newCase.getCaseStatus());
        assertEquals("fixed in v2", newCase.getCloseReason());
    }
    
    //view a closed case
    @Test
    void viewClosedCase(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.closeCase("fixed in v2");
        assertEquals("Case Number: 2\n" +
                     "Title: testing\n" +
                     "Description: Junit Test\n" +
                     "Developer: Junit\n" +
                     "Date Created: " + LocalDate.now() + "\n" +
                     "Status: closed\n" +
                     "Close Reason: fixed in v2", newCase.toString());
    }


    
}