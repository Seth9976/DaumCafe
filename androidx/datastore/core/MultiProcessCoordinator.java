package androidx.datastore.core;

import U7.a;
import U7.p;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlin.text.N;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.j;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class MultiProcessCoordinator implements u {
    public static final z Companion;
    public final m a;
    public final File b;
    public final h c;
    public final String d;
    public final String e;
    public final String f;
    public final b g;
    public final l h;
    public final l i;
    public static final String j;
    public static final long k;
    public static final long l;

    static {
        MultiProcessCoordinator.Companion = new z(null);
        MultiProcessCoordinator.j = "Resource deadlock would occur";
        MultiProcessCoordinator.k = 10L;
        MultiProcessCoordinator.l = 60000L;
    }

    public MultiProcessCoordinator(m m0, File file0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(file0, "file");
        super();
        this.a = m0;
        this.b = file0;
        this.c = B.Companion.observe(file0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = MutexKt.Mutex$default(false, 1, null);
        this.h = n.lazy(new a() {
            {
                MultiProcessCoordinator.this = multiProcessCoordinator0;
                super(0);
            }

            public final File invoke() {
                String s = MultiProcessCoordinator.access$getLOCK_SUFFIX$p(MultiProcessCoordinator.this);
                File file0 = MultiProcessCoordinator.access$fileWithSuffix(MultiProcessCoordinator.this, s);
                MultiProcessCoordinator.access$createIfNotExists(MultiProcessCoordinator.this, file0);
                return file0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.i = n.lazy(new a() {
            {
                MultiProcessCoordinator.this = multiProcessCoordinator0;
                super(0);
            }

            public final G invoke() {
                G.Factory.loadLib();
                androidx.datastore.core.MultiProcessCoordinator.lazySharedCounter.1.1 multiProcessCoordinator$lazySharedCounter$1$10 = new a() {
                    {
                        MultiProcessCoordinator.this = multiProcessCoordinator0;
                        super(0);
                    }

                    public final File invoke() {
                        String s = MultiProcessCoordinator.access$getVERSION_SUFFIX$p(MultiProcessCoordinator.this);
                        File file0 = MultiProcessCoordinator.access$fileWithSuffix(MultiProcessCoordinator.this, s);
                        MultiProcessCoordinator.access$createIfNotExists(MultiProcessCoordinator.this, file0);
                        return file0;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                return G.Factory.create$datastore_core_release(multiProcessCoordinator$lazySharedCounter$1$10);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public static final void access$createIfNotExists(MultiProcessCoordinator multiProcessCoordinator0, File file0) {
        multiProcessCoordinator0.getClass();
        File file1 = file0.getCanonicalFile().getParentFile();
        if(file1 != null) {
            file1.mkdirs();
            if(!file1.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file0);
            }
        }
        if(!file0.exists()) {
            file0.createNewFile();
        }
    }

    public static final File access$fileWithSuffix(MultiProcessCoordinator multiProcessCoordinator0, String s) {
        multiProcessCoordinator0.getClass();
        return new File(multiProcessCoordinator0.b.getAbsolutePath() + s);
    }

    public static final String access$getLOCK_SUFFIX$p(MultiProcessCoordinator multiProcessCoordinator0) {
        return multiProcessCoordinator0.d;
    }

    public static final G access$getSharedCounter(MultiProcessCoordinator multiProcessCoordinator0) {
        return (G)multiProcessCoordinator0.i.getValue();
    }

    public static final String access$getVERSION_SUFFIX$p(MultiProcessCoordinator multiProcessCoordinator0) {
        return multiProcessCoordinator0.e;
    }

    @Override  // androidx.datastore.core.u
    public h getUpdateNotifications() {
        return this.c;
    }

    @Override  // androidx.datastore.core.u
    public Object getVersion(d d0) {
        l l0 = this.i;
        if(l0.isInitialized()) {
            return O7.a.boxInt(((G)l0.getValue()).getValue());
        }
        androidx.datastore.core.MultiProcessCoordinator.getVersion..inlined.withLazyCounter.1 multiProcessCoordinator$getVersion$$inlined$withLazyCounter$10 = new p(null) {
            int label;

            {
                MultiProcessCoordinator.this = multiProcessCoordinator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.datastore.core.MultiProcessCoordinator.getVersion..inlined.withLazyCounter.1(MultiProcessCoordinator.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.datastore.core.MultiProcessCoordinator.getVersion..inlined.withLazyCounter.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return O7.a.boxInt(MultiProcessCoordinator.access$getSharedCounter(MultiProcessCoordinator.this).getValue());
            }
        };
        return j.withContext(this.a, multiProcessCoordinator$getVersion$$inlined$withLazyCounter$10, d0);
    }

    @Override  // androidx.datastore.core.u
    public Object incrementAndGetVersion(d d0) {
        l l0 = this.i;
        if(l0.isInitialized()) {
            return O7.a.boxInt(((G)l0.getValue()).incrementAndGetValue());
        }
        androidx.datastore.core.MultiProcessCoordinator.incrementAndGetVersion..inlined.withLazyCounter.1 multiProcessCoordinator$incrementAndGetVersion$$inlined$withLazyCounter$10 = new p(null) {
            int label;

            {
                MultiProcessCoordinator.this = multiProcessCoordinator0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.datastore.core.MultiProcessCoordinator.incrementAndGetVersion..inlined.withLazyCounter.1(MultiProcessCoordinator.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.datastore.core.MultiProcessCoordinator.incrementAndGetVersion..inlined.withLazyCounter.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return O7.a.boxInt(MultiProcessCoordinator.access$getSharedCounter(MultiProcessCoordinator.this).incrementAndGetValue());
            }
        };
        return j.withContext(this.a, multiProcessCoordinator$incrementAndGetVersion$$inlined$withLazyCounter$10, d0);
    }

    @Override  // androidx.datastore.core.u
    public Object lock(U7.l l0, d d0) {
        Object object3;
        FileLock fileLock1;
        b b3;
        Closeable closeable1;
        U7.l l2;
        FileLock fileLock0;
        Throwable throwable2;
        Closeable closeable0;
        b b2;
        Object object2;
        FileOutputStream fileOutputStream0;
        b b0;
        androidx.datastore.core.MultiProcessCoordinator.lock.1 multiProcessCoordinator$lock$10;
        if(d0 instanceof androidx.datastore.core.MultiProcessCoordinator.lock.1) {
            multiProcessCoordinator$lock$10 = (androidx.datastore.core.MultiProcessCoordinator.lock.1)d0;
            int v = multiProcessCoordinator$lock$10.label;
            if((v & 0x80000000) == 0) {
                multiProcessCoordinator$lock$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        MultiProcessCoordinator.this = multiProcessCoordinator0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MultiProcessCoordinator.this.lock(null, this);
                    }
                };
            }
            else {
                multiProcessCoordinator$lock$10.label = v ^ 0x80000000;
            }
        }
        else {
            multiProcessCoordinator$lock$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    MultiProcessCoordinator.this = multiProcessCoordinator0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MultiProcessCoordinator.this.lock(null, this);
                }
            };
        }
        Object object0 = multiProcessCoordinator$lock$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(multiProcessCoordinator$lock$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                multiProcessCoordinator$lock$10.L$0 = this;
                multiProcessCoordinator$lock$10.L$1 = l0;
                b0 = this.g;
                multiProcessCoordinator$lock$10.L$2 = b0;
                multiProcessCoordinator$lock$10.label = 1;
                if(b0.lock(null, multiProcessCoordinator$lock$10) == object1) {
                    return object1;
                }
                try {
                    fileOutputStream0 = new FileOutputStream(((File)this.h.getValue()));
                    goto label_30;
                }
                catch(Throwable throwable0) {
                    b0.unlock(null);
                    throw throwable0;
                }
            }
            case 1: {
                b b1 = (b)multiProcessCoordinator$lock$10.L$2;
                U7.l l1 = (U7.l)multiProcessCoordinator$lock$10.L$1;
                MultiProcessCoordinator multiProcessCoordinator0 = (MultiProcessCoordinator)multiProcessCoordinator$lock$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                l0 = l1;
                try {
                    fileOutputStream0 = new FileOutputStream(((File)multiProcessCoordinator0.h.getValue()));
                }
                catch(Throwable throwable0) {
                    b0.unlock(null);
                    throw throwable0;
                }
                try {
                label_30:
                    multiProcessCoordinator$lock$10.L$0 = l0;
                    multiProcessCoordinator$lock$10.L$1 = b0;
                    multiProcessCoordinator$lock$10.L$2 = fileOutputStream0;
                    multiProcessCoordinator$lock$10.label = 2;
                    object2 = z.access$getExclusiveFileLockWithRetryIfDeadlock(MultiProcessCoordinator.Companion, fileOutputStream0, multiProcessCoordinator$lock$10);
                }
                catch(Throwable throwable1) {
                    b2 = b0;
                    closeable0 = fileOutputStream0;
                    throwable2 = throwable1;
                    fileLock0 = null;
                    goto label_85;
                }
                if(object2 == object1) {
                    return object1;
                }
                try {
                    l2 = l0;
                    closeable1 = fileOutputStream0;
                    b3 = b0;
                    fileLock1 = (FileLock)object2;
                    goto label_60;
                }
                catch(Throwable throwable2) {
                    closeable0 = closeable1;
                    b2 = b3;
                    fileLock0 = null;
                    goto label_85;
                }
            }
            case 2: {
                closeable1 = (Closeable)multiProcessCoordinator$lock$10.L$2;
                b3 = (b)multiProcessCoordinator$lock$10.L$1;
                l2 = (U7.l)multiProcessCoordinator$lock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    fileLock1 = (FileLock)object0;
                }
                catch(Throwable throwable2) {
                    closeable0 = closeable1;
                    b2 = b3;
                    fileLock0 = null;
                    goto label_85;
                }
                try {
                label_60:
                    multiProcessCoordinator$lock$10.L$0 = b3;
                    multiProcessCoordinator$lock$10.L$1 = closeable1;
                    multiProcessCoordinator$lock$10.L$2 = fileLock1;
                    multiProcessCoordinator$lock$10.label = 3;
                    object3 = l2.invoke(multiProcessCoordinator$lock$10);
                }
                catch(Throwable throwable3) {
                    closeable0 = closeable1;
                    fileLock0 = fileLock1;
                    throwable2 = throwable3;
                    b2 = b3;
                    goto label_85;
                }
                if(object3 == object1) {
                    return object1;
                }
                closeable0 = closeable1;
                fileLock0 = fileLock1;
                object0 = object3;
                b2 = b3;
                goto label_88;
            }
            case 3: {
                fileLock0 = (FileLock)multiProcessCoordinator$lock$10.L$2;
                closeable0 = (Closeable)multiProcessCoordinator$lock$10.L$1;
                b2 = (b)multiProcessCoordinator$lock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_88;
                }
                catch(Throwable throwable2) {
                }
                try {
                label_85:
                    if(fileLock0 != null) {
                        fileLock0.release();
                    }
                    throw throwable2;
                label_88:
                    if(fileLock0 != null) {
                        fileLock0.release();
                    }
                    goto label_99;
                }
                catch(Throwable throwable4) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            b0 = b2;
            throw throwable4;
        }
        catch(Throwable throwable5) {
            try {
                c.closeFinally(closeable0, throwable4);
                throw throwable5;
            }
            catch(Throwable throwable0) {
            }
        }
        b0.unlock(null);
        throw throwable0;
        try {
        label_99:
            c.closeFinally(closeable0, null);
        }
        catch(Throwable throwable0) {
            b0 = b2;
            b0.unlock(null);
            throw throwable0;
        }
        b2.unlock(null);
        return object0;
    }

    @Override  // androidx.datastore.core.u
    public Object tryLock(p p0, d d0) {
        Closeable closeable0;
        FileLock fileLock1;
        FileLock fileLock0;
        FileInputStream fileInputStream0;
        boolean z2;
        b b1;
        androidx.datastore.core.MultiProcessCoordinator.tryLock.1 multiProcessCoordinator$tryLock$10;
        if(d0 instanceof androidx.datastore.core.MultiProcessCoordinator.tryLock.1) {
            multiProcessCoordinator$tryLock$10 = (androidx.datastore.core.MultiProcessCoordinator.tryLock.1)d0;
            int v = multiProcessCoordinator$tryLock$10.label;
            if((v & 0x80000000) == 0) {
                multiProcessCoordinator$tryLock$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        MultiProcessCoordinator.this = multiProcessCoordinator0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MultiProcessCoordinator.this.tryLock(null, this);
                    }
                };
            }
            else {
                multiProcessCoordinator$tryLock$10.label = v ^ 0x80000000;
            }
        }
        else {
            multiProcessCoordinator$tryLock$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                int label;
                Object result;

                {
                    MultiProcessCoordinator.this = multiProcessCoordinator0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MultiProcessCoordinator.this.tryLock(null, this);
                }
            };
        }
        Object object0 = multiProcessCoordinator$tryLock$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(multiProcessCoordinator$tryLock$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = this.g;
                boolean z1 = b0.tryLock(null);
                try {
                    if(!z1) {
                        multiProcessCoordinator$tryLock$10.L$0 = b0;
                        multiProcessCoordinator$tryLock$10.Z$0 = false;
                        multiProcessCoordinator$tryLock$10.label = 1;
                        object0 = p0.invoke(O7.a.boxBoolean(false), multiProcessCoordinator$tryLock$10);
                        if(object0 == object1) {
                            return object1;
                        }
                        b1 = b0;
                        z2 = false;
                        goto label_74;
                    }
                    fileInputStream0 = new FileInputStream(((File)this.h.getValue()));
                }
                catch(Throwable throwable0) {
                    b1 = b0;
                    z2 = z1;
                    goto label_96;
                }
                try {
                    try {
                        fileLock0 = fileInputStream0.getChannel().tryLock(0L, 0x7FFFFFFFFFFFFFFFL, true);
                    }
                    catch(IOException iOException0) {
                        String s = iOException0.getMessage();
                        if(s == null || !N.startsWith$default(s, this.f, false, 2, null)) {
                            String s1 = iOException0.getMessage();
                            if(s1 == null || !N.startsWith$default(s1, MultiProcessCoordinator.j, false, 2, null)) {
                                throw iOException0;
                            }
                        }
                        fileLock0 = null;
                    }
                }
                catch(Throwable throwable1) {
                    b1 = b0;
                    fileLock1 = null;
                    z2 = true;
                    closeable0 = fileInputStream0;
                    goto label_84;
                }
                if(fileLock0 == null) {
                    z = false;
                }
                try {
                    multiProcessCoordinator$tryLock$10.L$0 = b0;
                    multiProcessCoordinator$tryLock$10.L$1 = fileInputStream0;
                    multiProcessCoordinator$tryLock$10.L$2 = fileLock0;
                    multiProcessCoordinator$tryLock$10.Z$0 = true;
                    multiProcessCoordinator$tryLock$10.label = 2;
                    object0 = p0.invoke(O7.a.boxBoolean(z), multiProcessCoordinator$tryLock$10);
                }
                catch(Throwable throwable1) {
                    b1 = b0;
                    z2 = true;
                    closeable0 = fileInputStream0;
                    fileLock1 = fileLock0;
                    goto label_84;
                }
                if(object0 == object1) {
                    return object1;
                }
                b1 = b0;
                z2 = true;
                closeable0 = fileInputStream0;
                fileLock1 = fileLock0;
                goto label_87;
            }
            case 1: {
                z2 = multiProcessCoordinator$tryLock$10.Z$0;
                b1 = (b)multiProcessCoordinator$tryLock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                }
                catch(Throwable throwable0) {
                    goto label_96;
                }
            label_74:
                if(z2) {
                    b1.unlock(null);
                }
                return object0;
            }
            case 2: {
                z2 = multiProcessCoordinator$tryLock$10.Z$0;
                fileLock1 = (FileLock)multiProcessCoordinator$tryLock$10.L$2;
                closeable0 = (Closeable)multiProcessCoordinator$tryLock$10.L$1;
                b1 = (b)multiProcessCoordinator$tryLock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_87;
                }
                catch(Throwable throwable1) {
                }
                try {
                label_84:
                    if(fileLock1 != null) {
                        fileLock1.release();
                    }
                    throw throwable1;
                label_87:
                    if(fileLock1 != null) {
                        fileLock1.release();
                    }
                    goto label_93;
                }
                catch(Throwable throwable2) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            c.closeFinally(closeable0, throwable2);
            throw throwable2;
        label_93:
            c.closeFinally(closeable0, null);
            goto label_99;
        }
        catch(Throwable throwable0) {
        }
    label_96:
        if(z2) {
            b1.unlock(null);
        }
        throw throwable0;
    label_99:
        if(z2) {
            b1.unlock(null);
        }
        return object0;
    }
}

