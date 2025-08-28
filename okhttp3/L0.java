package okhttp3;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l0 {
    public l0(s s0) {
        super();
    }

    public final void appendQuotedString$okhttp(StringBuilder stringBuilder0, String s) {
        A.checkNotNullParameter(stringBuilder0, "<this>");
        A.checkNotNullParameter(s, "key");
        stringBuilder0.append('\"');
        int v = s.length();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = s.charAt(v1);
            if(v2 == 10) {
                stringBuilder0.append("%0A");
            }
            else {
                switch(v2) {
                    case 13: {
                        stringBuilder0.append("%0D");
                        break;
                    }
                    case 34: {
                        stringBuilder0.append("%22");
                        break;
                    }
                    default: {
                        stringBuilder0.append(((char)v2));
                    }
                }
            }
        }
        stringBuilder0.append('\"');
    }
}

