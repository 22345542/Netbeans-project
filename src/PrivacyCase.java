/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 348469396
 */
public class PrivacyCase extends EthicsCase{
    private String dataType;
    
     /**
     * Constructs a new MisinformationCase with a title, description, and media type.
     * 
     * @param caseTitle The title of the ethics case
     * @param description A detailed description of the case scenario
     * @param mediaType A type of privacy case 
     */
    public PrivacyCase(String caseTitle, String description, String dataType){
        super(caseTitle,description,"Privacy Case");
        this.dataType = dataType;
    }
    
    /**
    * Gets the type of data for the privacy case
    * 
    *@return The data type as a String
    */
    public String getDataType(){
        return dataType;
    }
    
    /**
     * Returns a string representation of the privacy case,
     * including base case details and the privacy type.
     *
     * @return A formatted String containing case details and Data type.
     */
    @Override
    public String toString(){
       return super.toString() + "\nData Type: " + dataType;
    }
}
