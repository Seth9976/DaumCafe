package le;

import Zd.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import kotlin.text.N;
import kotlin.text.T;
import okhttp3.Z;

public final class m {
    public m(s s0) {
        super();
    }

    public final n parse(Z z0) {
        A.checkNotNullParameter(z0, "responseHeaders");
        int v = z0.size();
        int v1 = 0;
        boolean z1 = false;
        Integer integer0 = null;
        boolean z2 = false;
        Integer integer1 = null;
        boolean z3 = false;
        boolean z4 = false;
        while(v1 < v) {
            if(N.equals(z0.name(v1), "Sec-WebSocket-Extensions", true)) {
                String s = z0.value(v1);
                int v2 = 0;
                while(v2 < s.length()) {
                    int v3 = c.delimiterOffset$default(s, ',', v2, 0, 4, null);
                    int v4 = c.delimiterOffset(s, ';', v2, v3);
                    int v5 = v4 + 1;
                    if(N.equals(c.trimSubstring(s, v2, v4), "permessage-deflate", true)) {
                        if(z1) {
                            z4 = true;
                        }
                        v2 = v5;
                        while(v2 < v3) {
                            int v6 = c.delimiterOffset(s, ';', v2, v3);
                            int v7 = c.delimiterOffset(s, '=', v2, v6);
                            String s1 = c.trimSubstring(s, v2, v7);
                            String s2 = v7 >= v6 ? null : T.removeSurrounding(c.trimSubstring(s, v7 + 1, v6), "\"");
                            v2 = v6 + 1;
                            if(N.equals(s1, "client_max_window_bits", true)) {
                                if(integer0 != null) {
                                    z4 = true;
                                }
                                integer0 = s2 == null ? null : M.toIntOrNull(s2);
                                if(integer0 != null) {
                                    continue;
                                }
                            }
                            else if(N.equals(s1, "client_no_context_takeover", true)) {
                                if(z2) {
                                    z4 = true;
                                }
                                if(s2 != null) {
                                    z4 = true;
                                }
                                z2 = true;
                                continue;
                            }
                            else if(N.equals(s1, "server_max_window_bits", true)) {
                                if(integer1 != null) {
                                    z4 = true;
                                }
                                integer1 = s2 == null ? null : M.toIntOrNull(s2);
                                if(integer1 != null) {
                                    continue;
                                }
                            }
                            else if(N.equals(s1, "server_no_context_takeover", true)) {
                                if(z3) {
                                    z4 = true;
                                }
                                if(s2 != null) {
                                    z4 = true;
                                }
                                z3 = true;
                                continue;
                            }
                            z4 = true;
                        }
                        z1 = true;
                    }
                    else {
                        v2 = v5;
                        z4 = true;
                    }
                }
            }
            ++v1;
        }
        return new n(z1, integer0, z2, integer1, z3, z4);
    }
}

