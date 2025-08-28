package androidx.datastore.core;

import b1.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class FileWriteScope extends q implements P {
    public FileWriteScope(File file0, E e0) {
        A.checkNotNullParameter(file0, "file");
        A.checkNotNullParameter(e0, "serializer");
        super(file0, e0);
    }

    @Override  // androidx.datastore.core.P
    public Object writeData(Object object0, d d0) {
        FileOutputStream fileOutputStream1;
        Closeable closeable0;
        androidx.datastore.core.FileWriteScope.writeData.1 fileWriteScope$writeData$10;
        if(d0 instanceof androidx.datastore.core.FileWriteScope.writeData.1) {
            fileWriteScope$writeData$10 = (androidx.datastore.core.FileWriteScope.writeData.1)d0;
            int v = fileWriteScope$writeData$10.label;
            if((v & 0x80000000) == 0) {
                fileWriteScope$writeData$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FileWriteScope.this = fileWriteScope0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FileWriteScope.this.writeData(null, this);
                    }
                };
            }
            else {
                fileWriteScope$writeData$10.label = v ^ 0x80000000;
            }
        }
        else {
            fileWriteScope$writeData$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FileWriteScope.this = fileWriteScope0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FileWriteScope.this.writeData(null, this);
                }
            };
        }
        Object object1 = fileWriteScope$writeData$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(fileWriteScope$writeData$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(this.c.get()) {
                    throw new IllegalStateException("This scope has already been closed.");
                }
                FileOutputStream fileOutputStream0 = new FileOutputStream(this.a);
                try {
                    L l0 = new L(fileOutputStream0);
                    fileWriteScope$writeData$10.L$0 = fileOutputStream0;
                    fileWriteScope$writeData$10.L$1 = fileOutputStream0;
                    fileWriteScope$writeData$10.label = 1;
                    if(((w)this.b).writeTo(object0, l0, fileWriteScope$writeData$10) == object2) {
                        return object2;
                    }
                }
                catch(Throwable throwable0) {
                    closeable0 = fileOutputStream0;
                    break;
                }
                fileOutputStream1 = fileOutputStream0;
                closeable0 = fileOutputStream1;
                goto label_33;
            }
            case 1: {
                fileOutputStream1 = (FileOutputStream)fileWriteScope$writeData$10.L$1;
                closeable0 = (Closeable)fileWriteScope$writeData$10.L$0;
                try {
                    r.throwOnFailure(object1);
                label_33:
                    fileOutputStream1.getFD().sync();
                    goto label_40;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            c.closeFinally(closeable0, throwable0);
            throw throwable1;
        }
    label_40:
        c.closeFinally(closeable0, null);
        return kotlin.L.INSTANCE;
    }
}

