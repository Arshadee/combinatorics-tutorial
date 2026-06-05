package org.calculate.combinatorics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ComboCalculator {

    private static final String LIMIT = "-";

    public static List<String> getSourceListFromCommandLine(String[] args){

        List<String> list = new ArrayList<>();
        for(int i =0 ; i<args.length;i++){
            if(!args[i].contains(LIMIT)) {
                list.add(args[i]);
            }
        }

        return list;
    }

    public static int getComboLengthLimit(String[] args) {

        int index = args.length;
        try{
            return (args != null && args[index-1].contains(LIMIT)) ? Integer.parseInt(args[index-1].replace(LIMIT,"")) : index;
        }catch(NumberFormatException e){
            return index;
        }

    }

    public static List<String> combo(List<String> sourceList,
                                     String combo,
                                     int limit,
                                     List<String> result,
                                     int cursor) throws Exception {

        if(combo.length()==limit) {
            result.add(combo);
        }

        for (int i = cursor; i < sourceList.size(); i++) {
            combo(sourceList, combo+sourceList.get(i), limit, result, i+1);
        }

        return result;
    }

    public static void main(String[] args) throws Exception {

// Mode A: If the user provided command line arguments, execute their custom input
        if (args != null && args.length > 0) {
            System.out.println("=== Running with Custom Command Line Arguments ===");
            List<String> sourceList = getSourceListFromCommandLine(args);
            int limit = getComboLengthLimit(args);

            System.out.println("Source Pool : " + sourceList);
            System.out.println("Limit Size  : " + limit);

            List<String> result = combo(sourceList, "", limit, new ArrayList<>(), 0);
            System.out.println("Result      : " + result);
            System.out.println("Result Size : " + result.size());
            return;
        }

        // Mode B: Interactive Demo Suite (Runs automatically when hitting play in IntelliJ)
        System.out.println("=== Combinatorics Core Algorithm Demonstration ===");
        List<String> defaultPool = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        System.out.println("Source Pool (n): " + defaultPool + "\n");

        // Array of different limits to perfectly demonstrate the test cases
        int[] testLimits = {4, 3, 2, 1};

        for (int limit : testLimits) {
            List<String> variations = new ArrayList<>();
            combo(defaultPool, "", limit, variations, 0);

            System.out.println("Testing Limit (r) = " + limit);
            System.out.println("↳ Expected Result Size Formula: C(" + defaultPool.size() + ", " + limit + ")");
            System.out.println("↳ Generated Output: " + variations);
            System.out.println("↳ Total Count     : " + variations.size());
            System.out.println("----------------------------------------------------------------");
        }

    }
}