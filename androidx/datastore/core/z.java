package androidx.datastore.core;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.DelayKt;

public final class z {
    public z(s s0) {
        super();
    }

    public static final Object access$getExclusiveFileLockWithRetryIfDeadlock(z z0, FileOutputStream fileOutputStream0, d d0) {
        long v1;
        MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1 multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10;
        z0.getClass();
        if(d0 instanceof MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1) {
            multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10 = (MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1)d0;
            int v = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.label;
            if((v & 0x80000000) == 0) {
                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10 = new MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1(z0, d0);
            }
            else {
                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.label = v ^ 0x80000000;
            }
        }
        else {
            multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10 = new MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1(z0, d0);
        }
        Object object0 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                v1 = MultiProcessCoordinator.k;
                goto label_21;
            }
            case 1: {
                v1 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.J$0;
                fileOutputStream0 = (FileOutputStream)multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                    v1 *= 2L;
                label_21:
                    if(Long.compare(v1, MultiProcessCoordinator.l) > 0) {
                        break alab1;
                    }
                    try {
                        FileLock fileLock0 = fileOutputStream0.getChannel().lock(0L, 0x7FFFFFFFFFFFFFFFL, false);
                        A.checkNotNullExpressionValue(fileLock0, "lockFileStream.getChanne…LUE, /* shared= */ false)");
                        return fileLock0;
                    }
                    catch(IOException iOException0) {
                    }
                    String s = iOException0.getMessage();
                    if(s == null || !T.contains$default(s, MultiProcessCoordinator.j, false, 2, null)) {
                        break;
                    }
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.L$0 = fileOutputStream0;
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.J$0 = v1;
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10.label = 1;
                    if(DelayKt.delay(v1, multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$10) == object1) {
                        return object1;
                    }
                }
                throw iOException0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object1 = fileOutputStream0.getChannel().lock(0L, 0x7FFFFFFFFFFFFFFFL, false);
        A.checkNotNullExpressionValue(object1, "lockFileStream.getChanne…LUE, /* shared= */ false)");
        return object1;
    }
}

