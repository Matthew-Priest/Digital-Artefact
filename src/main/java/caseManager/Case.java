package caseManager;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class Case { 
    private String caseName;
    private String caseDescription;
    private int caseNumber;
    private LocalDate caseDate; //Date that case was created
    private String caseDev;
    private Status status;
    private String closeReason = "";

    //Constructor Overloading. One for creating an initial case from create method, other for creating a case that has been read from a txt file
    //All parameters are strings because that is how they were received when the bufferedReader read from the txt file
    public Case(int caseNumber, String newName, String caseDescription, String caseDev, Status status) {
        this.caseNumber = caseNumber;
        this.caseName = newName;
        this.caseDescription = caseDescription;
        this.caseDev = caseDev;
        this.caseDate = LocalDate.now();
        this.status = status;
    }
    public Case(String caseNumber, String caseName, String caseDescription, String caseDev, String creationDate, Status status, String closeReason){
        this.caseName = caseName;
        this.caseDescription = caseDescription;
        this.caseDev = caseDev;
        this.caseDate = LocalDate.parse(creationDate);
        this.status = status;
        this.caseNumber = Integer.parseInt(caseNumber);
        if (closeReason == null) {
            this.closeReason = "";
        } else {
            this.closeReason = closeReason;
        }
    }
    @Override
    public String toString() {
        String text = "Case Number: " + caseNumber + "\n"
         + "Title: " + caseName + "\n"
         + "Description: " + caseDescription + "\n"
         + "Developer: " + caseDev + "\n"
         + "Date Created: " + caseDate + "\n"
         + "Status: " + status;
        if(status == Status.closed){
            text += "\nClose Reason: " + closeReason; //extra line if case has been closed
        }
        return text;
}
    //The order that these are written in matters hugely, as the program follows a set order and doesn't try to spot key words like "number" and adapt the order it receives each part of info
    public void writeToFile(){
        try {
            FileWriter myWriter = new FileWriter("caseList.txt", true); //adds cases to file. True so that cases can be appended to same file, as artefact.saveCases wipes the file

            myWriter.write("Case Number: " + caseNumber + "\n");
            myWriter.write("Case Name: " + caseName + "\n");
            myWriter.write("Description: " + caseDescription + "\n");
            myWriter.write("Developer: " + caseDev + "\n");
            myWriter.write("Date Created: " + caseDate + "\n");
            myWriter.write("Status: "+ status + "\n");
            if(status == Status.closed){
                myWriter.write("Close Reason: "+ closeReason + "\n");
            }
            myWriter.write("--------------------\n");

            myWriter.close();

        } catch (IOException e) {

            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    public void closeCase(String reason){
        this.status = Status.closed;
        this.closeReason = reason;
    }

    public int getCaseNumber() {
        return caseNumber;
    }
    public String getCaseTitle() {
        return caseName;
    }
    public String getCaseDescription() {
        return caseDescription;
    }
    public String getCaseDev() {
        return caseDev;
    }
    public Status getCaseStatus(){
        return status;
    }
    public String getCloseReason(){
        return closeReason;
    }
    public LocalDate getCaseDate(){
        return caseDate;
    }
    public void setCaseTitle(String title){
        this.caseName = title;
    }
    public void setCaseDescription(String description){
        this.caseDescription = description;
    }
    public void setCaseStatus(Status status){
        this.status = status;
    }
    public void setCaseDev(String caseDev){
        this.caseDev = caseDev;
    }


}