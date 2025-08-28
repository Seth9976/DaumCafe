package androidx.window.layout;

import U7.p;
import android.app.Activity;
import androidx.core.util.a;
import androidx.privacysandbox.ads.adservices.adid.b;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

public final class WindowInfoTrackerImpl implements J {
    public static final L Companion;
    public final H a;

    static {
        WindowInfoTrackerImpl.Companion = new L(null);
    }

    public WindowInfoTrackerImpl(P p0, H h0) {
        A.checkNotNullParameter(p0, "windowMetricsCalculator");
        A.checkNotNullParameter(h0, "windowBackend");
        super();
        this.a = h0;
    }

    @Override  // androidx.window.layout.J
    public h windowLayoutInfo(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        return j.flow(new p(activity0, null) {
            final Activity $activity;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                WindowInfoTrackerImpl.this = windowInfoTrackerImpl0;
                this.$activity = activity0;
                super(2, d0);
            }

            public static void a(k k0, N n0) {
                androidx.window.layout.WindowInfoTrackerImpl.windowLayoutInfo.1.invokeSuspend$lambda-0(k0, n0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.window.layout.WindowInfoTrackerImpl.windowLayoutInfo.1(WindowInfoTrackerImpl.this, this.$activity, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.window.layout.WindowInfoTrackerImpl.windowLayoutInfo.1)this.create(i0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i1;
                m m1;
                m m0;
                a a0;
                i i0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        k k0 = n.Channel$default(10, BufferOverflow.DROP_OLDEST, null, 4, null);
                        a0 = new M(k0);
                        b b0 = new b(0);
                        WindowInfoTrackerImpl.this.a.registerLayoutChangeCallback(this.$activity, b0, a0);
                        try {
                            m0 = k0.iterator();
                            goto label_21;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 1: {
                        m1 = (m)this.L$2;
                        a0 = (a)this.L$1;
                        i1 = (i)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_31;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 2: {
                        m0 = (m)this.L$2;
                        a0 = (a)this.L$1;
                        i1 = (i)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            while(true) {
                                i0 = i1;
                            label_21:
                                this.L$0 = i0;
                                this.L$1 = a0;
                                this.L$2 = m0;
                                this.label = 1;
                                m1 = (g)m0;
                                Object object2 = ((g)m1).hasNext(this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                i1 = i0;
                                object0 = object2;
                            label_31:
                                if(!((Boolean)object0).booleanValue()) {
                                    goto label_44;
                                }
                                m0 = (g)m1;
                                N n0 = (N)((g)m0).next();
                                this.L$0 = i1;
                                this.L$1 = a0;
                                this.L$2 = m0;
                                this.label = 2;
                                if(i1.emit(n0, this) != object1) {
                                    continue;
                                }
                                return object1;
                            }
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                WindowInfoTrackerImpl.this.a.unregisterLayoutChangeCallback(a0);
                throw throwable0;
            label_44:
                WindowInfoTrackerImpl.this.a.unregisterLayoutChangeCallback(a0);
                return kotlin.L.INSTANCE;
            }

            private static final void invokeSuspend$lambda-0(k k0, N n0) {
                A.checkNotNullExpressionValue(n0, "info");
                k0.trySend-JP2dKIU(n0);
            }
        });
    }
}

