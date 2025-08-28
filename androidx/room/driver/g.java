package androidx.room.driver;

import C1.d;
import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class g {
    public g(s s0) {
        super();
    }

    public final l create(d d0, String s) {
        A.checkNotNullParameter(d0, "db");
        A.checkNotNullParameter(s, "sql");
        String s1 = T.trim(s).toString().toUpperCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
        String s2 = this.getStatementPrefix$room_runtime_release(s1);
        if(s2 == null) {
            return new k(d0, s);
        }
        switch(s2) {
            case "PRA": 
            case "SEL": 
            case "WIT": {
                return new j(d0, s);
            }
            default: {
                return new k(d0, s);
            }
        }
    }

    public final String getStatementPrefix$room_runtime_release(String s) {
        A.checkNotNullParameter(s, "sql");
        int v = s.length();
        int v1 = -1;
        if(v - 2 >= 0) {
            int v2 = 0;
            while(true) {
                if(v2 >= v - 2) {
                    goto label_26;
                }
                int v3 = s.charAt(v2);
                if(A.compare(v3, 0x20) > 0) {
                    switch(v3) {
                        case 45: {
                            if(s.charAt(v2 + 1) == 45) {
                                v2 = T.indexOf$default(s, '\n', v2 + 2, false, 4, null);
                                if(v2 < 0) {
                                    goto label_26;
                                }
                                goto label_24;
                            }
                            break;
                        }
                        case 0x2F: {
                            int v4 = v2 + 1;
                            if(s.charAt(v4) == 42) {
                                do {
                                    v4 = T.indexOf$default(s, '*', v4 + 1, false, 4, null);
                                    if(v4 < 0) {
                                        goto label_26;
                                    }
                                }
                                while(v4 + 1 < v - 2 && s.charAt(v4 + 1) != 0x2F);
                                v2 = v4 + 2;
                                continue;
                            }
                        }
                    }
                    v1 = v2;
                    goto label_26;
                }
            label_24:
                ++v2;
            }
        }
        else {
        label_26:
            if(v1 >= 0 && v1 <= s.length()) {
                String s1 = s.substring(v1, Math.min(v1 + 3, s.length()));
                A.checkNotNullExpressionValue(s1, "substring(...)");
                return s1;
            }
        }
        return null;
    }
}

