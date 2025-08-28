package androidx.datastore.core.okio;

import U7.a;
import U7.p;
import U7.q;
import androidx.datastore.core.J;
import androidx.datastore.core.u;
import java.io.IOException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;
import okio.V;
import okio.x;

public final class OkioStorageConnection implements J {
    public final x a;
    public final V b;
    public final c c;
    public final u d;
    public final a e;
    public final androidx.datastore.core.okio.a f;
    public final b g;

    public OkioStorageConnection(x x0, V v0, c c0, u u0, a a0) {
        A.checkNotNullParameter(x0, "fileSystem");
        A.checkNotNullParameter(v0, "path");
        A.checkNotNullParameter(c0, "serializer");
        A.checkNotNullParameter(u0, "coordinator");
        A.checkNotNullParameter(a0, "onClose");
        super();
        this.a = x0;
        this.b = v0;
        this.c = c0;
        this.d = u0;
        this.e = a0;
        this.f = new androidx.datastore.core.okio.a(false);
        this.g = MutexKt.Mutex$default(false, 1, null);
    }

    @Override  // androidx.datastore.core.J
    public void close() {
        this.f.set(true);
        this.e.invoke();
    }

    @Override  // androidx.datastore.core.J
    public u getCoordinator() {
        return this.d;
    }

