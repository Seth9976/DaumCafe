package ge;

import kotlin.jvm.internal.s;
import org.conscrypt.Conscrypt.Version;
import org.conscrypt.Conscrypt;

public final class h {
    public h(s s0) {
        super();
    }

    public final boolean atLeastVersion(int v, int v1, int v2) {
        Conscrypt.Version conscrypt$Version0 = Conscrypt.version();
        if(conscrypt$Version0.major() != v) {
            return conscrypt$Version0.major() > v;
        }
        return conscrypt$Version0.minor() == v1 ? conscrypt$Version0.patch() >= v2 : conscrypt$Version0.minor() > v1;
    }

    public static boolean atLeastVersion$default(h h0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = 0;
        }
        return h0.atLeastVersion(v, v1, v2);
    }

    // 去混淆评级： 低(20)
    public final j buildIfSupported() {
        return this.isSupported() ? new j(null) : null;
    }

    public final boolean isSupported() {
        return j.access$isSupported$cp();
    }
}

