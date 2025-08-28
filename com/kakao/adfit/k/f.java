package com.kakao.adfit.k;

import androidx.compose.animation.j0;
import com.kakao.adfit.i.h;
import com.kakao.adfit.i.i;
import com.kakao.adfit.i.o;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class f {
    private final g a;

    public f(g g0) {
        A.checkNotNullParameter(g0, "stackTraceFactory");
        super();
        this.a = g0;
    }

    private final h a(Throwable throwable0, i i0, Thread thread0) {
        Package package0 = throwable0.getClass().getPackage();
        String s = throwable0.getClass().getName();
        h h0 = new h(null, null, null, null, null, null, 0x3F, null);
        String s1 = throwable0.getMessage();
        if(package0 != null) {
            StringBuilder stringBuilder0 = j0.t(s, "fullClassName");
            stringBuilder0.append(package0.getName());
            stringBuilder0.append('.');
            s = N.replace$default(s, stringBuilder0.toString(), "", false, 4, null);
        }
        String s2 = package0 == null ? null : package0.getName();
        StackTraceElement[] arr_stackTraceElement = throwable0.getStackTrace();
        o o0 = new o(this.a.a(arr_stackTraceElement));
        if(thread0 != null) {
            h0.a(thread0.getId());
        }
        h0.a(o0);
        h0.b(s);
        h0.a(i0);
        h0.a(s2);
        h0.c(s1);
        return h0;
    }

    private final List a(Deque deque0) {
        return new ArrayList(deque0);
    }

    public final Deque a(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        Deque deque0 = new ArrayDeque();
        HashSet hashSet0 = new HashSet();
        while(throwable0 != null && hashSet0.add(throwable0)) {
            ((ArrayDeque)deque0).addFirst(this.a(throwable0, null, Thread.currentThread()));
            throwable0 = throwable0.getCause();
        }
        return deque0;
    }

    public final List b(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        return this.a(this.a(throwable0));
    }
}

