package caseManager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StatusTest {
    @Test 
    void numOfStatuses(){
        assertEquals(6, Status.values().length);
    }

    @Test 
    void findingValidStatus(){
        assertEquals(Status.valueOf("in_testing"), Status.in_testing);
    }
    @Test 
    void findingInvalidStatus(){
        assertThrows(IllegalArgumentException.class, () -> Status.valueOf("banana"));
    }
}
