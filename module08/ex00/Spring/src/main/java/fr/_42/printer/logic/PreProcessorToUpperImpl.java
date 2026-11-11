package fr._42.printer.logic;

public class PreProcessorToUpperImpl implements PreProcessor{

    @Override
    public String processString(String str) {
        if (str == null){
            throw new NullPointerException("Can not process a null pointer into Upper case");
        }
        return str.toUpperCase();
    }
    

}