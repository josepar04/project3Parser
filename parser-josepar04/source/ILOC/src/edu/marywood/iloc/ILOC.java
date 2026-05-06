package edu.marywood.iloc;
import edu.marywood.util.Token;

import java.io.IOException;

/**
 * <p><b>ILOC</b> (Intermediate Language for an Optimizing Compiler) compiler.</p>
 * <p>ILOC is like assembly language for a simple RISC (Reduced Instruction Set Computer) machine.</p>
 *
 * Note: This is the starting point for you to add your own code using the Scanner class methods:
 * <ul>
 *  <li>nextChar</li>
 *  <li>pushChar</li>
 *  <li>peekChar</li>
 * </ul>
 */
public class ILOC {
    private static Parser myParser;

    /**
     * <p><b>main</b> entry point of ILOC compiler</p>
     * @param args required file name located in input folder
     */

    static void main(String[] args) {
        String inFile = "";
        String outFile = "";

        System.out.println("Calling the program...");
        if (args.length > 0) {
            System.out.println("SUCCESS: Parameter(s) passed");
            inFile = args[0];
            if (args.length > 1) {
                outFile = args[1];
            } else {
                outFile = args[0];
            }
            System.out.printf("Infile: %s, Outfile: %s%n", inFile, outFile);
        } else {
            System.out.println("FAILURE: You must pass a parameter");
            System.exit(1);
        }

        try {
            myParser = new Parser(inFile, outFile);
            myParser.Parse();
        }
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.exit(1);
        }


        System.out.println("Finishing successfully.");
        System.exit(0);

    }
}
