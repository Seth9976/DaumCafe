package androidx.work.impl.constraints;

import U7.p;
import androidx.work.impl.model.K;
import androidx.work.z;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public abstract class WorkConstraintsTrackerKt {
    public static final String a;

    static {
        String s = z.tagWithPrefix("WorkConstraintsTracker");
        A.checkNotNullExpressionValue(s, "tagWithPrefix(\"WorkConstraintsTracker\")");
        WorkConstraintsTrackerKt.a = s;
    }

    public static final String access$getTAG$p() {
        return WorkConstraintsTrackerKt.a;
    }

    public static final N0 listen(WorkConstraintsTracker workConstraintsTracker0, K k0, L l0, f f0) {
        A.checkNotNullParameter(workConstraintsTracker0, "<this>");
        A.checkNotNullParameter(k0, "spec");
        A.checkNotNullParameter(l0, "dispatcher");
        A.checkNotNullParameter(f0, "listener");
        N0 n00 = Q0.Job$default(null, 1, null);
        l.launch$default(W.CoroutineScope(l0.plus(n00)), null, null, new p(workConstraintsTracker0, k0, f0, null) {
            final f $listener;
            final K $spec;
            final WorkConstraintsTracker $this_listen;
            int label;

            {
                this.$this_listen = workConstraintsTracker0;
                this.$spec = k0;
                this.$listener = f0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen.1(this.$this_listen, this.$spec, this.$listener, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = this.$this_listen.track(this.$spec);
                        g g0 = new g(this.$listener, this.$spec);
                        this.label = 1;
                        return h0.collect(g0, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
        return n00;
    }
}

