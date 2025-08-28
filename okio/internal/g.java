package okio.internal;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;
import okio.V;

public final class g {
    public g(s s0) {
        super();
    }

    public static final boolean access$keepPath(g g0, V v0) {
        g0.getClass();
        return !N.endsWith(v0.name(), ".class", true);
    }

    public final V getROOT() {
        return ResourceFileSystem.e;
    }

    public final V removeBase(V v0, V v1) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(v1, "base");
        return this.getROOT().resolve(N.replace$default(T.removePrefix(v0.toString(), v1.toString()), '\\', '/', false, 4, null));
    }
}

