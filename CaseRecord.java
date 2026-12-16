package edu.sdmesa.cisc191;
/**
 * Lead Author(s):
 * @author Noel Mathew
 * Resources:
 * https://docs.oracle.com/javase/tutorial/uiswing/painting/
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/Graphics2D.html
 * https://docs.oracle.com/javase/tutorial/2d/basic2d/?
 * https://www.youtube.com/watch?v=9wAOe62KBtM
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/time/format/DateTimeFormatter.html?
 * ChatGPT link: https://chatgpt.com/c/6b1ef0bf-c510-83e8-874a-2f5ee0ed50d4
 * date: 
 * 11/11/2026
 * Responsibilities of class:
 * - Store basic information about a case.
 * - Provide methods to access case information.
 * Other Contributers
 * Dad(Helped me with some of the coding especially for the date validation)
 */

public abstract class CaseRecord 
{
	// Instance variables
    private int caseId;
    private String patientName;
    private String dateReported;
    
    // Constructor
    public CaseRecord(int caseId, String patientName,
                      String dateReported)
    {
        this.caseId = caseId;
        this.patientName = patientName;
        this.dateReported = dateReported;
    }

    // Return the case ID
    public int getCaseId()
    {
        return caseId;
    }

    // Return the patient name
    public String getPatientName()
    {
        return patientName;
    }

    // Return the date reported
    public String getDateReported()
    {
        return dateReported;
    }

}
