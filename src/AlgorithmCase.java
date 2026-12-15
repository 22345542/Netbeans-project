/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 348469396
 */
public class AlgorithmCase extends EthicsCase{
    private String biasType;
    
    public AlgorithmCase(String caseTitle, String description, String biasType){
        super(caseTitle, description, "Algorithm Case");
        this.biasType = biasType;
    }
    
    public String getBiasType(){
        return biasType;
    }
    
    @Override
    public String toString(){
        return super.toString() + "Bias Type: " + biasType;
    }
}