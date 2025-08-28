package kotlinx.coroutines.rx2;

import com.kakao.keditor.widget.extention.a;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.L;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.r;
import v7.M;

public final class l extends L implements e0 {
    public final M b;

    public l(M m0) {
        super();
        this.b = m0;
    }

    @Override  // kotlinx.coroutines.e0
    @f
    public Object delay(long v, d d0) {
        return d0.delay(this, v, d0);
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        this.b.scheduleDirect(runnable0);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof l && ((l)object0).b == this.b;
    }

    public final M getScheduler() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this.b);
    }

    @Override  // kotlinx.coroutines.e0
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        return new k(this.b.scheduleDirect(runnable0, v, TimeUnit.MILLISECONDS));
    }

    @Override  // kotlinx.coroutines.e0
    public void scheduleResumeAfterDelay(long v, r r0) {
        a a0 = new a(9, r0, this);
        RxAwaitKt.disposeOnCancellation(r0, this.b.scheduleDirect(a0, v, TimeUnit.MILLISECONDS));
    }

    @Override  // kotlinx.coroutines.L
    public String toString() {
        return this.b.toString();
    }
}

