package androidx.datastore.preferences.core;

import S0.b;
import U7.a;
import androidx.datastore.core.I;
import androidx.datastore.core.i;
import androidx.datastore.core.j;
import androidx.datastore.core.okio.OkioStorage;
import java.io.File;
import java.util.List;
import kotlin.collections.h0;
import kotlin.io.u;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import okio.U;
import okio.x;

public final class PreferenceDataStoreFactory {
    public static final PreferenceDataStoreFactory INSTANCE;

    static {
        PreferenceDataStoreFactory.INSTANCE = new PreferenceDataStoreFactory();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final i create(b b0, a a0) {
        A.checkNotNullParameter(a0, "produceFile");
        return PreferenceDataStoreFactory.create$default(this, b0, null, null, a0, 6, null);
    }

    public final i create(b b0, List list0, a a0) {
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(a0, "produceFile");
        return PreferenceDataStoreFactory.create$default(this, b0, list0, null, a0, 4, null);
    }

    public final i create(b b0, List list0, V v0, a a0) {
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(a0, "produceFile");
        androidx.datastore.preferences.core.PreferenceDataStoreFactory.create.delegate.1 preferenceDataStoreFactory$create$delegate$10 = new a() {
            final a $produceFile;

            {
                this.$produceFile = a0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final okio.V invoke() {
                File file0 = (File)this.$produceFile.invoke();
                if(!A.areEqual(u.getExtension(file0), "preferences_pb")) {
                    throw new IllegalStateException(("File extension for file: " + file0 + " does not match required extension for Preferences file: preferences_pb").toString());
                }
                File file1 = file0.getAbsoluteFile();
                A.checkNotNullExpressionValue(file1, "file.absoluteFile");
                return U.get$default(okio.V.Companion, file1, false, 1, null);
            }
        };
        return new PreferenceDataStore(this.create(new OkioStorage(x.SYSTEM, androidx.datastore.preferences.core.i.INSTANCE, null, preferenceDataStoreFactory$create$delegate$10, 4, null), b0, list0, v0));
    }

    public final i create(a a0) {
        A.checkNotNullParameter(a0, "produceFile");
        return PreferenceDataStoreFactory.create$default(this, null, null, null, a0, 7, null);
    }

    public final i create(I i0) {
        A.checkNotNullParameter(i0, "storage");
        return PreferenceDataStoreFactory.create$default(this, i0, null, null, null, 14, null);
    }

    public final i create(I i0, b b0) {
        A.checkNotNullParameter(i0, "storage");
        return PreferenceDataStoreFactory.create$default(this, i0, b0, null, null, 12, null);
    }

    public final i create(I i0, b b0, List list0) {
        A.checkNotNullParameter(i0, "storage");
        A.checkNotNullParameter(list0, "migrations");
        return PreferenceDataStoreFactory.create$default(this, i0, b0, list0, null, 8, null);
    }

    public final i create(I i0, b b0, List list0, V v0) {
        A.checkNotNullParameter(i0, "storage");
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(v0, "scope");
        return new PreferenceDataStore(j.INSTANCE.create(i0, b0, list0, v0));
    }

    public static i create$default(PreferenceDataStoreFactory preferenceDataStoreFactory0, b b0, List list0, V v0, a a0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            b0 = null;
        }
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 4) != 0) {
            v0 = W.CoroutineScope(j0.getIO().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        return preferenceDataStoreFactory0.create(b0, list0, v0, a0);
    }

    public static i create$default(PreferenceDataStoreFactory preferenceDataStoreFactory0, I i0, b b0, List list0, V v0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            b0 = null;
        }
        if((v1 & 4) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 8) != 0) {
            v0 = W.CoroutineScope(androidx.datastore.preferences.core.a.ioDispatcher().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        return preferenceDataStoreFactory0.create(i0, b0, list0, v0);
    }

    public final i createWithPath(b b0, a a0) {
        A.checkNotNullParameter(a0, "produceFile");
        return PreferenceDataStoreFactory.createWithPath$default(this, b0, null, null, a0, 6, null);
    }

    public final i createWithPath(b b0, List list0, a a0) {
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(a0, "produceFile");
        return PreferenceDataStoreFactory.createWithPath$default(this, b0, list0, null, a0, 4, null);
    }

    public final i createWithPath(b b0, List list0, V v0, a a0) {
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(a0, "produceFile");
        return this.create(b0, list0, v0, new a() {
            final a $produceFile;

            {
                this.$produceFile = a0;
                super(0);
            }

            public final File invoke() {
                return ((okio.V)this.$produceFile.invoke()).toFile();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final i createWithPath(a a0) {
        A.checkNotNullParameter(a0, "produceFile");
        return PreferenceDataStoreFactory.createWithPath$default(this, null, null, null, a0, 7, null);
    }

    public static i createWithPath$default(PreferenceDataStoreFactory preferenceDataStoreFactory0, b b0, List list0, V v0, a a0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            b0 = null;
        }
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 4) != 0) {
            v0 = W.CoroutineScope(androidx.datastore.preferences.core.a.ioDispatcher().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        return preferenceDataStoreFactory0.createWithPath(b0, list0, v0, a0);
    }
}

