package androidx.datastore.core;

import U7.a;
import U7.l;
import java.io.File;
import java.util.LinkedHashSet;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class FileStorage implements I {
    public static final r Companion;
    public final E a;
    public final l b;
    public final a c;
    public static final LinkedHashSet d;
    public static final Object e;

    static {
        FileStorage.Companion = new r(null);
        FileStorage.d = new LinkedHashSet();
        FileStorage.e = new Object();
    }

    public FileStorage(E e0, l l0, a a0) {
        A.checkNotNullParameter(e0, "serializer");
        A.checkNotNullParameter(l0, "coordinatorProducer");
        A.checkNotNullParameter(a0, "produceFile");
        super();
        this.a = e0;
        this.b = l0;
        this.c = a0;
    }

    public FileStorage(E e0, l l0, a a0, int v, s s0) {
        if((v & 2) != 0) {
            l0 = androidx.datastore.core.FileStorage.1.INSTANCE;
        }
        this(e0, l0, a0);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ljava/io/File;", "it", "Landroidx/datastore/core/u;", "invoke", "(Ljava/io/File;)Landroidx/datastore/core/u;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.datastore.core.FileStorage.1 extends Lambda implements l {
            public static final androidx.datastore.core.FileStorage.1 INSTANCE;

            static {
                androidx.datastore.core.FileStorage.1.INSTANCE = new androidx.datastore.core.FileStorage.1();
            }

            public androidx.datastore.core.FileStorage.1() {
                super(1);
            }

            public final u invoke(File file0) {
                A.checkNotNullParameter(file0, "it");
                return w.createSingleProcessCoordinator(file0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((File)object0));
            }
        }

    }

    @Override  // androidx.datastore.core.I
    public J createConnection() {
        File file0 = ((File)this.c.invoke()).getCanonicalFile();
        Object object0 = FileStorage.e;
        __monitor_enter(object0);
        try {
            String s = file0.getAbsolutePath();
            LinkedHashSet linkedHashSet0 = FileStorage.d;
            if(linkedHashSet0.contains(s)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + s + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore\'s active on the same file (by confirming that the scope is cancelled).").toString());
            }
            A.checkNotNullExpressionValue(s, "path");
            linkedHashSet0.add(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        A.checkNotNullExpressionValue(file0, "file");
        u u0 = (u)this.b.invoke(file0);
        androidx.datastore.core.FileStorage.createConnection.2 fileStorage$createConnection$20 = new a() {
            final File $file;

            {
                this.$file = file0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                Object object0 = FileStorage.Companion.getActiveFilesLock$datastore_core_release();
                __monitor_enter(object0);
                try {
                    FileStorage.Companion.getActiveFiles$datastore_core_release().remove(this.$file.getAbsolutePath());
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
            }
        };
        return new FileStorageConnection(file0, this.a, u0, fileStorage$createConnection$20);
    }
}