    @Override  // androidx.datastore.core.J
    public Object readScope(q q0, d d0) {
        Throwable throwable3;
        androidx.datastore.core.d d1;
        Object object2;
        boolean z1;
        Throwable throwable1;
        OkioStorageConnection okioStorageConnection0;
        androidx.datastore.core.okio.b b0;
        androidx.datastore.core.okio.OkioStorageConnection.readScope.1 okioStorageConnection$readScope$10;
        if(d0 instanceof androidx.datastore.core.okio.OkioStorageConnection.readScope.1) {
            okioStorageConnection$readScope$10 = (androidx.datastore.core.okio.OkioStorageConnection.readScope.1)d0;
            int v = okioStorageConnection$readScope$10.label;
            if((v & 0x80000000) == 0) {
                okioStorageConnection$readScope$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        OkioStorageConnection.this = okioStorageConnection0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OkioStorageConnection.this.readScope(null, this);
                    }
                };
            }
            else {
                okioStorageConnection$readScope$10.label = v ^ 0x80000000;
            }
        }
        else {
            okioStorageConnection$readScope$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                boolean Z$0;
                int label;
                Object result;

                {
                    OkioStorageConnection.this = okioStorageConnection0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OkioStorageConnection.this.readScope(null, this);
                }
            };
        }
        Object object0 = okioStorageConnection$readScope$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(okioStorageConnection$readScope$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.f.get()) {
                    throw new IllegalStateException("StorageConnection has already been disposed.");
                }
                boolean z = kotlinx.coroutines.sync.a.tryLock$default(this.g, null, 1, null);
                try {
                    b0 = new androidx.datastore.core.okio.b(this.a, this.b, this.c);
                }
                catch(Throwable throwable0) {
                    okioStorageConnection0 = this;
                    throwable1 = throwable0;
                    z1 = z;
                    goto label_64;
                }
                try {
                    okioStorageConnection$readScope$10.L$0 = this;
                    okioStorageConnection$readScope$10.L$1 = b0;
                    okioStorageConnection$readScope$10.Z$0 = z;
                    okioStorageConnection$readScope$10.label = 1;
                    object2 = q0.invoke(b0, O7.a.boxBoolean(z), okioStorageConnection$readScope$10);
                }
                catch(Throwable throwable2) {
                    okioStorageConnection0 = this;
                    d1 = b0;
                    throwable3 = throwable2;
                    z1 = z;
                    goto label_49;
                }
                if(object2 == object1) {
                    return object1;
                }
                okioStorageConnection0 = this;
                d1 = b0;
                object0 = object2;
                z1 = z;
                break;
            }
            case 1: {
                z1 = okioStorageConnection$readScope$10.Z$0;
                d1 = (androidx.datastore.core.d)okioStorageConnection$readScope$10.L$1;
                okioStorageConnection0 = (OkioStorageConnection)okioStorageConnection$readScope$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable3) {
                }
                try {
                label_49:
                    d1.close();
                    throw throwable3;
                }
                catch(Throwable throwable4) {
                    try {
                        g.addSuppressed(throwable3, throwable4);
                        throw throwable3;
                    }
                    catch(Throwable throwable1) {
                        goto label_64;
                    }
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            d1.close();
            throwable5 = null;
        }
        catch(Throwable throwable5) {
        }
        if(throwable5 == null) {
            if(z1) {
                kotlinx.coroutines.sync.a.unlock$default(okioStorageConnection0.g, null, 1, null);
            }
            return object0;
        }
        try {
            throw throwable5;
        }
        catch(Throwable throwable1) {
        }
    label_64:
        if(z1) {
            kotlinx.coroutines.sync.a.unlock$default(okioStorageConnection0.g, null, 1, null);
        }
        throw throwable1;
    }

    @Override  // androidx.datastore.core.J
    public Object writeScope(p p0, d d0) {
        androidx.datastore.core.d d1;
        Throwable throwable2;
        b b2;
        OkioStorageConnection okioStorageConnection1;
        V v3;
        OkioWriteScope okioWriteScope0;
        V v2;
        OkioStorageConnection okioStorageConnection0;
        b b0;
        V v1;
        androidx.datastore.core.okio.OkioStorageConnection.writeScope.1 okioStorageConnection$writeScope$10;
        if(d0 instanceof androidx.datastore.core.okio.OkioStorageConnection.writeScope.1) {
            okioStorageConnection$writeScope$10 = (androidx.datastore.core.okio.OkioStorageConnection.writeScope.1)d0;
            int v = okioStorageConnection$writeScope$10.label;
            if((v & 0x80000000) == 0) {
                okioStorageConnection$writeScope$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        OkioStorageConnection.this = okioStorageConnection0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OkioStorageConnection.this.writeScope(null, this);
                    }
                };
            }
            else {
                okioStorageConnection$writeScope$10.label = v ^ 0x80000000;
            }
        }
        else {
            okioStorageConnection$writeScope$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    OkioStorageConnection.this = okioStorageConnection0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OkioStorageConnection.this.writeScope(null, this);
                }
            };
        }
        Object object0 = okioStorageConnection$writeScope$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(okioStorageConnection$writeScope$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.f.get()) {
                    throw new IllegalStateException("StorageConnection has already been disposed.");
                }
                v1 = this.b.parent();
                if(v1 != null) {
                    this.a.createDirectories(v1, false);
                    okioStorageConnection$writeScope$10.L$0 = this;
                    okioStorageConnection$writeScope$10.L$1 = p0;
                    okioStorageConnection$writeScope$10.L$2 = v1;
                    b0 = this.g;
                    okioStorageConnection$writeScope$10.L$3 = b0;
                    okioStorageConnection$writeScope$10.label = 1;
                    if(b0.lock(null, okioStorageConnection$writeScope$10) == object1) {
                        return object1;
                    }
                    try {
                        okioStorageConnection0 = this;
                        v2 = v1.resolve(okioStorageConnection0.b.name() + ".tmp");
                        goto label_39;
                    }
                    catch(Throwable throwable0) {
                        b0.unlock(null);
                        throw throwable0;
                    }
                }
                throw new IllegalStateException("must have a parent path");
            }
            case 1: {
                b b1 = (b)okioStorageConnection$writeScope$10.L$3;
                v1 = (V)okioStorageConnection$writeScope$10.L$2;
                p p1 = (p)okioStorageConnection$writeScope$10.L$1;
                okioStorageConnection0 = (OkioStorageConnection)okioStorageConnection$writeScope$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                p0 = p1;
                try {
                    v2 = v1.resolve(okioStorageConnection0.b.name() + ".tmp");
                    try {
                    label_39:
                        okioStorageConnection0.a.delete(v2, false);
                        okioWriteScope0 = new OkioWriteScope(okioStorageConnection0.a, v2, okioStorageConnection0.c);
                        goto label_44;
                    }
                    catch(IOException iOException0) {
                    }
                }
                catch(Throwable throwable0) {
                    b0.unlock(null);
                    throw throwable0;
                }
                goto label_89;
                try {
                label_44:
                    okioStorageConnection$writeScope$10.L$0 = okioStorageConnection0;
                    okioStorageConnection$writeScope$10.L$1 = b0;
                    okioStorageConnection$writeScope$10.L$2 = v2;
                    okioStorageConnection$writeScope$10.L$3 = okioWriteScope0;
                    okioStorageConnection$writeScope$10.label = 2;
                    if(p0.invoke(okioWriteScope0, okioStorageConnection$writeScope$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable1) {
                    v3 = v2;
                    okioStorageConnection1 = okioStorageConnection0;
                    b2 = b0;
                    throwable2 = throwable1;
                    d1 = okioWriteScope0;
                    goto label_71;
                }
                v3 = v2;
                d1 = okioWriteScope0;
                okioStorageConnection1 = okioStorageConnection0;
                b2 = b0;
                break;
            }
            case 2: {
                d1 = (androidx.datastore.core.d)okioStorageConnection$writeScope$10.L$3;
                v3 = (V)okioStorageConnection$writeScope$10.L$2;
                b2 = (b)okioStorageConnection$writeScope$10.L$1;
                okioStorageConnection1 = (OkioStorageConnection)okioStorageConnection$writeScope$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable2) {
                }
                try {
                label_71:
                    d1.close();
                    throw throwable2;
                }
                catch(Throwable throwable3) {
                    try {
                        g.addSuppressed(throwable2, throwable3);
                        throw throwable2;
                    }
                    catch(IOException iOException0) {
                        goto label_86;
                    }
                    catch(Throwable throwable0) {
                        b0 = b2;
                        b0.unlock(null);
                        throw throwable0;
                    }
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            d1.close();
            throwable4 = null;
        }
        catch(Throwable throwable4) {
        }
        try {
            if(throwable4 != null) {
                throw throwable4;
            }
            if(okioStorageConnection1.a.exists(v3)) {
                okioStorageConnection1.a.atomicMove(v3, okioStorageConnection1.b);
            }
            goto label_98;
        }
        catch(IOException iOException0) {
        label_86:
            okioStorageConnection0 = okioStorageConnection1;
            b0 = b2;
            v2 = v3;
            try {
            label_89:
                if(okioStorageConnection0.a.exists(v2)) {
                    try {
                        okioStorageConnection0.a.delete(v2);
                    }
                    catch(IOException unused_ex) {
                    }
                }
                throw iOException0;
            }
            catch(Throwable throwable0) {
            }
        }
        catch(Throwable throwable0) {
            b0 = b2;
        }
        b0.unlock(null);
        throw throwable0;
    label_98:
        b2.unlock(null);
        return L.INSTANCE;
    }
}

