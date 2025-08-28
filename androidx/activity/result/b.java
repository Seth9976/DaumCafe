package androidx.activity.result;

import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public static void getCREATOR$annotations() {
    }

    public final String resultCodeToString(int v) {
        switch(v) {
            case -1: {
                return "RESULT_OK";
            }
            case 0: {
                return "RESULT_CANCELED";
            }
            default: {
                return String.valueOf(v);
            }
        }
    }
}

