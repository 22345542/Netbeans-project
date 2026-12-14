/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 348469396
 */
public class Verdict {

    private String caseTitle;
    private String studentVerdict;
    private String reason;
    
    public Verdict(){
        this.caseTitle = "";
        this.studentVerdict = "";
        this.reason = "";
    }
    
    public Verdict(String caseTitle, String studentVerdict, String reason){
        this.caseTitle = caseTitle;
        this.studentVerdict = studentVerdict;
        this.reason = reason;
    }
        
    public void setCaseTitle(String title){
        this.caseTitle = title;
    }
        
    public String getCaseTitle(){
        return caseTitle;
    }
        
    public void setReason(String reason){
        this.reason = reason;
    }
        
    public String getReason(){
        return reason;
    }
        
    public void setStudentVerdict(String verdict){
        this.studentVerdict = verdict;
    }
    
    public String getStudentVerdict(){
        return studentVerdict;
    }
        
    public String toString(){
        return "The case title is: " + caseTitle + " the reason is: " + reason + " Verdict is: " + studentVerdict;
    }
}