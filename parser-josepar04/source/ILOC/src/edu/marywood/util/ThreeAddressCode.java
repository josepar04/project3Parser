package edu.marywood.util;

public class ThreeAddressCode {
    public boolean isError;
    public int lineNumber;
    public int opCode;
    public int operand1;
    public int operand2;
    public int operand3;

    public ThreeAddressCode() {
        isError = true;
        lineNumber =0;
        opCode = 0;
        operand1 = 0;
        operand2 = 0;
        operand3 = 0;
    }
}
