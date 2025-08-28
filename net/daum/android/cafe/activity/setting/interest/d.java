package net.daum.android.cafe.activity.setting.interest;

import U7.l;
import U7.p;
import androidx.fragment.app.J;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

public final class d implements CafeFlow {
    public static final int $stable;
    public static final InterestArticleEventBus.Companion Companion;
    public final r a;

    static {
        d.Companion = new InterestArticleEventBus.Companion(null);
        d.$stable = 8;
    }

    public d() {
        super();
        this.a = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(r r0, Object object0, kotlin.coroutines.d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, kotlin.coroutines.d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    public final r getEvents() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    public static final void launchWithLifecycle(d d0, J j0, l l0) {
        d.Companion.launchWithLifecycle(d0, j0, l0);
    }

    public final void produceEvent(c c0) {
        A.checkNotNullParameter(c0, "event");
        this.tryEmit(this.a, c0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, p p0, kotlin.coroutines.d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

