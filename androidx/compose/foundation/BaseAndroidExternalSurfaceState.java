package androidx.compose.foundation;

import U7.l;
import U7.p;
import U7.q;
import U7.s;
import android.view.Surface;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;

public abstract class BaseAndroidExternalSurfaceState implements c, y0 {
    public final V b;
    public s c;
    public q d;
    public l e;
    public N0 f;

    public BaseAndroidExternalSurfaceState(V v0) {
        super();
        this.b = v0;
    }

    public final void dispatchSurfaceChanged(Surface surface0, int v, int v1) {
        q q0 = this.d;
        if(q0 != null) {
            q0.invoke(surface0, v, v1);
        }
    }

    public final void dispatchSurfaceCreated(Surface surface0, int v, int v1) {
        if(this.c != null) {
            androidx.compose.foundation.BaseAndroidExternalSurfaceState.dispatchSurfaceCreated.1 baseAndroidExternalSurfaceState$dispatchSurfaceCreated$10 = new p(surface0, v, v1, null) {
                final int $height;
                final Surface $surface;
                final int $width;
                private Object L$0;
                int label;

                {
                    BaseAndroidExternalSurfaceState.this = baseAndroidExternalSurfaceState0;
                    this.$surface = surface0;
                    this.$width = v;
                    this.$height = v1;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.foundation.BaseAndroidExternalSurfaceState.dispatchSurfaceCreated.1(BaseAndroidExternalSurfaceState.this, this.$surface, this.$width, this.$height, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.BaseAndroidExternalSurfaceState.dispatchSurfaceCreated.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    V v0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            v0 = (V)this.L$0;
                            N0 n00 = BaseAndroidExternalSurfaceState.this.f;
                            if(n00 != null) {
                                this.L$0 = v0;
                                this.label = 1;
                                if(Q0.cancelAndJoin(n00, this) == object1) {
                                    return object1;
                                }
                            }
                            break;
                        }
                        case 1: {
                            v0 = (V)this.L$0;
                            r.throwOnFailure(object0);
                            break;
                        }
                        case 2: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    j j0 = new j(BaseAndroidExternalSurfaceState.this, v0);
                    s s0 = BaseAndroidExternalSurfaceState.this.c;
                    if(s0 != null) {
                        this.L$0 = null;
                        this.label = 2;
                        if(s0.invoke(j0, this.$surface, O7.a.boxInt(this.$width), O7.a.boxInt(this.$height), this) == object1) {
                            return object1;
                        }
                    }
                    return L.INSTANCE;
                }
            };
            this.f = kotlinx.coroutines.l.launch$default(this.b, null, CoroutineStart.UNDISPATCHED, baseAndroidExternalSurfaceState$dispatchSurfaceCreated$10, 1, null);
        }
    }

    public final void dispatchSurfaceDestroyed(Surface surface0) {
        l l0 = this.e;
        if(l0 != null) {
            l0.invoke(surface0);
        }
        N0 n00 = this.f;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.f = null;
    }

    public final V getScope() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.y0
    public void onChanged(Surface surface0, q q0) {
        this.d = q0;
    }

    @Override  // androidx.compose.foundation.y0
    public void onDestroyed(Surface surface0, l l0) {
        this.e = l0;
    }

    @Override  // androidx.compose.foundation.c
    public void onSurface(s s0) {
        this.c = s0;
    }
}

