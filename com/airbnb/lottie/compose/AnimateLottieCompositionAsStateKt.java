package com.airbnb.lottie.compose;

import U7.p;
import android.content.Context;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class AnimateLottieCompositionAsStateKt {
    public static final boolean access$animateLottieCompositionAsState$lambda$3(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$animateLottieCompositionAsState$lambda$4(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final h animateLottieCompositionAsState(j j0, boolean z, boolean z1, boolean z2, i i0, float f, int v, LottieCancellationBehavior lottieCancellationBehavior0, boolean z3, boolean z4, o o0, int v1, int v2) {
        ((s)o0).startReplaceableGroup(0x28BFD0F4);
        boolean z5 = (v2 & 2) == 0 ? z : true;
        i i1 = (v2 & 16) == 0 ? i0 : null;
        float f1 = (v2 & 0x20) == 0 ? f : 1.0f;
        int v3 = (v2 & 0x40) == 0 ? v : 1;
        LottieCancellationBehavior lottieCancellationBehavior1 = (v2 & 0x80) == 0 ? lottieCancellationBehavior0 : LottieCancellationBehavior.Immediately;
        if(v3 <= 0) {
            throw new IllegalArgumentException(("Iterations must be a positive number (" + v3 + ").").toString());
        }
        if(Float.isInfinite(f1) || Float.isNaN(f1)) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is " + f1 + ".").toString());
        }
        h h0 = e.rememberLottieAnimatable(((s)o0), 0);
        ((s)o0).startReplaceableGroup(-180606964);
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = S1.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).startReplaceableGroup(-180606834);
        if(!((v2 & 0x100) == 0 ? z3 : false)) {
            f1 /= w2.j.getAnimationScale(((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())));
        }
        ((s)o0).endReplaceableGroup();
        com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState.3 animateLottieCompositionAsStateKt$animateLottieCompositionAsState$30 = new p(z5, ((v2 & 4) == 0 ? z1 : true), ((b)h0), j0, v3, ((v2 & 8) == 0 ? z2 : false), f1, i1, lottieCancellationBehavior1, ((v2 & 0x200) == 0 ? z4 : false), ((D0)object0), null) {
            final float $actualSpeed;
            final b $animatable;
            final LottieCancellationBehavior $cancellationBehavior;
            final i $clipSpec;
            final j $composition;
            final boolean $isPlaying;
            final int $iterations;
            final boolean $restartOnPlay;
            final boolean $reverseOnRepeat;
            final boolean $useCompositionFrameRate;
            final D0 $wasPlaying$delegate;
            int label;

            {
                this.$isPlaying = z;
                this.$restartOnPlay = z1;
                this.$animatable = b0;
                this.$composition = j0;
                this.$iterations = v;
                this.$reverseOnRepeat = z2;
                this.$actualSpeed = f;
                this.$clipSpec = i0;
                this.$cancellationBehavior = lottieCancellationBehavior0;
                this.$useCompositionFrameRate = z3;
                this.$wasPlaying$delegate = d00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState.3(this.$isPlaying, this.$restartOnPlay, this.$animatable, this.$composition, this.$iterations, this.$reverseOnRepeat, this.$actualSpeed, this.$clipSpec, this.$cancellationBehavior, this.$useCompositionFrameRate, this.$wasPlaying$delegate, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(this.$isPlaying && !AnimateLottieCompositionAsStateKt.access$animateLottieCompositionAsState$lambda$3(this.$wasPlaying$delegate) && this.$restartOnPlay) {
                            this.label = 1;
                            if(e.resetToBeginning(this.$animatable, this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                    case 1: {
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
                AnimateLottieCompositionAsStateKt.access$animateLottieCompositionAsState$lambda$4(this.$wasPlaying$delegate, this.$isPlaying);
                if(!this.$isPlaying) {
                    return L.INSTANCE;
                }
                float f = ((LottieAnimatableImpl)this.$animatable).getProgress();
                this.label = 2;
                return com.airbnb.lottie.compose.a.animate$default(this.$animatable, this.$composition, 0, this.$iterations, this.$reverseOnRepeat, this.$actualSpeed, this.$clipSpec, f, false, this.$cancellationBehavior, false, this.$useCompositionFrameRate, this, 0x202, null) == object1 ? object1 : L.INSTANCE;
            }
        };
        EffectsKt.LaunchedEffect(new Object[]{j0, Boolean.valueOf(z5), i1, f1, v3}, animateLottieCompositionAsStateKt$animateLottieCompositionAsState$30, ((s)o0), 72);
        ((s)o0).endReplaceableGroup();
        return h0;
    }
}

