package androidx.datastore.core.okio;

import androidx.datastore.core.P;
import androidx.datastore.preferences.core.i;
import java.io.Closeable;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import okio.N;
import okio.V;
import okio.m;
import okio.u;
import okio.x;

public final class OkioWriteScope extends b implements P {
    public OkioWriteScope(x x0, V v0, c c0) {
        A.checkNotNullParameter(x0, "fileSystem");
        A.checkNotNullParameter(v0, "path");
        A.checkNotNullParameter(c0, "serializer");
        super(x0, v0, c0);
    }

    @Override  // androidx.datastore.core.P
    public Object writeData(Object object0, d d0) {
        L l1;
        L l0;
        Closeable closeable3;
        Closeable closeable2;
        Throwable throwable3;
        Closeable closeable1;
        m m0;
        Closeable closeable0;
        androidx.datastore.core.okio.OkioWriteScope.writeData.1 okioWriteScope$writeData$10;
        if(d0 instanceof androidx.datastore.core.okio.OkioWriteScope.writeData.1) {
            okioWriteScope$writeData$10 = (androidx.datastore.core.okio.OkioWriteScope.writeData.1)d0;
            int v = okioWriteScope$writeData$10.label;
            if((v & 0x80000000) == 0) {
                okioWriteScope$writeData$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        OkioWriteScope.this = okioWriteScope0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OkioWriteScope.this.writeData(null, this);
                    }
                };
            }
            else {
                okioWriteScope$writeData$10.label = v ^ 0x80000000;
            }
        }
        else {
            okioWriteScope$writeData$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    OkioWriteScope.this = okioWriteScope0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OkioWriteScope.this.writeData(null, this);
                }
            };
        }
        Object object1 = okioWriteScope$writeData$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        Throwable throwable0 = null;
        switch(okioWriteScope$writeData$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(this.d.get()) {
                    throw new IllegalStateException("This scope has already been closed.");
                }
                closeable0 = this.a.openReadWrite(this.b);
                try {
                    m0 = N.buffer(u.sink$default(((u)closeable0), 0L, 1, null));
                }
                catch(Throwable throwable1) {
                    goto label_67;
                }
                try {
                    okioWriteScope$writeData$10.L$0 = closeable0;
                    okioWriteScope$writeData$10.L$1 = closeable0;
                    okioWriteScope$writeData$10.L$2 = m0;
                    okioWriteScope$writeData$10.label = 1;
                    if(((i)this.c).writeTo(object0, m0, okioWriteScope$writeData$10) == object2) {
                        return object2;
                    }
                }
                catch(Throwable throwable2) {
                    closeable1 = closeable0;
                    throwable3 = throwable2;
                    closeable2 = m0;
                    break;
                }
                closeable1 = closeable0;
                closeable3 = closeable1;
                closeable2 = m0;
                goto label_42;
            }
            case 1: {
                closeable2 = (Closeable)okioWriteScope$writeData$10.L$2;
                closeable3 = (u)okioWriteScope$writeData$10.L$1;
                closeable1 = (Closeable)okioWriteScope$writeData$10.L$0;
                try {
                    r.throwOnFailure(object1);
                label_42:
                    ((u)closeable3).flush();
                    l0 = L.INSTANCE;
                    goto label_54;
                }
                catch(Throwable throwable3) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(closeable2 == null) {
            goto label_51;
        }
        else {
            try {
                closeable2.close();
                goto label_51;
            }
            catch(Throwable throwable4) {
                try {
                    g.addSuppressed(throwable3, throwable4);
                label_51:
                    Throwable throwable5 = throwable3;
                    l0 = null;
                    goto label_60;
                label_54:
                    if(closeable2 == null) {
                    label_59:
                        throwable5 = null;
                    }
                    else {
                        try {
                            closeable2.close();
                            goto label_59;
                        }
                        catch(Throwable throwable5) {
                        }
                    }
                label_60:
                    if(throwable5 != null) {
                        throw throwable5;
                    }
                    A.checkNotNull(l0);
                    l1 = L.INSTANCE;
                    goto label_75;
                }
                catch(Throwable throwable1) {
                }
            }
        }
        closeable0 = closeable1;
    label_67:
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(Throwable throwable6) {
                g.addSuppressed(throwable1, throwable6);
            }
        }
        throwable0 = throwable1;
        l1 = null;
        goto label_79;
    label_75:
        if(closeable1 != null) {
            try {
                closeable1.close();
            }
            catch(Throwable throwable0) {
            }
        }
    label_79:
        if(throwable0 != null) {
            throw throwable0;
        }
        A.checkNotNull(l1);
        return L.INSTANCE;
    }
}

