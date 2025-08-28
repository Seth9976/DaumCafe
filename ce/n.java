package ce;

import java.net.ProtocolException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import okhttp3.D0;
import okhttp3.Protocol;

public final class n {
    public n(s s0) {
        super();
    }

    public final o get(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        return new o(d00.protocol(), d00.code(), d00.message());
    }

    public final o parse(String s) {
        int v1;
        Protocol protocol0;
        int v = 9;
        A.checkNotNullParameter(s, "statusLine");
        if(N.startsWith$default(s, "HTTP/1.", false, 2, null)) {
            if(s.length() < 9 || s.charAt(8) != 0x20) {
                throw new ProtocolException("Unexpected status line: " + s);
            }
            switch(s.charAt(7) - 0x30) {
                case 0: {
                    protocol0 = Protocol.HTTP_1_0;
                    break;
                }
                case 1: {
                    protocol0 = Protocol.HTTP_1_1;
                    break;
                }
                default: {
                    throw new ProtocolException("Unexpected status line: " + s);
                }
            }
        }
        else {
            if(!N.startsWith$default(s, "ICY ", false, 2, null)) {
                throw new ProtocolException("Unexpected status line: " + s);
            }
            protocol0 = Protocol.HTTP_1_0;
            v = 4;
        }
        if(s.length() < v + 3) {
            throw new ProtocolException("Unexpected status line: " + s);
        }
        try {
            String s1 = s.substring(v, v + 3);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
            v1 = Integer.parseInt(s1);
        }
        catch(NumberFormatException unused_ex) {
            throw new ProtocolException("Unexpected status line: " + s);
        }
        if(s.length() > v + 3) {
            if(s.charAt(v + 3) != 0x20) {
                throw new ProtocolException("Unexpected status line: " + s);
            }
            String s2 = s.substring(v + 4);
            A.checkNotNullExpressionValue(s2, "this as java.lang.String).substring(startIndex)");
            return new o(protocol0, v1, s2);
        }
        return new o(protocol0, v1, "");
    }
}

