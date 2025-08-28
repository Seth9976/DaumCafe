package androidx.glance.session;

import U7.p;
import kotlin.coroutines.d;

public interface f {
    static String access$getKeyParam$jd(f f0) {
        return f0.super.getKeyParam();
    }

    default String getKeyParam() {
        return "KEY";
    }

    Object runWithLock(p arg1, d arg2);
}

