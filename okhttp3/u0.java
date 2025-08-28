package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class u0 {
    public u0(s s0) {
        super();
    }

    public final Protocol get(String s) {
        A.checkNotNullParameter(s, "protocol");
        Protocol protocol0 = Protocol.HTTP_1_0;
        if(!A.areEqual(s, protocol0.protocol)) {
            protocol0 = Protocol.HTTP_1_1;
            if(!A.areEqual(s, protocol0.protocol)) {
                protocol0 = Protocol.H2_PRIOR_KNOWLEDGE;
                if(!A.areEqual(s, protocol0.protocol)) {
                    protocol0 = Protocol.HTTP_2;
                    if(!A.areEqual(s, protocol0.protocol)) {
                        protocol0 = Protocol.SPDY_3;
                        if(!A.areEqual(s, protocol0.protocol)) {
                            protocol0 = Protocol.QUIC;
                            if(!A.areEqual(s, protocol0.protocol)) {
                                throw new IOException("Unexpected protocol: " + s);
                            }
                        }
                    }
                }
            }
        }
        return protocol0;
    }
}

