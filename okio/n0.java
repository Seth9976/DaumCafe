package okio;

import U7.a;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.A;
import kotlin.text.e;

public abstract class n0 {
    public static final byte[] asUtf8ToByteArray(String s) {
        A.checkNotNullParameter(s, "<this>");
        byte[] arr_b = s.getBytes(e.UTF_8);
        A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
        return arr_b;
    }

    public static final ReentrantLock newLock() {
        return new ReentrantLock();
    }

    public static final String toUtf8String(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "<this>");
        return new String(arr_b, e.UTF_8);
    }

    public static final Object withLock(ReentrantLock reentrantLock0, a a0) {
        Object object0;
        A.checkNotNullParameter(reentrantLock0, "<this>");
        A.checkNotNullParameter(a0, "action");
        reentrantLock0.lock();
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return object0;
    }
}

