package androidx.datastore.core;

import b1.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.r;

public class q implements D {
    public final File a;
    public final E b;
    public final AtomicBoolean c;

    public q(File file0, E e0) {
        A.checkNotNullParameter(file0, "file");
        A.checkNotNullParameter(e0, "serializer");
        super();
        this.a = file0;
        this.b = e0;
        this.c = new AtomicBoolean(false);
    }

    public static Object a(q q0, d d0) {
        Closeable closeable1;
        Throwable throwable4;
        Object object3;
        Throwable throwable1;
        Closeable closeable0;
        q q1;
        Object object2;
        FileInputStream fileInputStream0;
        FileReadScope.readData.1 fileReadScope$readData$10;
        if(d0 instanceof FileReadScope.readData.1) {
            fileReadScope$readData$10 = (FileReadScope.readData.1)d0;
            int v = fileReadScope$readData$10.label;
            if((v & 0x80000000) == 0) {
                fileReadScope$readData$10 = new FileReadScope.readData.1(q0, d0);
            }
            else {
                fileReadScope$readData$10.label = v ^ 0x80000000;
            }
        }
        else {
            fileReadScope$readData$10 = new FileReadScope.readData.1(q0, d0);
        }
        Object object0 = fileReadScope$readData$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(fileReadScope$readData$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(q0.c.get()) {
                    throw new IllegalStateException("This scope has already been closed.");
                }
                try {
                    fileInputStream0 = new FileInputStream(q0.a);
                }
                catch(FileNotFoundException unused_ex) {
                    goto label_45;
                }
                try {
                    fileReadScope$readData$10.L$0 = q0;
                    fileReadScope$readData$10.L$1 = fileInputStream0;
                    fileReadScope$readData$10.label = 1;
                    object2 = ((w)q0.b).readFrom(fileInputStream0, fileReadScope$readData$10);
                }
                catch(Throwable throwable0) {
                    q1 = q0;
                    closeable0 = fileInputStream0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
                if(object2 == object1) {
                    return object1;
                }
                q1 = q0;
                closeable0 = fileInputStream0;
                object0 = object2;
                goto label_42;
            }
            case 1: {
                closeable0 = (Closeable)fileReadScope$readData$10.L$1;
                q1 = (q)fileReadScope$readData$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_42;
                }
                catch(Throwable throwable1) {
                }
                try {
                    throw throwable1;
                }
                catch(Throwable throwable2) {
                    try {
                        c.closeFinally(closeable0, throwable1);
                        throw throwable2;
                    label_42:
                        c.closeFinally(closeable0, null);
                        return object0;
                    }
                    catch(FileNotFoundException unused_ex) {
                    }
                }
                q0 = q1;
            label_45:
                boolean z = q0.a.exists();
                E e0 = q0.b;
                if(z) {
                    FileInputStream fileInputStream1 = new FileInputStream(q0.a);
                    try {
                        fileReadScope$readData$10.L$0 = fileInputStream1;
                        fileReadScope$readData$10.L$1 = null;
                        fileReadScope$readData$10.label = 2;
                        object3 = ((w)e0).readFrom(fileInputStream1, fileReadScope$readData$10);
                    }
                    catch(Throwable throwable3) {
                        throwable4 = throwable3;
                        closeable1 = fileInputStream1;
                        throw throwable4;
                    }
                    if(object3 == object1) {
                        return object1;
                    }
                    object0 = object3;
                    closeable1 = fileInputStream1;
                    goto label_72;
                }
                return ((w)e0).getDefaultValue();
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        closeable1 = (Closeable)fileReadScope$readData$10.L$0;
        try {
            r.throwOnFailure(object0);
            goto label_72;
        }
        catch(Throwable throwable4) {
        }
        try {
            throw throwable4;
        }
        catch(Throwable throwable5) {
            c.closeFinally(closeable1, throwable4);
            throw throwable5;
        }
    label_72:
        c.closeFinally(closeable1, null);
        return object0;
    }

    @Override  // androidx.datastore.core.D
    public void close() {
        this.c.set(true);
    }

    @Override  // androidx.datastore.core.D
    public Object readData(d d0) {
        return q.a(this, d0);
    }
}

