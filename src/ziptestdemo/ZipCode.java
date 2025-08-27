/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ziptestdemo;

/**
 *
 * @author 2484647
 */
public class ZipCode {
    private String zip;
    private int zipCode;

    
    public ZipCode(int zipCode) {
        if (String.valueOf(zipCode).length() < 5){
            
        }
        
        if (String.valueOf(zipCode).length() > 5){
            System.out.println("Error the zipCode is not 5 digits");
        }
        this.zipCode = zipCode;
    }
    
    public ZipCode(String zip) {
        if (zip.length() != 27){
            System.out.println("Error: bar code must be in multiples of 5-biniary digits");
        }
       
        if (zip.charAt(0) != 1 || zip.charAt(zip.length()) != 1){
            System.out.println("Error: bar code missing a 1 at the start or the end");
        }
        for(int i = 1; i < zip.length(); i++){
            if (zip.charAt(i) != 1 && zip.charAt(i) != 0){
                System.out.println("Error: bar code character:" + zip.charAt(i) + " must be a '0' or '1'");
            }
        }
        if (zip.contains("11000") ) {
            this.zip = zip;
        }
    }
    
    public String GetBarCode(){
        for(int i = 1; i < 5; i++){
            switch(zip) {
                case "0" -> zip += "11000";
                case "1" -> zip += "00011";
                case "2" -> zip += "00101";
                case "3" -> zip += "00110";
                case "4" -> zip += "01001";
                case "5" -> zip += "01010";
                case "6" -> zip += "01100";
                case "7" -> zip += "10001";
                case "8" -> zip += "10010";
                case "9" -> zip += "10100";
                default -> {return "Error: not a number";  
                }
        }
        return "1" + zip + "1";       
    }
    
    private int parseBarCode(){
        for
    return; }   
}
