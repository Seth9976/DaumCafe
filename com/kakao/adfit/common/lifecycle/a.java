package com.kakao.adfit.common.lifecycle;

import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.y;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.v;
import kotlin.jvm.internal.A;

public abstract class a {
    public abstract class com.kakao.adfit.common.lifecycle.a.a {
        public static final int[] a;

        static {
            int[] arr_v = new int[Lifecycle.Event.values().length];
            try {
                arr_v[Lifecycle.Event.ON_START.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.kakao.adfit.common.lifecycle.a.a.a = arr_v;
        }
    }

    public static final k a(y y0, v v0) {
        A.checkNotNullParameter(y0, "<this>");
        A.checkNotNullParameter(v0, "observer");
        k k0 = new AdFitLifecycleObserver(y0, v0);
        if(((AdFitLifecycleObserver)k0).c()) {
            k0 = null;
        }
        return k0 == null ? k.a.a() : k0;
    }
}

