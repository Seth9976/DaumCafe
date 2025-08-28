package kotlinx.serialization.json.internal;

public abstract class b {
    public static final char BEGIN_LIST = '[';
    public static final char BEGIN_OBJ = '{';
    public static final char COLON = ':';
    public static final char COMMA = ',';
    public static final char END_LIST = ']';
    public static final char END_OBJ = '}';
    public static final char INVALID = '\u0000';
    public static final String NULL = "null";
    public static final char STRING = '\"';
    public static final char STRING_ESC = '\\';
    public static final byte TC_BEGIN_LIST = 8;
    public static final byte TC_BEGIN_OBJ = 6;
    public static final byte TC_COLON = 5;
    public static final byte TC_COMMA = 4;
    public static final byte TC_END_LIST = 9;
    public static final byte TC_END_OBJ = 7;
    public static final byte TC_EOF = 10;
    public static final byte TC_INVALID = 0x7F;
    public static final byte TC_OTHER = 0;
    public static final byte TC_STRING = 1;
    public static final byte TC_STRING_ESC = 2;
    public static final byte TC_WHITESPACE = 3;
    public static final char UNICODE_ESC = 'u';
    public static final String allowStructuredMapKeysHint = "Use \'allowStructuredMapKeys = true\' in \'Json {}\' builder to convert such maps to [key1, value1, key2, value2,...] arrays.";
    public static final int asciiCaseMask = 0x20;
    public static final String coerceInputValuesHint = "Use \'coerceInputValues = true\' in \'Json {}\' builder to coerce nulls if property has a default value.";
    public static final String ignoreUnknownKeysHint = "Use \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys.";
    public static final String lenientHint = "Use \'isLenient = true\' in \'Json {}\' builder to accept non-compliant JSON.";
    public static final String specialFlowingValuesHint = "It is possible to deserialize them using \'JsonBuilder.allowSpecialFloatingPointValues = true\'";

    public static final byte charToTokenClass(char c) {
        return c >= 0x7E ? 0 : k.CHAR_TO_TOKEN[c];
    }

    public static final char escapeToChar(int v) {
        return v >= 0x75 ? '\u0000' : k.ESCAPE_2_CHAR[v];
    }

    public static final String tokenDescription(byte b) {
        switch(b) {
            case 1: {
                return "quotation mark \'\"\'";
            }
            case 2: {
                return "string escape sequence \'\\\'";
            }
            case 4: {
                return "comma \',\'";
            }
            case 5: {
                return "colon \':\'";
            }
            case 6: {
                return "start of the object \'{\'";
            }
            case 7: {
                return "end of the object \'}\'";
            }
            case 8: {
                return "start of the array \'[\'";
            }
            case 9: {
                return "end of the array \']\'";
            }
            case 10: {
                return "end of the input";
            }
            case 0x7F: {
                return "invalid token";
            }
            default: {
                return "valid token";
            }
        }
    }
}

