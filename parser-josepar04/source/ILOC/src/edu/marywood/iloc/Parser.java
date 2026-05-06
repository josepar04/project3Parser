package edu.marywood.iloc;

import edu.marywood.util.ThreeAddressCode;
import edu.marywood.util.Token;

import java.io.IOException;

public class Parser {
    private Scanner myScanner;
    private IntermediateRepresentation ir;
    private Token token;

    public Parser(String sourceFile, String targetFile) throws IOException {
        myScanner = new Scanner(sourceFile);
        ir = new IntermediateRepresentation(targetFile);
    }

    public void Parse() throws Exception {
        boolean isError = true;
        int irLineNumber = 0;
        ThreeAddressCode irLine;

        token = myScanner.nextToken();

        while (token.category == Token.CAT_CODE.COMMENT
                || token.category == Token.CAT_CODE.EOL
                || token.category == Token.CAT_CODE.ERROR) {
            if (token.category == Token.CAT_CODE.ERROR) {
                System.out.println("ERROR at line " + token.pos.line + ", column " + token.pos.column + ": Unrecognized token, skipping line.");
                SkipToNextLine();
            }
            token = myScanner.nextToken();
        }

        while (token.category != Token.CAT_CODE.EOF) {
            irLine = new ThreeAddressCode();
            irLine.opCode = token.lexeme;

            switch (token.category) {
                case MEMORY:
                    isError = FinishMemoryOP(irLine);
                    break;
                case LOADI:
                    isError = FinishLoadI(irLine);
                    break;
                case ARITH:
                    isError = FinishArithOP(irLine);
                    break;
                case OUTPUT:
                    isError = FinishOutput(irLine);
                    break;
                case NOP:
                    isError = FinishNop(irLine);
                    break;
                default:
                    // Unknown Category
                    System.out.println("Unknown/Unexpected Category: ");
                    isError = true;
                    break;
            }

            if (isError) {
                System.out.println("ERROR at line " + token.pos.line + ", column " + token.pos.column + ": Syntax error, skipping line.");
                irLine.isError = true;
                irLine.lineNumber = irLineNumber++;
                ir.writeThreeAddressCode(irLine);
                SkipToNextLine();
            } else {
                irLine.isError = false;
                irLine.lineNumber = irLineNumber++;
                ir.writeThreeAddressCode(irLine);
                System.out.println("Parsed Successfully");
            }

            token = myScanner.nextToken();
            while (token.category == Token.CAT_CODE.COMMENT
                    || token.category == Token.CAT_CODE.EOL
                    || token.category == Token.CAT_CODE.ERROR) {
                if (token.category == Token.CAT_CODE.ERROR) {
                    System.out.println("ERROR at line " + token.pos.line + ", column " + token.pos.column + ": Unrecognized token, skipping line.");
                    SkipToNextLine();
                }
                token = myScanner.nextToken();
            }
        }

        System.out.println("Reached the end of the file.");
        myScanner.closeScanner();
        ir.closeIR();
    }

    public boolean FinishMemoryOP(ThreeAddressCode irLine) throws IOException {
        boolean retValue = true;
        token = myScanner.nextToken();
        if (token.category == Token.CAT_CODE.REGISTER) {
            irLine.operand1 = token.lexeme;
            token = myScanner.nextToken();
            if (token.category == Token.CAT_CODE.INTO) {
                token = myScanner.nextToken();
                if (token.category == Token.CAT_CODE.REGISTER) {
                    irLine.operand2 = token.lexeme;
                    token = myScanner.nextToken();
                    if (token.category == Token.CAT_CODE.EOL
                            || token.category == Token.CAT_CODE.EOF) {
                        retValue = false;
                    }
                }
            }
        }
        return retValue;
    }

    public boolean FinishLoadI(ThreeAddressCode irLine) throws IOException {
        boolean retValue = true;
        token = myScanner.nextToken();
        if (token.category == Token.CAT_CODE.CONSTANT) {
            // STORE THE CONSTANT VALUE IN OPERAND1
            irLine.operand1 = token.lexeme;
            token = myScanner.nextToken();
            if (token.category == Token.CAT_CODE.INTO) {
                token = myScanner.nextToken();
                if (token.category == Token.CAT_CODE.REGISTER) {
                    // STORE THE DESTINATION REGISTER IN OPERAND2
                    irLine.operand2 = token.lexeme;
                    token = myScanner.nextToken();
                    if (token.category == Token.CAT_CODE.EOL
                            || token.category == Token.CAT_CODE.EOF) {
                        retValue = false;
                    }
                }
            }
        }
        return retValue;
    }

    public boolean FinishArithOP(ThreeAddressCode irLine) throws IOException {
        boolean retValue = true;
        token = myScanner.nextToken();
        if (token.category == Token.CAT_CODE.REGISTER) {
            // STORE FIRST SOURCE REGISTER IN OPERAND1
            irLine.operand1 = token.lexeme;
            token = myScanner.nextToken();
            if (token.category == Token.CAT_CODE.COMMA) {
                token = myScanner.nextToken();
                if (token.category == Token.CAT_CODE.REGISTER) {
                    // STORE SECOND SOURCE REGISTER IN OPERAND2
                    irLine.operand2 = token.lexeme;
                    token = myScanner.nextToken();
                    if (token.category == Token.CAT_CODE.INTO) {
                        token = myScanner.nextToken();
                        if (token.category == Token.CAT_CODE.REGISTER) {
                            // STORE DESTINATION REGISTER IN OPERAND3
                            irLine.operand3 = token.lexeme;
                            token = myScanner.nextToken();
                            if (token.category == Token.CAT_CODE.EOL
                                    || token.category == Token.CAT_CODE.EOF) {
                                retValue = false;
                            }
                        }
                    }
                }
            }
        }
        return retValue;
    }

    public boolean FinishOutput(ThreeAddressCode irLine) throws IOException {
        boolean retValue = true;
        token = myScanner.nextToken();
        if (token.category == Token.CAT_CODE.CONSTANT) {
            irLine.operand1 = token.lexeme;
            token = myScanner.nextToken();
            if (token.category == Token.CAT_CODE.EOL
                    || token.category == Token.CAT_CODE.EOF) {
                retValue = false;
            }
        }
        return retValue;
    }

    public boolean FinishNop(ThreeAddressCode irLine) throws IOException {
        boolean retValue = true;
        // PEEK AT NEXT TOKEN: MUST BE EOL OR EOF FOR A VALID NOP
        token = myScanner.nextToken();
        if (token.category == Token.CAT_CODE.EOL
                || token.category == Token.CAT_CODE.EOF) {
            retValue = false;
        }
        return retValue;
    }

    public void SkipToNextLine() throws IOException {
        while (token.category != Token.CAT_CODE.EOL
                && token.category != Token.CAT_CODE.EOF) {
            token = myScanner.nextToken();
        }
    }

}
