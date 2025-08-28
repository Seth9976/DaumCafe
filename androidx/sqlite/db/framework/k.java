package androidx.sqlite.db.framework;

import C1.d;
import C1.f;
import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

public final class k implements C1.k {
    public static final e Companion;
    public final Context b;
    public final String c;
    public final f d;
    public final boolean e;
    public final boolean f;
    public final l g;
    public boolean h;

    static {
        k.Companion = new e(null);
    }

    public k(Context context0, String s, f f0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "callback");
        this(context0, s, f0, false, false, 24, null);
    }

    public k(Context context0, String s, f f0, boolean z) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "callback");
        this(context0, s, f0, z, false, 16, null);
    }

    public k(Context context0, String s, f f0, boolean z, boolean z1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "callback");
        super();
        this.b = context0;
        this.c = s;
        this.d = f0;
        this.e = z;
        this.f = z1;
        this.g = n.lazy(new E9.f(this, 16));
    }

    public k(Context context0, String s, f f0, boolean z, boolean z1, int v, s s1) {
        this(context0, s, f0, ((v & 8) == 0 ? z : false), ((v & 16) == 0 ? z1 : false));
    }

    @Override  // C1.k
    public void close() {
        l l0 = this.g;
        if(l0.isInitialized()) {
            ((j)l0.getValue()).close();
        }
    }

    @Override  // C1.k
    public String getDatabaseName() {
        return this.c;
    }

    @Override  // C1.k
    public d getReadableDatabase() {
        return ((j)this.g.getValue()).getSupportDatabase(false);
    }

    @Override  // C1.k
    public d getWritableDatabase() {
        return ((j)this.g.getValue()).getSupportDatabase(true);
    }

    @Override  // C1.k
    public void setWriteAheadLoggingEnabled(boolean z) {
        l l0 = this.g;
        if(l0.isInitialized()) {
            ((j)l0.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.h = z;
    }
}

