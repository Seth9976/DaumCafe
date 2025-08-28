package net.daum.android.cafe.feature.login.domain.repository;

import U7.p;
import Yb.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;

public abstract class LoginRepositoryKt {
    public static final Object observeState(a a0, U7.a a1, d d0) {
        Object object0 = j.collect(j.onEach(((DaumLoginRepositoryImpl)a0).getLoginStateChangedFlow(), new p(a1, null) {
            final U7.a $doRefresh;
            int label;

            {
                this.$doRefresh = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.feature.login.domain.repository.LoginRepositoryKt.observeState.2(this.$doRefresh, d0);
            }

            public final Object invoke(c c0, d d0) {
                return ((net.daum.android.cafe.feature.login.domain.repository.LoginRepositoryKt.observeState.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                this.$doRefresh.invoke();
                return L.INSTANCE;
            }
        }), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

