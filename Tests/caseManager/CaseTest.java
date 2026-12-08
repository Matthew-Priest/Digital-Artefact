package caseManager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import org.junit.jupiter.api.BeforeEach;

class CaseTest {

    //Getters 
    @Test 
    void getCaseNum(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        int caseNum = newCase.getCaseNumber();      
        assertEquals(2, caseNum);        
    } 

    @Test 
    void getCaseName(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        String caseName = newCase.getCaseTitle();
        assertEquals("testing", caseName);
    }

    @Test
    void getCaseDescription(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        String caseDescription = newCase.getCaseDescription();
        assertEquals("Junit Test", caseDescription);
    } 
    
    @Test 
    void getCaseDev(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        String caseDev = newCase.getCaseDev();
        assertEquals("Junit", caseDev);
    }

    @Test 
    void getCaseStatus(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        Status caseStatus = newCase.getStatus();
        assertEquals(Status.active, caseStatus);
    }

    //Setters
    @Test 
    void setCaseName(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.setCaseTitle("setTest");
        String caseName = newCase.getCaseTitle();
        assertEquals("setTest", caseName);
    }

    @Test
    void setCaseDescription(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.setCaseDescription("setTest");
        String caseDescription = newCase.getCaseDescription();
        assertEquals("setTest", caseDescription);
    } 
    
    @Test 
    void setCaseDev(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.setCaseDev("setTest");
        String caseDev = newCase.getCaseDev();
        assertEquals("setTest", caseDev);
    }

    @Test 
    void setCaseStatus(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.setCaseStatus(Status.in_development);
        Status caseStatus = newCase.getStatus();
        assertEquals(Status.in_development, caseStatus);
    }
    @Test 
    void setCaseStatusClosed(){
        Case newCase = new Case(2, "testing", "Junit Test", "Junit" , Status.active);
        newCase.closeCase("Fixed");
        Status caseStatus = newCase.getStatus();
        String closeReason = newCase.getCloseReason();
        assertEquals(Status.closed, caseStatus);
        assertEquals("Fixed", closeReason);
    }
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
        assertEquals(Status.active, newCase.getStatus());
    }
    @Test
    void constructor2(){
        Case newCase = new Case("2", "testing", "Junit Test", "Junit", "2026-12-05", Status.active, "");
        assertEquals(2, newCase.getCaseNumber());   // checks the String "2" was turned into the int 2
        assertEquals("testing", newCase.getCaseTitle());
        assertEquals(Status.active, newCase.getStatus());
        assertEquals(LocalDate.parse("2026-12-05"), newCase.getCaseDate());
        assertEquals("", newCase.getCloseReason());
    }

    @Test 
    void nullReason(){
        Case newCase = new Case("2", "testing", "Junit Test", "Junit", "2026-12-05", Status.active, "");
        assertEquals("", newCase.getCloseReason());
    }


    
}