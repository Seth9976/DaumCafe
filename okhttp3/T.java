package okhttp3;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class t {
    public final ArrayList a;

    public t() {
        super();
        this.a = new ArrayList();
    }

    public final t add(String s, String[] arr_s) {
        A.checkNotNullParameter(s, "pattern");
        A.checkNotNullParameter(arr_s, "pins");
        for(int v = 0; v < arr_s.length; ++v) {
            v v1 = new v(s, arr_s[v]);
            this.a.add(v1);
        }
        return this;
    }

    public final CertificatePinner build() {
        return new CertificatePinner(s0.toSet(this.a), null, 2, null);
    }

    public final List getPins() {
        return this.a;
    }
}

