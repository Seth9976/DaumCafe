package net.daum.android.cafe.activity.setting.interest;

import U7.l;
import U7.p;
import androidx.fragment.app.J;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.r;

public final class InterestArticleEventBus.Companion {
    public InterestArticleEventBus.Companion(s s0) {
        super();
    }

    public final void launchWithLifecycle(d d0, J j0, l l0) {
        A.checkNotNullParameter(d0, "eventBus");
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(l0, "action");
        r r0 = d0.getEvents();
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
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.setting.interest.InterestArticleEventBus.Companion.launchWithLifecycle.1(this.$action, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(c c0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.setting.interest.InterestArticleEventBus.Companion.launchWithLifecycle.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                c c0 = (c)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                this.$action.invoke(c0);
                return L.INSTANCE;
            }
        }, 2, null);
    }
}

