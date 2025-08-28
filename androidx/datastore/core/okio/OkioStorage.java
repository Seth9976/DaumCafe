package androidx.datastore.core.okio;

import U7.a;
import U7.p;
import androidx.datastore.core.I;
import androidx.datastore.core.J;
import androidx.datastore.core.u;
import java.util.LinkedHashSet;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import okio.V;
import okio.x;

public final class OkioStorage implements I {
    public static final d Companion;
    public final x a;
    public final c b;
    public final p c;
    public final a d;
    public final l e;
    public static final LinkedHashSet f;
    public static final f g;

    static {
        OkioStorage.Companion = new d(null);
        OkioStorage.f = new LinkedHashSet();
        OkioStorage.g = new f();
    }

    public OkioStorage(x x0, c c0, p p0, a a0) {
        A.checkNotNullParameter(x0, "fileSystem");
        A.checkNotNullParameter(c0, "serializer");
        A.checkNotNullParameter(p0, "coordinatorProducer");
        A.checkNotNullParameter(a0, "producePath");
        super();
        this.a = x0;
        this.b = c0;
        this.c = p0;
        this.d = a0;
        this.e = n.lazy(new a() {
            {
                OkioStorage.this = okioStorage0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final V invoke() {
                V v0 = (V)OkioStorage.access$getProducePath$p(OkioStorage.this).invoke();
                boolean z = v0.isAbsolute();
                OkioStorage okioStorage0 = OkioStorage.this;
                if(!z) {
                    throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + OkioStorage.access$getProducePath$p(okioStorage0) + ", instead got " + v0).toString());
                }
                return v0.normalized();
            }
        });
    }

    public OkioStorage(x x0, c c0, p p0, a a0, int v, s s0) {
        if((v & 4) != 0) {
            p0 = androidx.datastore.core.okio.OkioStorage.1.INSTANCE;
        }
        this(x0, c0, p0, a0);

        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lokio/V;", "path", "Lokio/x;", "<anonymous parameter 1>", "Landroidx/datastore/core/u;", "invoke", "(Lokio/V;Lokio/x;)Landroidx/datastore/core/u;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.datastore.core.okio.OkioStorage.1 extends Lambda implements p {
            public static final androidx.datastore.core.okio.OkioStorage.1 INSTANCE;

            static {
                androidx.datastore.core.okio.OkioStorage.1.INSTANCE = new androidx.datastore.core.okio.OkioStorage.1();
            }

            public androidx.datastore.core.okio.OkioStorage.1() {
                super(2);
            }

            public final u invoke(V v0, x x0) {
                A.checkNotNullParameter(v0, "path");
                A.checkNotNullParameter(x0, "<anonymous parameter 1>");
                return e.createSingleProcessCoordinator(v0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((x)object1));
            }
        }

    }

    public static final V access$getCanonicalPath(OkioStorage okioStorage0) {
        return (V)okioStorage0.e.getValue();
    }

    public static final a access$getProducePath$p(OkioStorage okioStorage0) {
        return okioStorage0.d;
    }

    @Override  // androidx.datastore.core.I
    public J createConnection() {
        String s = ((V)this.e.getValue()).toString();
        f f0 = OkioStorage.g;
        __monitor_enter(f0);
        try {
            LinkedHashSet linkedHashSet0 = OkioStorage.f;
            if(linkedHashSet0.contains(s)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + s + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore\'s active on the same file (by confirming that the scope is cancelled).").toString());
            }
            linkedHashSet0.add(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(f0);
            throw throwable0;
        }
        __monitor_exit(f0);
        Object object0 = this.e.getValue();
        V v0 = (V)this.e.getValue();
        Object object1 = this.c.invoke(v0, this.a);
        androidx.datastore.core.okio.OkioStorage.createConnection.2 okioStorage$createConnection$20 = new a() {
            {
                OkioStorage.this = okioStorage0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                f f0 = OkioStorage.Companion.getActiveFilesLock();
                __monitor_enter(f0);
                try {
                    OkioStorage.Companion.getActiveFiles$datastore_core_okio().remove(OkioStorage.access$getCanonicalPath(OkioStorage.this).toString());
                }
                catch(Throwable throwable0) {
                    __monitor_exit(f0);
                    throw throwable0;
                }
                __monitor_exit(f0);
            }
        };
        return new OkioStorageConnection(this.a, ((V)object0), this.b, ((u)object1), okioStorage$createConnection$20);
    }
}

