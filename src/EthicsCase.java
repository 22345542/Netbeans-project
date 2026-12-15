/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 348469396
 */

/**
 * Represents a general ethics case with titles, descriptions, and categories.
 *
 * @author Your Name
 */
public class EthicsCase{
    /** The title of the ethics case. */
    private String caseTitle;
    /** A detailed description of the scenario. */
    private String description;
    /** The category or domain of the case (e.g., Medical, Privacy, Algorithm). */
    private String category;
    /** The official verdict associated with this case. */
    public Verdict verdict;
    
    /**
     * Constructs a new EthicsCase with a title, description, and category.
     *
     * @param caseTitle   The title of the case.
     * @param description A summary explaining the case details.
     * @param category    The general category of the case.
     */
    public EthicsCase(String caseTitle, String description, String category){
        this.caseTitle = caseTitle;
        this.description = description;
        this.category = category;
    }
    
    /**
     * Gets the title of the case.
     *
     * @return The case title as a String.
     */
    public String getCaseTitle(){
        return caseTitle;
    }
    
    /**
    * Gets detailed description of the case
    *
    * @return The case description as a String
    */
    public String getCaseDescription(){
        return description;
    }
    
    /**
    * Gets the category of the case
    *
    * @return The case category as a String 
    */
    public String getCategory(){
        return category;
    }
    /**
     * Returns a string representation of the ethics case.
     *
     * @return An empty String representation.
     */
    @Override
    public String toString(){
        return "";
    }
}