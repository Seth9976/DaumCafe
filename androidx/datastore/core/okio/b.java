package androidx.datastore.core.okio;

import androidx.datastore.core.D;
import androidx.datastore.preferences.core.i;
import java.io.Closeable;
import java.io.FileNotFoundException;
import kotlin.coroutines.d;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import okio.N;
import okio.V;
import okio.n;
import okio.x;

public class b implements D {
    public final x a;
    public final V b;
    public final c c;
    public final a d;

    public b(x x0, V v0, c c0) {
        A.checkNotNullParameter(x0, "fileSystem");
        A.checkNotNullParameter(v0, "path");
        A.checkNotNullParameter(c0, "serializer");
        super();
        this.a = x0;
        this.b = v0;
        this.c = c0;
        this.d = new a(false);
    }

    public static Object a(b b0, d d0) {
        Closeable closeable1;
        Throwable throwable4;
        Throwable throwable2;
        Closeable closeable0;
        b b1;
        Object object2;
        n n0;
        OkioReadScope.readData.1 okioReadScope$readData$10;
        if(d0 instanceof OkioReadScope.readData.1) {
            okioReadScope$readData$10 = (OkioReadScope.readData.1)d0;
            int v = okioReadScope$readData$10.label;
            if((v & 0x80000000) == 0) {
                okioReadScope$readData$10 = new OkioReadScope.readData.1(b0, d0);
            }
            else {
                okioReadScope$readData$10.label = v ^ 0x80000000;
            }
        }
        else {
            okioReadScope$readData$10 = new OkioReadScope.readData.1(b0, d0);
        }
        Object object0 = okioReadScope$readData$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        Throwable throwable0 = null;
        switch(okioReadScope$readData$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(b0.d.get()) {
                    throw new IllegalStateException("This scope has already been closed.");
                }
                try {
                    n0 = N.buffer(b0.a.source(b0.b));
                }
                catch(FileNotFoundException unused_ex) {
                    goto label_58;
                }
                try {
                    okioReadScope$readData$10.L$0 = b0;
                    okioReadScope$readData$10.L$1 = n0;
                    okioReadScope$readData$10.label = 1;
                    object2 = ((i)b0.c).readFrom(n0, okioReadScope$readData$10);
                }
                catch(Throwable throwable1) {
                    b1 = b0;
                    closeable0 = n0;
                    throwable2 = throwable1;
                    goto label_39;
                }
                if(object2 == object1) {
                    return object1;
                }
                b1 = b0;
                closeable0 = n0;
                object0 = object2;
                goto label_47;
            }
            case 1: {
                closeable0 = (Closeable)okioReadScope$readData$10.L$1;
                b1 = (b)okioReadScope$readData$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_47;
                }
                catch(Throwable throwable2) {
                }
            label_39:
                if(closeable0 != null) {
                    try {
                        closeable0.close();
                    }
                    catch(Throwable throwable3) {
                        try {
                            g.addSuppressed(throwable2, throwable3);
                            throwable4 = throwable2;
                            object0 = null;
                            goto label_53;
                        }
                        catch(FileNotFoundException unused_ex) {
                            goto label_57;
                        }
                    }
                }
                throwable4 = throwable2;
                object0 = null;
                goto label_53;
            label_47:
                if(closeable0 != null) {
                    try {
                        closeable0.close();
                    }
                    catch(Throwable throwable4) {
                        goto label_53;
                    }
                }
                throwable4 = null;
                try {
                label_53:
                    if(throwable4 != null) {
                        throw throwable4;
                    }
                    A.checkNotNull(object0);
                    return object0;
                label_57:
                    b0 = b1;
                }
                catch(FileNotFoundException unused_ex) {
                    goto label_57;
                }
            label_58:
                V v1 = b0.b;
                boolean z = b0.a.exists(v1);
                c c0 = b0.c;
                if(z) {
                    closeable1 = N.buffer(b0.a.source(v1));
                    try {
                        okioReadScope$readData$10.L$0 = closeable1;
                        okioReadScope$readData$10.L$1 = null;
                        okioReadScope$readData$10.label = 2;
                        object0 = ((i)c0).readFrom(((n)closeable1), okioReadScope$readData$10);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_82;
                    }
                    catch(Throwable throwable5) {
                        goto label_74;
                    }
                    return object1;
                }
                return ((i)c0).getDefaultValue();
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        closeable1 = (Closeable)okioReadScope$readData$10.L$0;
        try {
            r.throwOnFailure(object0);
        }
        catch(Throwable throwable5) {
        label_74:
            if(closeable1 != null) {
                try {
                    closeable1.close();
                }
                catch(Throwable throwable6) {
                    g.addSuppressed(throwable5, throwable6);
                }
            }
            throwable0 = throwable5;
            object0 = null;
            goto label_86;
        }
    label_82:
        if(closeable1 != null) {
            try {
                closeable1.close();
            }
            catch(Throwable throwable0) {
            }
        }
    label_86:
        if(throwable0 != null) {
            throw throwable0;
        }
        A.checkNotNull(object0);
        return object0;
    }

    @Override  // androidx.datastore.core.D
    public void close() {
        this.d.set(true);
    }

    @Override  // androidx.datastore.core.D
    public Object readData(d d0) {
        return b.a(this, d0);
    }
}

