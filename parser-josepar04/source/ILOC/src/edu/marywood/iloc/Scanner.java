package edu.marywood.iloc;

import edu.marywood.util.Position;
import edu.marywood.util.Token;

import java.io.FileReader;
import java.io.IOException;
import java.io.PushbackReader;

import static edu.marywood.iloc.ILOCConstants.*;

/**
 * <p><b>Scanner</b> will perform our lexical analysis on the incoming source file.</p>
 *
 */
public class Scanner {
    private String filename;
    private FileReader fr;
    private PushbackReader pr;
    // Add some local variables to track line and column positions
    private Position pos;

    /**
     * <p><b>Scanner</b> constructor will open the source file and initialize the position recorders.</p>
     *
     * @param sourceFilename identifies the file to compile
     * @throws IOException occurs on file exceptions
     */
    public Scanner(String sourceFilename) throws IOException {
        // Build filename location with path.
        filename = "input/" + sourceFilename;

        // Open the file reader
        fr = new FileReader(filename);

        // Create a PushbackReader using the file reader.
        pr = new PushbackReader(fr);

        pos = new Position();
        pos.line = 1;
        pos.column = 0;
    }

    public Token nextToken() throws IOException {
        Token token = new Token();
        int c;

        //token.category = Token.CAT_CODE.ERROR;
        //token.lexeme = 900;

        c = nextChar();

        // Eat up whitespace
        while (isWhiteSpace(c)) {
            c = nextChar();
            System.out.println("Chomp...");
        }

        token.pos.line = pos.line;
        token.pos.column = pos.column;

        //
        if (isNewLine(c)) {
            pushChar(c);
            scanNewLine(token);
        } else {
            if (c == '/') {
                // scanComment
                scanComment(token);
            } else {
                if (c >= '0' && c <= '9') {
                    pushChar(c);
                    scanConstant(token);
                } else {
                    pushChar(c);
                    scanOpCode(token);
                }
            }
        }

        if (token.category == Token.CAT_CODE.ERROR) {
            System.out.println("ERROR: Unrecognized character at line " + token.pos.line + ", column " + token.pos.column);
        }
        System.out.println(token);
        return token;
    }

    public void scanConstant(Token token) throws IOException {
        int c;
        int lex = 0;
        c = nextChar();
        while (c >= '0' && c <= '9') {
            int i = c - 48;
            lex = lex * 10 + i;
            System.out.println("ASCII: " + c + ", lex: " + lex);
            c = nextChar();
        }

        /*
        while (c >= '0' && c <= '9') {
            char cc = (char)c;
            int i = Character.getNumericValue(cc);
            lex = lex * 10 + 1;
            System.out.println("ASXII: " + c + ", scanned: " + cc + ", lex: " + lex);
            c = nextChar();
        }
         */

        pushChar(c);
        token.category = Token.CAT_CODE.CONSTANT;
        token.lexeme = lex;
    }

