package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.o;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;

public final class RangeSliderLogic {
    public final RangeSliderState a;
    public final o b;
    public final o c;

    public RangeSliderLogic(RangeSliderState rangeSliderState0, o o0, o o1) {
        super();
        this.a = rangeSliderState0;
        this.b = o0;
        this.c = o1;
    }

    // 去混淆评级： 低(20)
    public final o activeInteraction(boolean z) {
        return z ? this.b : this.c;
    }

    public final void captureThumb(boolean z, float f, l l0, V v0) {
        float f1 = z ? this.a.getRawOffsetStart$material3_release() : this.a.getRawOffsetEnd$material3_release();
        this.a.onDrag$material3_release(z, f - f1);
        kotlinx.coroutines.l.launch$default(v0, null, null, new p(z, l0, null) {
            final boolean $draggingStart;
            final l $interaction;
            int label;

            {
                RangeSliderLogic.this = rangeSliderLogic0;
                this.$draggingStart = z;
                this.$interaction = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.RangeSliderLogic.captureThumb.1(RangeSliderLogic.this, this.$draggingStart, this.$interaction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.RangeSliderLogic.captureThumb.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        o o0 = RangeSliderLogic.this.activeInteraction(this.$draggingStart);
                        this.label = 1;
                        return o0.emit(this.$interaction, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    public final int compareOffsets(float f) {
        return Float.compare(Math.abs(this.a.getRawOffsetStart$material3_release() - f), Math.abs(this.a.getRawOffsetEnd$material3_release() - f));
    }

    public final o getEndInteractionSource() {
        return this.c;
    }

    public final o getStartInteractionSource() {
        return this.b;
    }

    public final RangeSliderState getState() {
        return this.a;
    }
}

