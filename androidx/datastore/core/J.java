package androidx.datastore.core;

import S0.b;
import U7.a;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;

public final class j {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final i create(E e0, b b0, a a0) {
        A.checkNotNullParameter(e0, "serializer");
        A.checkNotNullParameter(a0, "produceFile");
        return j.create$default(this, e0, b0, null, null, a0, 12, null);
    }

    public final i create(E e0, b b0, List list0, a a0) {
        A.checkNotNullParameter(e0, "serializer");
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(a0, "produceFile");
        return j.create$default(this, e0, b0, list0, null, a0, 8, null);
    }

    public final i create(E e0, b b0, List list0, V v0, a a0) {
        A.checkNotNullParameter(e0, "serializer");
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(a0, "produceFile");
        return this.create(new FileStorage(e0, null, a0, 2, null), b0, list0, v0);
    }

    public final i create(E e0, a a0) {
        A.checkNotNullParameter(e0, "serializer");
        A.checkNotNullParameter(a0, "produceFile");
        return j.create$default(this, e0, null, null, null, a0, 14, null);
    }

    public final i create(I i0) {
        A.checkNotNullParameter(i0, "storage");
        return j.create$default(this, i0, null, null, null, 14, null);
    }

    public final i create(I i0, b b0) {
        A.checkNotNullParameter(i0, "storage");
        return j.create$default(this, i0, b0, null, null, 12, null);
    }

    public final i create(I i0, b b0, List list0) {
        A.checkNotNullParameter(i0, "storage");
        A.checkNotNullParameter(list0, "migrations");
        return j.create$default(this, i0, b0, list0, null, 8, null);
    }

    public final i create(I i0, b b0, List list0, V v0) {
        A.checkNotNullParameter(i0, "storage");
        A.checkNotNullParameter(list0, "migrations");
        A.checkNotNullParameter(v0, "scope");
        if(b0 == null) {
            b0 = new S0.a();
        }
        return new DataStoreImpl(i0, f0.listOf(h.Companion.getInitializer(list0)), b0, v0);
    }

    public static i create$default(j j0, E e0, b b0, List list0, V v0, a a0, int v1, Object object0) {
        if((v1 & 4) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 8) != 0) {
            v0 = W.CoroutineScope(j0.getIO().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        return j0.create(e0, ((v1 & 2) == 0 ? b0 : null), list0, v0, a0);
    }

    public static i create$default(j j0, I i0, b b0, List list0, V v0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            b0 = null;
        }
        if((v1 & 4) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 8) != 0) {
            v0 = W.CoroutineScope(androidx.datastore.core.a.ioDispatcher().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        return j0.create(i0, b0, list0, v0);
    }
}

