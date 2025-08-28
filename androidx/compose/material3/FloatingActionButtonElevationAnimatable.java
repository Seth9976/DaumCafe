package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.l;
import androidx.compose.material3.internal.y;
import androidx.compose.runtime.a2;
import g0.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class FloatingActionButtonElevationAnimatable {
    public float a;
    public float b;
    public float c;
    public float d;
    public final Animatable e;
    public l f;
    public l g;

    public FloatingActionButtonElevationAnimatable(float f, float f1, float f2, float f3, s s0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = new Animatable(j.box-impl(f), H0.getVectorConverter(j.Companion), null, null, 12, null);
    }

    public final Object a(d d0) {
        FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0;
        float f;
        FloatingActionButtonElevationAnimatable.snapElevation.1 floatingActionButtonElevationAnimatable$snapElevation$10;
        if(d0 instanceof FloatingActionButtonElevationAnimatable.snapElevation.1) {
            floatingActionButtonElevationAnimatable$snapElevation$10 = (FloatingActionButtonElevationAnimatable.snapElevation.1)d0;
            int v = floatingActionButtonElevationAnimatable$snapElevation$10.label;
            if((v & 0x80000000) == 0) {
                floatingActionButtonElevationAnimatable$snapElevation$10 = new FloatingActionButtonElevationAnimatable.snapElevation.1(this, d0);
            }
            else {
                floatingActionButtonElevationAnimatable$snapElevation$10.label = v ^ 0x80000000;
            }
        }
        else {
            floatingActionButtonElevationAnimatable$snapElevation$10 = new FloatingActionButtonElevationAnimatable.snapElevation.1(this, d0);
        }
        Object object0 = floatingActionButtonElevationAnimatable$snapElevation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(floatingActionButtonElevationAnimatable$snapElevation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                l l0 = this.g;
                if(l0 instanceof androidx.compose.foundation.interaction.r) {
                    f = this.b;
                }
                else if(l0 instanceof i) {
                    f = this.c;
                }
                else {
                    f = l0 instanceof f ? this.d : this.a;
                }
                Animatable animatable0 = this.e;
                if(!j.equals-impl0(((j)animatable0.getTargetValue()).unbox-impl(), f)) {
                    try {
                        j j0 = j.box-impl(f);
                        floatingActionButtonElevationAnimatable$snapElevation$10.L$0 = this;
                        floatingActionButtonElevationAnimatable$snapElevation$10.label = 1;
                        if(animatable0.snapTo(j0, floatingActionButtonElevationAnimatable$snapElevation$10) == object1) {
                            return object1;
                        }
                    }
                    catch(Throwable throwable0) {
                        floatingActionButtonElevationAnimatable0 = this;
                        floatingActionButtonElevationAnimatable0.f = floatingActionButtonElevationAnimatable0.g;
                        throw throwable0;
                    }
                    floatingActionButtonElevationAnimatable0 = this;
                    break;
                }
                return L.INSTANCE;
            }
            case 1: {
                floatingActionButtonElevationAnimatable0 = (FloatingActionButtonElevationAnimatable)floatingActionButtonElevationAnimatable$snapElevation$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                floatingActionButtonElevationAnimatable0.f = floatingActionButtonElevationAnimatable0.g;
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        floatingActionButtonElevationAnimatable0.f = floatingActionButtonElevationAnimatable0.g;
        return L.INSTANCE;
    }

    public static final Object access$snapElevation(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0, d d0) {
        return floatingActionButtonElevationAnimatable0.a(d0);
    }

    public final Object animateElevation(l l0, d d0) {
        FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0;
        float f;
        androidx.compose.material3.FloatingActionButtonElevationAnimatable.animateElevation.1 floatingActionButtonElevationAnimatable$animateElevation$10;
        Animatable animatable0 = this.e;
        if(d0 instanceof androidx.compose.material3.FloatingActionButtonElevationAnimatable.animateElevation.1) {
            floatingActionButtonElevationAnimatable$animateElevation$10 = (androidx.compose.material3.FloatingActionButtonElevationAnimatable.animateElevation.1)d0;
            int v = floatingActionButtonElevationAnimatable$animateElevation$10.label;
            if((v & 0x80000000) == 0) {
                floatingActionButtonElevationAnimatable$animateElevation$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FloatingActionButtonElevationAnimatable.this = floatingActionButtonElevationAnimatable0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FloatingActionButtonElevationAnimatable.this.animateElevation(null, this);
                    }
                };
            }
            else {
                floatingActionButtonElevationAnimatable$animateElevation$10.label = v ^ 0x80000000;
            }
        }
        else {
            floatingActionButtonElevationAnimatable$animateElevation$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FloatingActionButtonElevationAnimatable.this = floatingActionButtonElevationAnimatable0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FloatingActionButtonElevationAnimatable.this.animateElevation(null, this);
                }
            };
        }
        Object object0 = floatingActionButtonElevationAnimatable$animateElevation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(floatingActionButtonElevationAnimatable$animateElevation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(l0 instanceof androidx.compose.foundation.interaction.r) {
                    f = this.b;
                }
                else if(l0 instanceof i) {
                    f = this.c;
                }
                else {
                    f = l0 instanceof f ? this.d : this.a;
                }
                try {
                    this.g = l0;
                    if(!j.equals-impl0(((j)animatable0.getTargetValue()).unbox-impl(), f)) {
                        floatingActionButtonElevationAnimatable$animateElevation$10.L$0 = this;
                        floatingActionButtonElevationAnimatable$animateElevation$10.L$1 = l0;
                        floatingActionButtonElevationAnimatable$animateElevation$10.label = 1;
                        if(y.animateElevation-rAjV9yQ(animatable0, f, this.f, l0, floatingActionButtonElevationAnimatable$animateElevation$10) == object1) {
                            return object1;
                        }
                    }
                    floatingActionButtonElevationAnimatable0 = this;
                    break;
                }
                catch(Throwable throwable0) {
                    floatingActionButtonElevationAnimatable0 = this;
                    floatingActionButtonElevationAnimatable0.f = l0;
                    throw throwable0;
                }
            }
            case 1: {
                l0 = (l)floatingActionButtonElevationAnimatable$animateElevation$10.L$1;
                floatingActionButtonElevationAnimatable0 = (FloatingActionButtonElevationAnimatable)floatingActionButtonElevationAnimatable$animateElevation$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                floatingActionButtonElevationAnimatable0.f = l0;
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        floatingActionButtonElevationAnimatable0.f = l0;
        return L.INSTANCE;
    }

    public final a2 asState() {
        return this.e.asState();
    }

    public final Object updateElevation-lDy3nrA(float f, float f1, float f2, float f3, d d0) {
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        Object object0 = this.a(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

