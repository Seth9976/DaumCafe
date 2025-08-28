package me.saket.telephoto.subsamplingimage;

import android.net.Uri;
import androidx.compose.ui.graphics.A0;
import java.io.Closeable;
import kotlin.jvm.internal.A;
import okio.V;

public final class l {
    public static final l a;

    static {
        l.a = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final m asset(String s, A0 a00) {
        A.checkNotNullParameter(s, "name");
        return new a(b.constructor-impl(s), a00, null);
    }

    public static m asset$default(l l0, String s, A0 a00, int v, Object object0) {
        if((v & 2) != 0) {
            a00 = null;
        }
        return l0.asset(s, a00);
    }

    public final m contentUri(Uri uri0, A0 a00) {
        A.checkNotNullParameter(uri0, "uri");
        String s = n.asAssetPathOrNull(uri0);
        return s != null ? new a(s, a00, null) : new v(uri0, a00);
    }

    public static m contentUri$default(l l0, Uri uri0, A0 a00, int v, Object object0) {
        if((v & 2) != 0) {
            a00 = null;
        }
        return l0.contentUri(uri0, a00);
    }

    public final m file(V v0, A0 a00, Closeable closeable0) {
        A.checkNotNullParameter(v0, "path");
        return new c(v0, a00, closeable0);
    }

    public static m file$default(l l0, V v0, A0 a00, Closeable closeable0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            a00 = null;
        }
        if((v1 & 4) != 0) {
            closeable0 = null;
        }
        return l0.file(v0, a00, closeable0);
    }

    public final m rawSource(U7.a a0, A0 a00, Closeable closeable0) {
        A.checkNotNullParameter(a0, "source");
        return new g(a0, a00, closeable0);
    }

    public static m rawSource$default(l l0, U7.a a0, A0 a00, Closeable closeable0, int v, Object object0) {
        if((v & 2) != 0) {
            a00 = null;
        }
        if((v & 4) != 0) {
            closeable0 = null;
        }
        return l0.rawSource(a0, a00, closeable0);
    }

    public final m resource(int v, A0 a00) {
        return new h(v, a00);
    }

    public static m resource$default(l l0, int v, A0 a00, int v1, Object object0) {
        if((v1 & 2) != 0) {
            a00 = null;
        }
        return l0.resource(v, a00);
    }
}

