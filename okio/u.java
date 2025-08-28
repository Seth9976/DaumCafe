package okio;

import java.io.File;
import java.nio.file.Path;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.internal.c;

public final class U {
    public U(s s0) {
        super();
    }

    public final V get(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        return U.get$default(this, file0, false, 1, null);
    }

    public final V get(File file0, boolean z) {
        A.checkNotNullParameter(file0, "<this>");
        String s = file0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return this.get(s, z);
    }

    public final V get(String s) {
        A.checkNotNullParameter(s, "<this>");
        return U.get$default(this, s, false, 1, null);
    }

    public final V get(String s, boolean z) {
        A.checkNotNullParameter(s, "<this>");
        return c.commonToPath(s, z);
    }

    public final V get(Path path0) {
        A.checkNotNullParameter(path0, "<this>");
        return U.get$default(this, path0, false, 1, null);
    }

    public final V get(Path path0, boolean z) {
        A.checkNotNullParameter(path0, "<this>");
        return this.get(path0.toString(), z);
    }

    public static V get$default(U u0, File file0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return u0.get(file0, z);
    }

    public static V get$default(U u0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return u0.get(s, z);
    }

    public static V get$default(U u0, Path path0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return u0.get(path0, z);
    }
}

