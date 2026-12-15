/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 346037930
 */


public class MisinformationCase extends EthicsCase{
    private String mediaType;
    
    /**
     * Constructs a new MisinformationCase with a title, description, and media type.
     * 
     * @param caseTitle The title of the ethics case
     * @param description A detailed description of the case scenario
     * @param mediaType A type of misinformation case 
     */
    public MisinformationCase(String caseTitle, String description, String mediaType){
        super(caseTitle,description, "Misinformation Case");
        this.mediaType = mediaType;
    }
    /**
    * Gets the type of media for the misinformation case
    * 
    *@return The media type as a String
    */
    public String getMediaType(){
        return mediaType;
    }
    
    /**
     * Returns a string representation of the misinformation case,
     * including base case details and the media type.
     *
     * @return A formatted String containing case details and IP type.
     */
    @Override    
    public String toString(){
        return super.toString() + "\nMedia Type: " + mediaType;
    }
        
}
