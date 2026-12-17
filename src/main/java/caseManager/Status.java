package caseManager;
// Enum instead of a string to avoid typos like "in testin" being stored
// Shown here are the options that case statuses can take, nothing other than these 
public enum Status { 
    active,         
    in_development,
    ready_for_testing,
    in_testing,
    testing_complete,
    closed
}
