package net.daum.android.cafe.v5.presentation.base;

import U7.p;
import androidx.lifecycle.G;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.model.push.NotiData;
import yd.c;

public abstract class CafeNewBaseAppCompatActivity extends a implements M {
    public static final int $stable = 8;
    public final l r;
    public final ArrayList s;

    public CafeNewBaseAppCompatActivity() {
        super();
        this.r = n.lazy(new k(this, 0));
        this.s = new ArrayList();
    }

    public static final CommonViewModelEventCollector access$getEventCollector(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0) {
        return (CommonViewModelEventCollector)cafeNewBaseAppCompatActivity0.r.getValue();
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onPause() {
        c.INSTANCE.unregister();
        super.onPause();
    }

    public void onReceiveNotification(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "notiData");
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onResume() {
        super.onResume();
        S s0 = new S(this, 1);
        c.INSTANCE.register(s0);
    }

    public final void registerEvent(Q q0) {
        A.checkNotNullParameter(q0, "viewModelEvent");
        ArrayList arrayList0 = this.s;
        if(arrayList0.contains(q0)) {
            return;
        }
        arrayList0.add(q0);
        kotlinx.coroutines.l.launch$default(G.getLifecycleScope(this), null, null, new p(q0, null) {
            final Q $viewModelEvent;
            int label;

            {
                CafeNewBaseAppCompatActivity.this = cafeNewBaseAppCompatActivity0;
                this.$viewModelEvent = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity.registerEvent.1(CafeNewBaseAppCompatActivity.this, this.$viewModelEvent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity.registerEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                CafeNewBaseAppCompatActivity.access$getEventCollector(CafeNewBaseAppCompatActivity.this).collect(this.$viewModelEvent);
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

