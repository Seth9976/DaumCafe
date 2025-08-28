package net.daum.android.cafe.activity.cafe.apply.event;

import U7.l;
import U7.p;
import androidx.fragment.app.J;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.r;

public final class ApplyEventBus.Companion {
    public ApplyEventBus.Companion(s s0) {
        super();
    }

    public final void launchWithLifecycle(c c0, J j0, l l0) {
        A.checkNotNullParameter(c0, "eventBus");
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(l0, "action");
        r r0 = c0.getEvents();
        y y0 = j0.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new p(null) {
            final l $action;
            Object L$0;
            int label;

            {
                this.$action = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.cafe.apply.event.ApplyEventBus.Companion.launchWithLifecycle.1(this.$action, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((b)object0), ((d)object1));
            }

            public final Object invoke(b b0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.apply.event.ApplyEventBus.Companion.launchWithLifecycle.1)this.create(b0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                b b0 = (b)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                this.$action.invoke(b0);
                return L.INSTANCE;
            }
        }, 2, null);
    }
}

