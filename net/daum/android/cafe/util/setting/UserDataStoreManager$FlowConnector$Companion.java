package net.daum.android.cafe.util.setting;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public final class UserDataStoreManager.FlowConnector.Companion {
    public UserDataStoreManager.FlowConnector.Companion(s s0) {
        super();
    }

    public final t create(P p0, String s, Object object0) {
        A.checkNotNullParameter(p0, "destValueFlow");
        A.checkNotNullParameter(s, "name");
        return new t(p0, object0, l.launch$default(UserDataStoreManager.access$getFlowConnectScope$p(), null, null, new p(object0, p0, null) {
            final Object $defValue;
            final P $destValueFlow;
            final String $name;
            int label;

            {
                this.$name = s;
                this.$defValue = object0;
                this.$destValueFlow = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.UserDataStoreManager.FlowConnector.Companion.create.1(this.$name, this.$defValue, this.$destValueFlow, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.UserDataStoreManager.FlowConnector.Companion.create.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = UserDataStoreManager.access$srcValueFlow(UserDataStoreManager.INSTANCE, this.$name, this.$defValue);
                        net.daum.android.cafe.util.setting.s s0 = new net.daum.android.cafe.util.setting.s(this.$destValueFlow);
                        this.label = 1;
                        return h0.collect(s0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null));
    }
}