    public void scanOpCode(Token token) throws IOException {
        int c;
        c = nextChar();

        if (c == 'r') {
            //------ R ------
            c = peekChar();
            if (c >= '0' && c <= '9') {
                // Register
                scanConstant(token);
                token.category = Token.CAT_CODE.REGISTER;
                return;
            } else {
                // Possible RSHIFT
                System.out.println("RSHIFT");
                c = nextChar();
                if (c == 's') {
                    c = nextChar();
                    if (c == 'h') {
                        c = nextChar();
                        if (c == 'i') {
                            c = nextChar();
                            if (c == 'f') {
                                c = nextChar();
                                if (c == 't') {
                                    token.category = Token.CAT_CODE.ARITH;
                                    token.lexeme = Token.OP_CODE.RSHIFT.ordinal();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }

        if (c == 'l') {
            c = nextChar();
            if (c == 'o') {
                c = nextChar();
                if (c == 'a') {
                    c = nextChar();
                    if (c == 'd') {
                        c = peekChar();
                        if (c == 'I') {
                            //LOADI Accepted State
                            nextChar();
                            token.category = Token.CAT_CODE.LOADI;
                            token.lexeme = Token.OP_CODE.LOADI.ordinal();
                            return;
                        } else {
                            // LOAD Accepted State
                            token.category = Token.CAT_CODE.MEMORY;
                            token.lexeme = Token.OP_CODE.LOAD.ordinal();
                            return;
                        }
                    }
                }
            }

            if (c == 's') {
                c = nextChar();
                if (c == 'h') {
                    c = nextChar();
                    if (c == 'i') {
                        c = nextChar();
                        if (c == 'f') {
                            c = nextChar();
                            if (c == 't') {
                                token.category = Token.CAT_CODE.ARITH;
                                token.lexeme = Token.OP_CODE.LSHIFT.ordinal();
                                return;
                            }
                        }
                    }
                }
            }
        }

        if (c == 's') {
            c = nextChar();
            if (c == 't') {
                c = nextChar();
                if (c == 'o') {
                    c = nextChar();
                    if (c == 'r') {
                        c = nextChar();
                        if (c == 'e') {
                            token.category = Token.CAT_CODE.MEMORY;
                            token.lexeme = Token.OP_CODE.STORE.ordinal();
                            return;
                        }
                    }
                }
            }
            if (c == 'u') {
                c = nextChar();
                if (c == 'b') {
                    token.category = Token.CAT_CODE.ARITH;
                    token.lexeme = Token.OP_CODE.SUB.ordinal();
                    return;
                }
            }
        }

        if (c == 'a') {
            c = nextChar();
            if (c == 'd') {
                c = nextChar();
                if (c == 'd') {
                    token.category = Token.CAT_CODE.ARITH;
                    token.lexeme = Token.OP_CODE.ADD.ordinal();
                    return;
                }
            }
        }

        if (c == 'm') {
            c = nextChar();
            if (c == 'u') {
                c = nextChar();
                if (c == 'l') {
                    c = nextChar();
                    if (c == 't') {
                        token.category = Token.CAT_CODE.ARITH;
                        token.lexeme = Token.OP_CODE.MULT.ordinal();
                        return;
                    }
                }
            }
        }

        if (c == 'o') {
            c = nextChar();
            if (c == 'u') {
                c = nextChar();
                if (c == 't') {
                    c = nextChar();
                    if (c == 'p') {
                        c = nextChar();
                        if (c == 'u') {
                            c = nextChar();
                            if (c == 't') {
                                token.category = Token.CAT_CODE.OUTPUT;
                                token.lexeme = Token.OP_CODE.OUTPUT.ordinal();
                                return;
                            }
                        }
                    }
                }
            }
        }

        if (c == 'n') {
            c = nextChar();
            if (c == 'o') {
                c = nextChar();
                if (c == 'p') {
                    token.category = Token.CAT_CODE.NOP;
                    token.lexeme = Token.OP_CODE.NOP.ordinal();
                    return;
                }
            }
        }

        if (c == ',') {
            token.category = Token.CAT_CODE.COMMA;
            token.lexeme = 0;
            return;
        }

        if (c == '=') {
            c = nextChar();
            if (c == '>') {
                token.category = Token.CAT_CODE.INTO;
                token.lexeme = 0;
                return;
            }
        }
    }

    public void scanComment(Token token) throws IOException {
        int c;

        c = nextChar();
        if (c == '/') {
            // success Comment
            do {
                c = nextChar();
            } while (!isNewLine(c));

            // Push newline back
            pushChar(c);

            token.category = Token.CAT_CODE.COMMENT;
            token.lexeme = 0;
        }
    }

    public void scanNewLine(Token token) throws IOException {
        int c;

        c = nextChar();

        if (c == CHAR_EOF) {
            token.category = Token.CAT_CODE.EOF;
            token.lexeme = 0;
            return;
        }

        if (c == CHAR_CR) {
            //Windows
            c = peekChar();
            if (c == CHAR_LF) {
                nextChar();
            }
        }

        token.category = Token.CAT_CODE.EOL;
        token.lexeme = 0;
    }

    public boolean isNewLine(int c) {
        boolean result = c == CHAR_LF || c == CHAR_CR || c == CHAR_EOF;

        return result;
    }


    public boolean isWhiteSpace(int argChar) {
        return (argChar == CHAR_SPACE || argChar == CHAR_TAB);
    }

    /**
     * <p><b>nextChar</b> will read the next character from the input file using the PushbackReader,
     * which provides the ability to unread/push the character back into the file.</p>
     *
     * @return A single character from the file.
     * @throws IOException occurs on file exceptions
     */
    public int nextChar() throws IOException {
        int char1 = pr.read();
        // Increment column counter
        // If newline increment line counter
        if (char1 == CHAR_LF) {
            pos.line++;
            pos.column = 0;
        } else if (char1 != CHAR_CR && char1 != CHAR_EOF) {
            pos.column++;
        }
        return char1;
    }

    /**
     * <p><b>pushChar</b> pushes a character back into the file using the PushbackReader.</p>
     *
     * @param argChar will push back into the file reader
     * @throws IOException occurs on file exceptions
     */
    public void pushChar(int argChar) throws IOException {
        if (argChar != CHAR_EOF) {
            pr.unread(argChar);
        }

        // Decrement column counter
        // If pushing newline, decrement line counter
        if (argChar == CHAR_LF) {
            pos.line--;
            pos.column = 0;
        } else if (argChar != CHAR_CR && argChar != CHAR_EOF) {
            pos.column--;
        }
    }

    /**
     * <p><b>peekChar</b> allows you to peek at the next character without impacting the
     * file reader position.</p>
     *
     * @return A single character without moving file reader.
     * @throws IOException occurs on file exceptions
     */
    public int peekChar() throws IOException {
        int peeker = nextChar();
        pushChar(peeker);
        return peeker;
    }

    /**
     * <p><b>closeScanner</b> should always be called when you're done with the file.</p>
     */
    public void closeScanner() {
        try {
            // Close the reader
            pr.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
