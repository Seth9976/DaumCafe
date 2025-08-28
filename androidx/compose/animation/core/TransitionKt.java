package androidx.compose.animation.core;

import O.i;
import O.r;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import g0.A;
import g0.B;
import g0.j;
import g0.v;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.y;
import kotlin.n;
import kotlinx.coroutines.V;
import kotlinx.coroutines.sync.b;

public abstract class TransitionKt {
    public static final int AnimationDebugDurationScale = 1;
    public static final l a;
    public static final kotlin.l b;

    static {
        TransitionKt.a = TransitionKt.SeekableTransitionStateTotalDurationChanged.1.INSTANCE;
        TransitionKt.b = n.lazy(LazyThreadSafetyMode.NONE, TransitionKt.SeekableStateObserver.2.INSTANCE);
    }

    public static final l access$getSeekableTransitionStateTotalDurationChanged$p() {
        return TransitionKt.a;
    }

    public static final a2 animateDp(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateDp.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "DpAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(j.Companion), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateDp.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateDp.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateDp.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateDp.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateDp.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(-575880366);
                l0 l00 = f.spring$default(0.0f, 0.0f, j.box-impl(a1.getVisibilityThreshold(j.Companion)), 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateFloat(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateFloat.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "FloatAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(u.INSTANCE), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateFloat.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateFloat.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateFloat.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateFloat.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateFloat.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0xE0E066C0);
                l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateInt(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateInt.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "IntAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(y.INSTANCE), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateInt.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateInt.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateInt.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateInt.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateInt.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0xD131AF13);
                l0 l00 = f.spring$default(0.0f, 0.0f, 1, 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateIntOffset(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateIntOffset.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "IntOffsetAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(g0.u.Companion), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateIntOffset.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateIntOffset.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateIntOffset.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateIntOffset.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateIntOffset.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0x8B904446);
                l0 l00 = f.spring$default(0.0f, 0.0f, g0.u.box-impl(v.IntOffset(1, 1)), 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateIntSize(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateIntSize.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "IntSizeAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(A.Companion), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateIntSize.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateIntSize.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateIntSize.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateIntSize.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateIntSize.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(967893300);
                l0 l00 = f.spring$default(0.0f, 0.0f, A.box-impl(B.IntSize(1, 1)), 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateOffset(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateOffset.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "OffsetAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(i.Companion), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateOffset.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateOffset.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateOffset.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateOffset.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateOffset.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0x60C2E5D9);
                l0 l00 = f.spring$default(0.0f, 0.0f, i.box-impl(a1.getVisibilityThreshold(i.Companion)), 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateRect(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateRect.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "RectAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(O.l.Companion), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateRect.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateRect.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateRect.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateRect.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateRect.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0x2934F46A);
                l0 l00 = f.spring$default(0.0f, 0.0f, a1.getVisibilityThreshold(O.l.Companion), 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateSize(Transition transition0, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateSize.1.INSTANCE;
        }
        if((v1 & 2) != 0) {
            s = "SizeAnimation";
        }
        int v2 = v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000;
        int v3 = v2 >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v3), q1.invoke(transition0.getTargetState(), o0, v3), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v2 >> 3 & 0x70)))), H0.getVectorConverter(r.Companion), s, o0, v2 & 14 | v2 << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateSize.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateSize.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateSize.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateSize.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateSize.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0xA034CB87);
                l0 l00 = f.spring$default(0.0f, 0.0f, r.box-impl(a1.getVisibilityThreshold(r.Companion)), 3, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final a2 animateValue(Transition transition0, F0 f00, q q0, String s, q q1, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            q0 = androidx.compose.animation.core.TransitionKt.animateValue.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            s = "ValueAnimation";
        }
        int v2 = v >> 9 & 0x70;
        return TransitionKt.createTransitionAnimation(transition0, q1.invoke(transition0.getCurrentState(), o0, v2), q1.invoke(transition0.getTargetState(), o0, v2), ((H)q0.invoke(transition0.getSegment(), o0, ((int)(v >> 3 & 0x70)))), f00, s, o0, v & 14 | 0xE000 & v << 9 | v << 6 & 0x70000);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.animation.core.TransitionKt.animateValue.1 extends Lambda implements q {
            public static final androidx.compose.animation.core.TransitionKt.animateValue.1 INSTANCE;

            static {
                androidx.compose.animation.core.TransitionKt.animateValue.1.INSTANCE = new androidx.compose.animation.core.TransitionKt.animateValue.1();
            }

            public androidx.compose.animation.core.TransitionKt.animateValue.1() {
                super(3);
            }

            public final l0 invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0xCA9F45E6);
                l0 l00 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((s)o0).endReplaceGroup();
                return l00;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final Transition createChildTransition(Transition transition0, String s, q q0, o o0, int v, int v1) {
        boolean z = true;
        if((v1 & 1) != 0) {
            s = "ChildTransition";
        }
        if(((v & 14 ^ 6) <= 4 || !((s)o0).changed(transition0)) && (v & 6) != 4) {
            z = false;
        }
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = transition0.getCurrentState();
            ((s)o0).updateRememberedValue(object0);
        }
        if(transition0.isSeeking()) {
            object0 = transition0.getCurrentState();
        }
        int v2 = v >> 3 & 0x70;
        return TransitionKt.createChildTransitionInternal(transition0, q0.invoke(object0, ((s)o0), v2), q0.invoke(transition0.getTargetState(), ((s)o0), v2), s, ((s)o0), v & 14 | v << 6 & 0x1C00);
    }

    public static final Transition createChildTransitionInternal(Transition transition0, Object object0, Object object1, String s, o o0, int v) {
        int v1 = v & 14 ^ 6;
        boolean z = true;
        boolean z1 = v1 > 4 && ((s)o0).changed(transition0) || (v & 6) == 4;
        Object object2 = ((s)o0).rememberedValue();
        if(z1 || object2 == o.Companion.getEmpty()) {
            object2 = new Transition(new b0(object0), transition0, transition0.getLabel() + " > " + s);
            ((s)o0).updateRememberedValue(object2);
        }
        if((v1 <= 4 || !((s)o0).changed(transition0)) && (v & 6) != 4) {
            z = false;
        }
        boolean z2 = ((s)o0).changed(((Transition)object2));
        Object object3 = ((s)o0).rememberedValue();
        if((z2 | z) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new l(transition0, ((Transition)object2)) {
                final Transition $this_createChildTransitionInternal;
                final Transition $transition;

                {
                    this.$this_createChildTransitionInternal = transition0;
                    this.$transition = transition1;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    this.$this_createChildTransitionInternal.addTransition$animation_core_release(this.$transition);
                    return new y0(this.$this_createChildTransitionInternal, this.$transition);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object3);
        }
        EffectsKt.DisposableEffect(((Transition)object2), ((l)object3), ((s)o0), 0);
        if(transition0.isSeeking()) {
            ((Transition)object2).seek(object0, object1, transition0.getLastSeekedTimeNanos$animation_core_release());
            return (Transition)object2;
        }
        ((Transition)object2).updateTarget$animation_core_release(object1);
        ((Transition)object2).setSeeking$animation_core_release(false);
        return (Transition)object2;
    }

    public static final t0 createDeferredAnimation(Transition transition0, F0 f00, String s, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            s = "DeferredAnimation";
        }
        int v2 = v & 14 ^ 6;
        boolean z = true;
        boolean z1 = v2 > 4 && ((s)o0).changed(transition0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = new t0(transition0, f00, s);
            ((s)o0).updateRememberedValue(object0);
        }
        if((v2 <= 4 || !((s)o0).changed(transition0)) && (v & 6) != 4) {
            z = false;
        }
        boolean z2 = ((s)o0).changedInstance(((t0)object0));
        Object object1 = ((s)o0).rememberedValue();
        if((z2 | z) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new l(transition0, ((t0)object0)) {
                final t0 $lazyAnim;
                final Transition $this_createDeferredAnimation;

                {
                    this.$this_createDeferredAnimation = transition0;
                    this.$lazyAnim = t00;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    return new z0(this.$this_createDeferredAnimation, this.$lazyAnim);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.DisposableEffect(((t0)object0), ((l)object1), ((s)o0), 0);
        if(transition0.isSeeking()) {
            ((t0)object0).setupSeeking$animation_core_release();
        }
        return (t0)object0;
    }

    public static final a2 createTransitionAnimation(Transition transition0, Object object0, Object object1, H h0, F0 f00, String s, o o0, int v) {
        int v1 = v & 14 ^ 6;
        boolean z = true;
        boolean z1 = v1 > 4 && ((s)o0).changed(transition0) || (v & 6) == 4;
        Object object2 = ((s)o0).rememberedValue();
        if(z1 || object2 == o.Companion.getEmpty()) {
            w0 w00 = new w0(transition0, object0, h.createZeroVectorFrom(f00, object1), f00, s);
            ((s)o0).updateRememberedValue(w00);
            object2 = w00;
        }
        if(transition0.isSeeking()) {
            ((w0)object2).updateInitialAndTargetValue$animation_core_release(object0, object1, h0);
        }
        else {
            ((w0)object2).updateTargetValue$animation_core_release(object1, h0);
        }
        if((v1 <= 4 || !((s)o0).changed(transition0)) && (v & 6) != 4) {
            z = false;
        }
        boolean z2 = ((s)o0).changed(((w0)object2));
        Object object3 = ((s)o0).rememberedValue();
        if((z2 | z) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new l(transition0, ((w0)object2)) {
                final Transition $this_createTransitionAnimation;
                final w0 $transitionAnimation;

                {
                    this.$this_createTransitionAnimation = transition0;
                    this.$transitionAnimation = w00;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    this.$this_createTransitionAnimation.addAnimation$animation_core_release(this.$transitionAnimation);
                    return new A0(this.$this_createTransitionAnimation, this.$transitionAnimation);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object3);
        }
        EffectsKt.DisposableEffect(((w0)object2), ((l)object3), ((s)o0), 0);
        return (w0)object2;
    }

    public static final SnapshotStateObserver getSeekableStateObserver() {
        return (SnapshotStateObserver)TransitionKt.b.getValue();
    }

    public static final Transition rememberTransition(D0 d00, String s, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            s = null;
        }
        int v2 = v & 14 ^ 6;
        boolean z = true;
        boolean z1 = v2 > 4 && ((s)o0).changed(d00) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = new Transition(d00, s);
            ((s)o0).updateRememberedValue(object0);
        }
        if(d00 instanceof SeekableTransitionState) {
            ((s)o0).startReplaceGroup(1030413636);
            Object object1 = d00.getCurrentState();
            Object object2 = d00.getTargetState();
            if((v2 <= 4 || !((s)o0).changed(d00)) && (v & 6) != 4) {
                z = false;
            }
            Object object3 = ((s)o0).rememberedValue();
            if(z || object3 == o.Companion.getEmpty()) {
                object3 = new p(d00, null) {
                    final D0 $transitionState;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$transitionState = d00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.animation.core.TransitionKt.rememberTransition.1.1(this.$transitionState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.animation.core.TransitionKt.rememberTransition.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        D0 d01;
                        b b0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                ((SeekableTransitionState)this.$transitionState).observeTotalDuration$animation_core_release();
                                b0 = ((SeekableTransitionState)this.$transitionState).getCompositionContinuationMutex$animation_core_release();
                                D0 d00 = this.$transitionState;
                                this.L$0 = b0;
                                this.L$1 = d00;
                                this.label = 1;
                                if(b0.lock(null, this) == object1) {
                                    return object1;
                                }
                                d01 = d00;
                                break;
                            }
                            case 1: {
                                d01 = (D0)this.L$1;
                                b0 = (b)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        try {
                            ((SeekableTransitionState)d01).setComposedTargetState$animation_core_release(d01.getTargetState());
                            kotlinx.coroutines.r r0 = ((SeekableTransitionState)d01).getCompositionContinuation$animation_core_release();
                            if(r0 != null) {
                                r0.resumeWith(Result.constructor-impl(d01.getTargetState()));
                            }
                            ((SeekableTransitionState)d01).setCompositionContinuation$animation_core_release(null);
                        }
                        catch(Throwable throwable0) {
                            b0.unlock(null);
                            throw throwable0;
                        }
                        b0.unlock(null);
                        return L.INSTANCE;
                    }
                };
                ((s)o0).updateRememberedValue(object3);
            }
            EffectsKt.LaunchedEffect(object1, object2, ((p)object3), ((s)o0), 0);
        }
        else {
            ((s)o0).startReplaceGroup(1030875195);
            ((Transition)object0).animateTo$animation_core_release(d00.getTargetState(), ((s)o0), 0);
        }
        ((s)o0).endReplaceGroup();
        boolean z2 = ((s)o0).changed(((Transition)object0));
        Object object4 = ((s)o0).rememberedValue();
        if(z2 || object4 == o.Companion.getEmpty()) {
            object4 = new l(((Transition)object0)) {
                final Transition $transition;

                {
                    this.$transition = transition0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    return new B0(this.$transition);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object4);
        }
        EffectsKt.DisposableEffect(((Transition)object0), ((l)object4), ((s)o0), 0);
        return (Transition)object0;
    }

    @kotlin.f
    public static final Transition updateTransition(b0 b00, String s, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            s = null;
        }
        return TransitionKt.rememberTransition(b00, s, o0, v & 0x7E, 0);
    }

    public static final Transition updateTransition(Object object0, String s, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            s = null;
        }
        Object object1 = ((s)o0).rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = new Transition(object0, s);
            ((s)o0).updateRememberedValue(object1);
        }
        ((Transition)object1).animateTo$animation_core_release(object0, ((s)o0), v & 8 | 0x30 | v & 14);
        Object object2 = ((s)o0).rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = new l(((Transition)object1)) {
                final Transition $transition;

                {
                    this.$transition = transition0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    return new C0(this.$transition);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.DisposableEffect(((Transition)object1), ((l)object2), ((s)o0), 54);
        return (Transition)object1;
    }
}

