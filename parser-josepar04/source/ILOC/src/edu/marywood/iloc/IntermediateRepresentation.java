package edu.marywood.iloc;

import edu.marywood.util.Position;
import edu.marywood.util.ThreeAddressCode;

import java.io.*;

public class IntermediateRepresentation {
    private String filename;
    private DataOutputStream dout;

    public IntermediateRepresentation(String targetFilename) throws IOException {
        // Build filename location with path.
        filename = "output/" + targetFilename;

        dout = new DataOutputStream(new FileOutputStream(filename));
        System.out.println("Successfully opened target file: " + filename);
    }

    public void writeThreeAddressCode(ThreeAddressCode irLine) throws IOException {
        dout.writeBoolean(irLine.isError);
        dout.writeInt(irLine.lineNumber);
        dout.writeInt(irLine.opCode);
        dout.writeInt(irLine.operand1);
        dout.writeInt(irLine.operand2);
        dout.writeInt(irLine.operand3);
    }

    public void closeIR() {
        try {
            // Close the reader
            dout.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
