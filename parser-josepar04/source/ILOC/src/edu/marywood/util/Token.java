package edu.marywood.util;

public class Token {
    public CAT_CODE category;
    public int lexeme;
    public Position pos;

    public Token() {
        pos = new Position();
        category = Token.CAT_CODE.ERROR;
        lexeme = 900;

    }

    public enum CAT_CODE {
        MEMORY(0, "Memory Operation"),
        LOADI(1, "LoadI"),
        ARITH(2, "Arithmetic Operation"),
        OUTPUT(3, "Output"),
        NOP(4, "NOP"),
        CONSTANT(5, "Constant"),
        REGISTER(6, "Register"),
        COMMA(7, "Comma"),
        INTO(8, "Into"),
        EOL(9, "End of Line"),
        EOF(10, "End of File"),
        COMMENT(11, "Comment"),
        ERROR(12, "Error");

        private int numVal;
        private String description;

        CAT_CODE(int numVal, String description) {
            this.numVal = numVal;
            this.description = description;
        }

        public int getNumVal() {
            return this.numVal;
        }

        public String getDescription() {
            return this.description;
        }


    }

    public enum OP_CODE {
        LOAD(0, "load"),
        LOADI(1, "loadI"),
        STORE(2, "store"),
        ADD(3, "add"),
        SUB(4, "sub"),
        MULT(5, "mult"),
        LSHIFT(6, "lshift"),
        RSHIFT(7, "rshift"),
        OUTPUT(8, "output"),
        NOP(9, "nop");

        private int numVal;
        private String description;

        OP_CODE(int numVal, String description) {
            this.numVal = numVal;
            this.description = description;
        }

        public int getNumVal() {
            return this.numVal;
        }

        public String getDescription() {
            return this.description;
        }

        public static String getDescriptionFromValue(CAT_CODE category, int numVal) {
            if (category == CAT_CODE.CONSTANT || category == CAT_CODE.REGISTER) {
                return String.valueOf(numVal);
            }

            if (category == CAT_CODE.COMMA
                    || category == CAT_CODE.INTO
                    || category == CAT_CODE.EOL
                    || category == CAT_CODE.EOF
                    || category == CAT_CODE.COMMENT
                    || category == CAT_CODE.ERROR) {
                return category.getDescription();
            }

            for (OP_CODE oc : OP_CODE.values()) {
                if (oc.numVal == numVal) {
                    return oc.getDescription();
                }
            }

            return null;
        }

    }

    @Override
    public String toString() {
        String retVal = "Token - Category: " + this.category.getDescription();
        retVal += ", Lexeme: " + OP_CODE.getDescriptionFromValue(this.category, this.lexeme);
        //System.out.println("Token: " + token.category.getDescription());
        //System.out.println("Lexeme: " + Token.OP_CODE.getDescriptionFromValue(token.category, token.lexeme));
        return retVal;
    }
}