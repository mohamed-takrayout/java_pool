package fr._42.printer.logic;

public class PreProcessorToLowerImpl implements PreProcessor {

    @Override
    public String processString(String str) {
        if (str == null) {
            throw new NullPointerException("Can not process a null pointer into Lower case");
        }
        return str.toLowerCase();
    }
}
