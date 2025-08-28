package androidx.compose.material3;

import U7.l;
import androidx.collection.t;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.a;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.snapshots.k;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;

public final class AnalogTimePickerState implements L2 {
    public static final int $stable = 8;
    public final L2 a;
    public float b;
    public float c;
    public Animatable d;
    public final MutatorMutex e;

    public AnalogTimePickerState(L2 l20) {
        super();
        this.a = l20;
        this.b = ((float)(l20.getHour() % 12)) * 0.523599f - 1.570796f;
        this.c = ((float)l20.getMinute()) * 0.10472f - 1.570796f;
        this.d = a.Animatable$default(this.b, 0.0f, 2, null);
        this.e = new MutatorMutex();
    }

    public final float a(float f) {
        float f1;
        for(f1 = ((Number)this.d.getValue()).floatValue() - f; Float.compare(f1, 3.141593f) > 0; f1 -= 6.283185f) {
        }
        while(f1 <= -3.141593f) {
            f1 += 6.283185f;
        }
        return ((Number)this.d.getValue()).floatValue() - f1;
    }

    public static final float access$offsetAngle(AnalogTimePickerState analogTimePickerState0, float f) {
        analogTimePickerState0.getClass();
        return f + 1.570796f < 0.0f ? f + 7.853982f : f + 1.570796f;
    }

    public static final int access$toHour(AnalogTimePickerState analogTimePickerState0, float f) {
        analogTimePickerState0.getClass();
        return ((int)((((double)f) + 1.832596) / 0.523599)) % 12;
    }

    public static final int access$toMinute(AnalogTimePickerState analogTimePickerState0, float f) {
        analogTimePickerState0.getClass();
        return ((int)((((double)f) + 1.623156) / 0.10472)) % 60;
    }

