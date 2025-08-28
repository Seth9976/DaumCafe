package net.daum.android.cafe.v5.presentation.base;

import U7.p;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.C;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.l;

public final class CafeStateStore implements CafeFlow {
    public static final int $stable;
    public static final u Companion;
    public final k a;
    public final k b;
    public final r c;
    public final r d;
    public s e;
    public static final A0 f;

    static {
        CafeStateStore.Companion = new u(null);
        CafeStateStore.$stable = 8;
        ExecutorService executorService0 = Executors.newCachedThreadPool();
        A.checkNotNullExpressionValue(executorService0, "newCachedThreadPool(...)");
        CafeStateStore.f = C0.from(executorService0);
    }

    public CafeStateStore(s s0, V v0) {
        A.checkNotNullParameter(s0, "initialState");
        A.checkNotNullParameter(v0, "scope");
        super();
        this.a = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
        this.b = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
        this.c = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        r r0 = CafeFlow.Companion.sharedFlow(1, 0x3F, BufferOverflow.SUSPEND);
        this.tryEmit(r0, s0);
        this.d = r0;
        this.e = s0;
        CafeStateStore.setup.1 cafeStateStore$setup$10 = new CafeStateStore.setup.1(this, null);
        l.launch$default(v0, CafeStateStore.f, null, cafeStateStore$setup$10, 2, null);
    }

    public static final k access$getSetStateChannel$p(CafeStateStore cafeStateStore0) {
        return cafeStateStore0.a;
    }

    public static final k access$getWithStateChannel$p(CafeStateStore cafeStateStore0) {
        return cafeStateStore0.b;
    }

    public final Object awaitState(d d0) {
        kotlinx.coroutines.A a0 = C.CompletableDeferred$default(null, 1, null);
        this.withState(new U7.l() {
            {
                super(1, object0, kotlinx.coroutines.A.class, "complete", "complete(Ljava/lang/Object;)Z", 8);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((s)object0));
                return L.INSTANCE;
            }

            public final void invoke(s s0) {
                A.checkNotNullParameter(s0, "p0");
                ((B)(((kotlinx.coroutines.A)this.receiver))).complete(s0);
            }
        });
        return ((B)a0).await(d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    public final r getEventFlow$app_prodRelease() {
        return this.c;
    }

    public final s getState$app_prodRelease() {
        return this.e;
    }

    public final r getStateFlow$app_prodRelease() {
        return this.d;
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

    public final void setEvent(g g0) {
        A.checkNotNullParameter(g0, "event");
        this.tryEmit(this.c, g0);
    }

    public final void setState(U7.l l0) {
        A.checkNotNullParameter(l0, "reducer");
        this.a.trySend-JP2dKIU(l0);
    }

    public final void setState$app_prodRelease(s s0) {
        A.checkNotNullParameter(s0, "<set-?>");
        this.e = s0;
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
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }

    public final void withState(U7.l l0) {
        A.checkNotNullParameter(l0, "action");
        this.b.trySend-JP2dKIU(l0);
    }
}

