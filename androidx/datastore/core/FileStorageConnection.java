package androidx.datastore.core;

import U7.a;
import U7.p;
import U7.q;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class FileStorageConnection implements J {
    public final File a;
    public final E b;
    public final u c;
    public final a d;
    public final AtomicBoolean e;
    public final b f;

    public FileStorageConnection(File file0, E e0, u u0, a a0) {
        A.checkNotNullParameter(file0, "file");
        A.checkNotNullParameter(e0, "serializer");
        A.checkNotNullParameter(u0, "coordinator");
        A.checkNotNullParameter(a0, "onClose");
        super();
        this.a = file0;
        this.b = e0;
        this.c = u0;
        this.d = a0;
        this.e = new AtomicBoolean(false);
        this.f = MutexKt.Mutex$default(false, 1, null);
    }

    @Override  // androidx.datastore.core.J
    public void close() {
        this.e.set(true);
        this.d.invoke();
    }

    @Override  // androidx.datastore.core.J
    public u getCoordinator() {
        return this.c;
    }

    @Override  // androidx.datastore.core.J
    public Object readScope(q q0, d d0) {
        Throwable throwable3;
        androidx.datastore.core.d d1;
        Object object2;
        boolean z1;
        Throwable throwable1;
        FileStorageConnection fileStorageConnection0;
        androidx.datastore.core.q q1;
        androidx.datastore.core.FileStorageConnection.readScope.1 fileStorageConnection$readScope$10;
        if(d0 instanceof androidx.datastore.core.FileStorageConnection.readScope.1) {
            fileStorageConnection$readScope$10 = (androidx.datastore.core.FileStorageConnection.readScope.1)d0;
            int v = fileStorageConnection$readScope$10.label;
            if((v & 0x80000000) == 0) {
                fileStorageConnection$readScope$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        FileStorageConnection.this = fileStorageConnection0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FileStorageConnection.this.readScope(null, this);
                    }
                };
            }
            else {
                fileStorageConnection$readScope$10.label = v ^ 0x80000000;
            }
        }
        else {
            fileStorageConnection$readScope$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                boolean Z$0;
                int label;
                Object result;

                {
                    FileStorageConnection.this = fileStorageConnection0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FileStorageConnection.this.readScope(null, this);
                }
            };
        }
        Object object0 = fileStorageConnection$readScope$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(fileStorageConnection$readScope$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.e.get()) {
                    throw new IllegalStateException("StorageConnection has already been disposed.");
                }
                boolean z = kotlinx.coroutines.sync.a.tryLock$default(this.f, null, 1, null);
                try {
                    q1 = new androidx.datastore.core.q(this.a, this.b);
                }
                catch(Throwable throwable0) {
                    fileStorageConnection0 = this;
                    throwable1 = throwable0;
                    z1 = z;
                    goto label_64;
                }
                try {
                    fileStorageConnection$readScope$10.L$0 = this;
                    fileStorageConnection$readScope$10.L$1 = q1;
                    fileStorageConnection$readScope$10.Z$0 = z;
                    fileStorageConnection$readScope$10.label = 1;
                    object2 = q0.invoke(q1, O7.a.boxBoolean(z), fileStorageConnection$readScope$10);
                }
                catch(Throwable throwable2) {
                    fileStorageConnection0 = this;
                    d1 = q1;
                    throwable3 = throwable2;
                    z1 = z;
                    goto label_49;
                }
                if(object2 == object1) {
                    return object1;
                }
                fileStorageConnection0 = this;
                d1 = q1;
                object0 = object2;
                z1 = z;
                break;
            }
            case 1: {
                z1 = fileStorageConnection$readScope$10.Z$0;
                d1 = (androidx.datastore.core.d)fileStorageConnection$readScope$10.L$1;
                fileStorageConnection0 = (FileStorageConnection)fileStorageConnection$readScope$10.L$0;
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
                kotlinx.coroutines.sync.a.unlock$default(fileStorageConnection0.f, null, 1, null);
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
            kotlinx.coroutines.sync.a.unlock$default(fileStorageConnection0.f, null, 1, null);
        }
        throw throwable1;
    }

    @Override  // androidx.datastore.core.J
    public Object writeScope(p p0, d d0) {
        FileStorageConnection fileStorageConnection1;
        androidx.datastore.core.d d1;
        Throwable throwable2;
        File file3;
        FileWriteScope fileWriteScope0;
        File file2;
        b b1;
        FileStorageConnection fileStorageConnection0;
        androidx.datastore.core.FileStorageConnection.writeScope.1 fileStorageConnection$writeScope$10;
        if(d0 instanceof androidx.datastore.core.FileStorageConnection.writeScope.1) {
            fileStorageConnection$writeScope$10 = (androidx.datastore.core.FileStorageConnection.writeScope.1)d0;
            int v = fileStorageConnection$writeScope$10.label;
            if((v & 0x80000000) == 0) {
                fileStorageConnection$writeScope$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        FileStorageConnection.this = fileStorageConnection0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FileStorageConnection.this.writeScope(null, this);
                    }
                };
            }
            else {
                fileStorageConnection$writeScope$10.label = v ^ 0x80000000;
            }
        }
        else {
            fileStorageConnection$writeScope$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    FileStorageConnection.this = fileStorageConnection0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FileStorageConnection.this.writeScope(null, this);
                }
            };
        }
        Object object0 = fileStorageConnection$writeScope$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(fileStorageConnection$writeScope$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!this.e.get()) {
                    File file0 = this.a;
                    File file1 = file0.getCanonicalFile().getParentFile();
                    if(file1 != null) {
                        file1.mkdirs();
                        if(!file1.isDirectory()) {
                            throw new IOException("Unable to create parent directories of " + file0);
                        }
                    }
                    fileStorageConnection$writeScope$10.L$0 = this;
                    fileStorageConnection$writeScope$10.L$1 = p0;
                    b b0 = this.f;
                    fileStorageConnection$writeScope$10.L$2 = b0;
                    fileStorageConnection$writeScope$10.label = 1;
                    if(b0.lock(null, fileStorageConnection$writeScope$10) == object1) {
                        return object1;
                    }
                    try {
                        fileStorageConnection0 = this;
                        b1 = b0;
                        file2 = new File(fileStorageConnection0.a.getAbsolutePath() + ".tmp");
                        fileWriteScope0 = new FileWriteScope(file2, fileStorageConnection0.b);
                        goto label_44;
                    }
                    catch(Throwable throwable0) {
                        b1.unlock(null);
                        throw throwable0;
                    }
                }
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            case 1: {
                b b2 = (b)fileStorageConnection$writeScope$10.L$2;
                p p1 = (p)fileStorageConnection$writeScope$10.L$1;
                fileStorageConnection0 = (FileStorageConnection)fileStorageConnection$writeScope$10.L$0;
                r.throwOnFailure(object0);
                b1 = b2;
                p0 = p1;
                try {
                    file2 = new File(fileStorageConnection0.a.getAbsolutePath() + ".tmp");
                    try {
                        fileWriteScope0 = new FileWriteScope(file2, fileStorageConnection0.b);
                        goto label_44;
                    }
                    catch(IOException iOException0) {
                    }
                }
                catch(Throwable throwable0) {
                    b1.unlock(null);
                    throw throwable0;
                }
                goto label_83;
                try {
                label_44:
                    fileStorageConnection$writeScope$10.L$0 = fileStorageConnection0;
                    fileStorageConnection$writeScope$10.L$1 = b1;
                    fileStorageConnection$writeScope$10.L$2 = file2;
                    fileStorageConnection$writeScope$10.L$3 = fileWriteScope0;
                    fileStorageConnection$writeScope$10.label = 2;
                    if(p0.invoke(fileWriteScope0, fileStorageConnection$writeScope$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable1) {
                    file3 = file2;
                    throwable2 = throwable1;
                    d1 = fileWriteScope0;
                    goto label_68;
                }
                file3 = file2;
                fileStorageConnection1 = fileStorageConnection0;
                d1 = fileWriteScope0;
                break;
            }
            case 2: {
                d1 = (androidx.datastore.core.d)fileStorageConnection$writeScope$10.L$3;
                file3 = (File)fileStorageConnection$writeScope$10.L$2;
                b1 = (b)fileStorageConnection$writeScope$10.L$1;
                fileStorageConnection1 = (FileStorageConnection)fileStorageConnection$writeScope$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable2) {
                }
                try {
                label_68:
                    d1.close();
                    throw throwable2;
                }
                catch(Throwable throwable3) {
                    try {
                        g.addSuppressed(throwable2, throwable3);
                        throw throwable2;
                    }
                    catch(IOException iOException0) {
                        goto label_82;
                    }
                    catch(Throwable throwable0) {
                        b1.unlock(null);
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
            if(file3.exists() && !androidx.datastore.core.p.atomicMoveTo(file3, fileStorageConnection1.a)) {
                throw new IOException("Unable to rename " + file3 + " to " + fileStorageConnection1.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
            }
        }
        catch(IOException iOException0) {
        label_82:
            file2 = file3;
            try {
            label_83:
                if(file2.exists()) {
                    file2.delete();
                }
                throw iOException0;
            }
            catch(Throwable throwable0) {
                b1.unlock(null);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            b1.unlock(null);
            throw throwable0;
        }
        b1.unlock(null);
        return L.INSTANCE;
    }
}