    public final Object animateToCurrent(d d0) {
        int v = this.getSelection-yecRtBI();
        J2 j20 = K2.Companion;
        if(K2.equals-impl0(v, j20.getHour-yecRtBI()) && AnalogTimePickerState.b(((Number)this.d.getTargetValue()).floatValue()) == AnalogTimePickerState.b(this.b) || K2.equals-impl0(this.getSelection-yecRtBI(), j20.getMinute-yecRtBI()) && AnalogTimePickerState.b(((Number)this.d.getTargetValue()).floatValue()) == AnalogTimePickerState.b(this.c)) {
            return L.INSTANCE;
        }
        androidx.compose.material3.AnalogTimePickerState.animateToCurrent.2 analogTimePickerState$animateToCurrent$20 = new l((K2.equals-impl0(this.getSelection-yecRtBI(), j20.getHour-yecRtBI()) ? this.a(this.b) : this.a(this.c)), null) {
            final float $end;
            int label;

            {
                AnalogTimePickerState.this = analogTimePickerState0;
                this.$end = f;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.AnalogTimePickerState.animateToCurrent.2(AnalogTimePickerState.this, this.$end, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.AnalogTimePickerState.animateToCurrent.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        l0 l00 = f.spring$default(1.0f, 700.0f, null, 4, null);
                        this.label = 1;
                        object0 = Animatable.animateTo$default(AnalogTimePickerState.this.d, O7.a.boxFloat(this.$end), l00, null, null, this, 12, null);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = this.e.mutate(MutatePriority.PreventUserInput, analogTimePickerState$animateToCurrent$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static float b(float f) {
        double f1 = ((double)f) % 6.283185;
        return (float)(f1 < 0.0 ? f1 + 6.283185 : ((double)f) % 6.283185);
    }

    // 去混淆评级： 低(20)
    public final t getClockFaceValues() {
        return K2.equals-impl0(this.getSelection-yecRtBI(), K2.Companion.getMinute-yecRtBI()) ? TimePickerKt.access$getMinutes$p() : TimePickerKt.access$getHours$p();
    }

    public final float getCurrentAngle() {
        return ((Number)this.d.getValue()).floatValue();
    }

    @Override  // androidx.compose.material3.L2
    public int getHour() {
        return this.a.getHour();
    }

    @Override  // androidx.compose.material3.L2
    public int getMinute() {
        return this.a.getMinute();
    }

    @Override  // androidx.compose.material3.L2
    public int getSelection-yecRtBI() {
        return this.a.getSelection-yecRtBI();
    }

    public final L2 getState() {
        return this.a;
    }

    @Override  // androidx.compose.material3.L2
    public boolean is24hour() {
        return this.a.is24hour();
    }

    @Override  // androidx.compose.material3.L2
    public boolean isAfternoon() {
        return this.a.isAfternoon();
    }

    public final Object onGestureEnd(d d0) {
        androidx.compose.material3.AnalogTimePickerState.onGestureEnd.2 analogTimePickerState$onGestureEnd$20 = new l(this.a((K2.equals-impl0(this.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI()) ? this.b : this.c)), null) {
            final float $end;
            int label;

            {
                AnalogTimePickerState.this = analogTimePickerState0;
                this.$end = f;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.AnalogTimePickerState.onGestureEnd.2(AnalogTimePickerState.this, this.$end, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.AnalogTimePickerState.onGestureEnd.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                        this.label = 1;
                        object0 = Animatable.animateTo$default(AnalogTimePickerState.this.d, O7.a.boxFloat(this.$end), l00, null, null, this, 12, null);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = this.e.mutate(MutatePriority.PreventUserInput, analogTimePickerState$onGestureEnd$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object rotateTo(float f, boolean z, d d0) {
        androidx.compose.material3.AnalogTimePickerState.rotateTo.2 analogTimePickerState$rotateTo$20 = new l(f, z, null) {
            final float $angle;
            final boolean $animate;
            int label;

            {
                AnalogTimePickerState.this = analogTimePickerState0;
                this.$angle = f;
                this.$animate = z;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.AnalogTimePickerState.rotateTo.2(AnalogTimePickerState.this, this.$angle, this.$animate, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.AnalogTimePickerState.rotateTo.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(K2.equals-impl0(AnalogTimePickerState.this.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI())) {
                            int v = AnalogTimePickerState.access$toHour(AnalogTimePickerState.this, this.$angle);
                            int v1 = 12;
                            AnalogTimePickerState.this.b = ((float)(v % 12)) * 0.523599f;
                            L2 l20 = AnalogTimePickerState.this.getState();
                            int v2 = AnalogTimePickerState.access$toHour(AnalogTimePickerState.this, AnalogTimePickerState.this.b);
                            if(!AnalogTimePickerState.this.isAfternoon()) {
                                v1 = 0;
                            }
                            l20.setHour(v2 % 12 + v1);
                        }
                        else {
                            float f = ((float)AnalogTimePickerState.access$toMinute(AnalogTimePickerState.this, this.$angle)) * 0.10472f;
                            AnalogTimePickerState.this.c = f;
                            AnalogTimePickerState.this.getState().setMinute(AnalogTimePickerState.access$toMinute(AnalogTimePickerState.this, AnalogTimePickerState.this.c));
                        }
                        if(!this.$animate) {
                            Float float0 = O7.a.boxFloat(AnalogTimePickerState.access$offsetAngle(AnalogTimePickerState.this, this.$angle));
                            this.label = 1;
                            return AnalogTimePickerState.this.d.snapTo(float0, this) == object1 ? object1 : L.INSTANCE;
                        }
                        float f1 = AnalogTimePickerState.access$offsetAngle(AnalogTimePickerState.this, this.$angle);
                        float f2 = AnalogTimePickerState.this.a(f1);
                        l0 l00 = f.spring$default(1.0f, 700.0f, null, 4, null);
                        this.label = 2;
                        object0 = Animatable.animateTo$default(AnalogTimePickerState.this.d, O7.a.boxFloat(f2), l00, null, null, this, 12, null);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = this.e.mutate(MutatePriority.UserInput, analogTimePickerState$rotateTo$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object rotateTo$default(AnalogTimePickerState analogTimePickerState0, float f, boolean z, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return analogTimePickerState0.rotateTo(f, z, d0);
    }

    @Override  // androidx.compose.material3.L2
    public void set24hour(boolean z) {
        this.a.set24hour(z);
    }

    @Override  // androidx.compose.material3.L2
    public void setAfternoon(boolean z) {
        this.a.setAfternoon(z);
    }

    @Override  // androidx.compose.material3.L2
    public void setHour(int v) {
        this.b = ((float)(v % 12)) * 0.523599f - 1.570796f;
        this.a.setHour(v);
        if(K2.equals-impl0(this.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI())) {
            this.d = a.Animatable$default(this.b, 0.0f, 2, null);
        }
    }

    @Override  // androidx.compose.material3.L2
    public void setMinute(int v) {
        this.c = ((float)v) * 0.10472f - 1.570796f;
        L2 l20 = this.a;
        l20.setMinute(v);
        l l0 = null;
        if(K2.equals-impl0(this.getSelection-yecRtBI(), K2.Companion.getMinute-yecRtBI())) {
            this.d = a.Animatable$default(this.c, 0.0f, 2, null);
        }
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l1 = k0.getCurrentThreadSnapshot();
        if(l1 != null) {
            l0 = l1.getReadObserver();
        }
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l1);
        try {
            l20.setMinute(this.getMinute());
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l1, l2, l0);
            throw throwable0;
        }
        k0.restoreNonObservable(l1, l2, l0);
    }

    @Override  // androidx.compose.material3.L2
    public void setSelection-6_8s6DQ(int v) {
        this.a.setSelection-6_8s6DQ(v);
    }
}

