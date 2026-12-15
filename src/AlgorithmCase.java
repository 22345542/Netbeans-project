/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 348469396
 */

/**
 * Represents an algorithm ethics case, extending the general EthicsCase class
 * to include specific details about algorithmic bias.
 *
 * @author Your Name
 */
public class AlgorithmCase extends EthicsCase{
    /** The specific type of bias present in the algorithm (e.g., selection bias, confirmation bias). */
    private String biasType;
    
    /**
     * Constructs a new AlgorithmCase with a title, description, and bias type.
     *
     * @param caseTitle   The title of the ethics case.
     * @param description A detailed description of the case scenario.
     * @param biasType    The type of algorithmic bias identified in this case.
     */
    public AlgorithmCase(String caseTitle, String description, String biasType){
        super(caseTitle, description, "Algorithm Case");
        this.biasType = biasType;
    }
    /**
     * Gets the type of bias for this algorithm case.
     *
     * @return The bias type as a String.
     */
    public String getBiasType(){ 
        return biasType;
    }
    /**
     * Returns a string representation of the algorithm case, 
     * including base details and the bias type.
     *
     * @return A formatted String containing case details and bias type.
     */
    @Override
    public String toString(){
        return super.toString() + "Bias Type: " + biasType;
    }
}