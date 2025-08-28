package androidx.compose.runtime;

import O7.f;
import U7.l;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class Latch {
    public static final int $stable = 8;
    public final Object a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;

    public Latch() {
        super();
        this.a = new Object();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = true;
    }

    public final Object await(d d0) {
        if(this.isOpen()) {
            return L.INSTANCE;
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            this.b.add(s0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        s0.invokeOnCancellation(new l(s0) {
            final r $co;

            {
                Latch.this = latch0;
                this.$co = r0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                Object object0 = Latch.this.a;
                __monitor_enter(object0);
                try {
                    Latch.this.b.remove(this.$co);
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object0);
                    throw throwable1;
                }
                __monitor_exit(object0);
            }
        });
        Object object1 = s0.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public final void closeLatch() {
        __monitor_enter(this.a);
        this.d = false;
        __monitor_exit(this.a);
    }

    public final boolean isOpen() {
        __monitor_enter(this.a);
        __monitor_exit(this.a);
        return this.d;
    }

    public final void openLatch() {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(!this.isOpen()) {
                ArrayList arrayList0 = this.b;
                this.b = this.c;
                this.c = arrayList0;
                this.d = true;
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((d)arrayList0.get(v1)).resumeWith(L.INSTANCE);
                }
                arrayList0.clear();
                goto label_18;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(object0);
        throw throwable0;
    label_18:
        __monitor_exit(object0);
        return;
    label_20:
        __monitor_exit(object0);
    }

    public final Object withClosed(U7.a a0) {
        Object object0;
        this.closeLatch();
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            this.openLatch();
            throw throwable0;
        }
        this.openLatch();
        return object0;
    }
}

