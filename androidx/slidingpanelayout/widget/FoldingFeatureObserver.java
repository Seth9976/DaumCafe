package androidx.slidingpanelayout.widget;

import U7.p;
import android.app.Activity;
import androidx.window.layout.J;
import androidx.window.layout.N;
import androidx.window.layout.WindowInfoTrackerImpl;
import androidx.window.layout.e;
import androidx.window.layout.r;
import java.util.concurrent.Executor;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

public final class FoldingFeatureObserver {
    public final J a;
    public final Executor b;
    public N0 c;

    public FoldingFeatureObserver(J j0, Executor executor0) {
        A.checkNotNullParameter(j0, "windowInfoTracker");
        A.checkNotNullParameter(executor0, "executor");
        super();
        this.a = j0;
        this.b = executor0;
    }

    public static final r access$getFoldingFeature(FoldingFeatureObserver foldingFeatureObserver0, N n0) {
        foldingFeatureObserver0.getClass();
        for(Object object0: n0.getDisplayFeatures()) {
            if(((e)object0) instanceof r) {
                return object0 instanceof r ? ((r)object0) : null;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static final a access$getOnFoldingFeatureChangeListener$p(FoldingFeatureObserver foldingFeatureObserver0) {
        foldingFeatureObserver0.getClass();
        return null;
    }

    public final void registerLayoutStateChangeCallback(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        N0 n00 = this.c;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.c = l.launch$default(W.CoroutineScope(C0.from(this.b)), null, null, new p(activity0, null) {
            final Activity $activity;
            int label;

            {
                FoldingFeatureObserver.this = foldingFeatureObserver0;
                this.$activity = activity0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.slidingpanelayout.widget.FoldingFeatureObserver.registerLayoutStateChangeCallback.1(FoldingFeatureObserver.this, this.$activity, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.slidingpanelayout.widget.FoldingFeatureObserver.registerLayoutStateChangeCallback.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        h h0 = j.distinctUntilChanged(new c(((WindowInfoTrackerImpl)FoldingFeatureObserver.this.a).windowLayoutInfo(this.$activity), FoldingFeatureObserver.this));
                        b b0 = new b(FoldingFeatureObserver.this);
                        this.label = 1;
                        return h0.collect(b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void setOnFoldingFeatureChangeListener(a a0) {
        A.checkNotNullParameter(a0, "onFoldingFeatureChangeListener");
    }

    public final void unregisterLayoutStateChangeCallback() {
        N0 n00 = this.c;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
    }
}

