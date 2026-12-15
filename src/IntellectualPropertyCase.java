/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 346037930
 */

    /**
    * Represents an intellectual property ethics case, extending the general EthicsCase class
    * to include details specific to IP rights and violations. 📜
    *
    * @author Your Name
    */
    public class IntellectualPropertyCase extends EthicsCase{
    /** The specific type of intellectual property involved (e.g., Copyright, Patent, Trademark). */
    private String ipType;
    
    /**
     * Constructs a new IntellectualPropertyCase with a title, description, and IP type.
     *
     * @param caseTitle   The title of the ethics case.
     * @param description A detailed description of the case scenario.
     * @param ipType      The type of intellectual property (e.g., Patent, Copyright).
     */
    public IntellectualPropertyCase(String caseTitle, String description, String ipType){
        super(caseTitle,description, "Intellectual Property Case");
        this.ipType = ipType;
    }
    
    /**
     * Gets the type of intellectual property for this case.
     *
     * @return The IP type as a String.
     */
    public String getIpType(){
        return ipType;
    }
    
    /**
     * Returns a string representation of the intellectual property case,
     * including base case details and the IP type.
     *
     * @return A formatted String containing case details and IP type.
     */
    @Override
    public String toString(){
        return super.toString() + "\nIp Type: " + ipType;
    }
        
        
}
