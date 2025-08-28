package bc;

import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final String toSimpleStringLogLevel(int v) {
        switch(v) {
            case 2: {
                return "V";
            }
            case 3: {
                return "D";
            }
            case 4: {
                return "I";
            }
            case 5: {
                return "W";
            }
            case 6: {
                return "E";
            }
            case 7: {
                return "A";
            }
            default: {
                return "NONE";
            }
        }
    }
}

