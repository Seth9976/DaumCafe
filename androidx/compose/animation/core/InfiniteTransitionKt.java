package androidx.compose.animation.core;

import U7.a;
import U7.l;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.u;

public abstract class InfiniteTransitionKt {
    @f
    public static final a2 animateFloat(InfiniteTransition infiniteTransition0, float f, float f1, N n0, o o0, int v) {
        return InfiniteTransitionKt.animateFloat(infiniteTransition0, f, f1, n0, "FloatAnimation", o0, v & 14 | 0x6000 | v & 0x70 | v & 0x380 | v & 0x1C00, 0);
    }

    public static final a2 animateFloat(InfiniteTransition infiniteTransition0, float f, float f1, N n0, String s, o o0, int v, int v1) {
        return (v1 & 8) == 0 ? InfiniteTransitionKt.animateValue(infiniteTransition0, f, f1, H0.getVectorConverter(u.INSTANCE), n0, s, o0, v & 0x3FE | 0xE000 & v << 3 | v << 3 & 0x70000, 0) : InfiniteTransitionKt.animateValue(infiniteTransition0, f, f1, H0.getVectorConverter(u.INSTANCE), n0, "FloatAnimation", o0, v & 0x3FE | 0xE000 & v << 3 | v << 3 & 0x70000, 0);
    }

    @f
    public static final a2 animateValue(InfiniteTransition infiniteTransition0, Object object0, Object object1, F0 f00, N n0, o o0, int v) {
        int v1 = v >> 3 & 8;
        return InfiniteTransitionKt.animateValue(infiniteTransition0, object0, object1, f00, n0, "ValueAnimation", o0, v & 14 | 0x30000 | v1 << 3 | v & 0x70 | v1 << 6 | v & 0x380 | v & 0x1C00 | v & 0xE000, 0);
    }

    public static final a2 animateValue(InfiniteTransition infiniteTransition0, Object object0, Object object1, F0 f00, N n0, String s, o o0, int v, int v1) {
        if((v1 & 16) != 0) {
            s = "ValueAnimation";
        }
        Object object2 = ((s)o0).rememberedValue();
        n n1 = o.Companion;
        if(object2 == n1.getEmpty()) {
            object2 = new O(infiniteTransition0, object0, object1, f00, n0, s);
            ((s)o0).updateRememberedValue(object2);
        }
        int v2 = 1;
        int v3 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changedInstance(object0)) && (v & 0x30) != 0x20 ? 0 : 1;
        int v4 = ((v & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changedInstance(object1)) && (v & 0x180) != 0x100 ? 0 : 1;
        if(((0xE000 & v ^ 0x6000) <= 0x4000 || !((s)o0).changedInstance(n0)) && (v & 0x6000) != 0x4000) {
            v2 = 0;
        }
        Object object3 = ((s)o0).rememberedValue();
        if((v3 | v4 | v2) != 0 || object3 == n1.getEmpty()) {
            object3 = new a(object0, ((O)object2), object1, n0) {
                final N $animationSpec;
                final Object $initialValue;
                final Object $targetValue;
                final O $transitionAnimation;

                {
                    this.$initialValue = object0;
                    this.$transitionAnimation = o0;
                    this.$targetValue = object1;
                    this.$animationSpec = n0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    if(!A.areEqual(this.$initialValue, this.$transitionAnimation.getInitialValue$animation_core_release()) || !A.areEqual(this.$targetValue, this.$transitionAnimation.getTargetValue$animation_core_release())) {
                        this.$transitionAnimation.updateValues$animation_core_release(this.$initialValue, this.$targetValue, this.$animationSpec);
                    }
                }
            };
            ((s)o0).updateRememberedValue(object3);
        }
        EffectsKt.SideEffect(((a)object3), ((s)o0), 0);
        boolean z = ((s)o0).changedInstance(infiniteTransition0);
        Object object4 = ((s)o0).rememberedValue();
        if(z || object4 == n1.getEmpty()) {
            object4 = new l(infiniteTransition0, ((O)object2)) {
                final InfiniteTransition $this_animateValue;
                final O $transitionAnimation;

                {
                    this.$this_animateValue = infiniteTransition0;
                    this.$transitionAnimation = o0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    this.$this_animateValue.addAnimation$animation_core_release(this.$transitionAnimation);
                    return new P(this.$this_animateValue, this.$transitionAnimation);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object4);
        }
        EffectsKt.DisposableEffect(((O)object2), ((l)object4), ((s)o0), 6);
        return (O)object2;
    }

    @f
    public static final InfiniteTransition rememberInfiniteTransition(o o0, int v) {
        return InfiniteTransitionKt.rememberInfiniteTransition("InfiniteTransition", o0, 6, 0);
    }

    public static final InfiniteTransition rememberInfiniteTransition(String s, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            s = "InfiniteTransition";
        }
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = new InfiniteTransition(s);
            ((s)o0).updateRememberedValue(object0);
        }
        ((InfiniteTransition)object0).run$animation_core_release(((s)o0), 0);
        return (InfiniteTransition)object0;
    }
}

