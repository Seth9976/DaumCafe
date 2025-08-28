package androidx.compose.animation;

import U7.l;
import U7.q;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public interface AnimatedVisibilityScope {
    static w access$animateEnterExit$jd(AnimatedVisibilityScope animatedVisibilityScope0, w w0, x x0, A a0, String s) {
        return animatedVisibilityScope0.super.animateEnterExit(w0, x0, a0, s);
    }

    // 去混淆评级： 低(20)
    default w animateEnterExit(w w0, x x0, A a0, String s) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l(a0, s) {
            final x $enter$inlined;
            final A $exit$inlined;
            final String $label$inlined;

            {
                this.$enter$inlined = x0;
                this.$exit$inlined = a0;
                this.$label$inlined = s;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("animateEnterExit");
                n00.getProperties().set("enter", this.$enter$inlined);
                n00.getProperties().set("exit", this.$exit$inlined);
                n00.getProperties().set("label", this.$label$inlined);
            }
        }, new q(x0, a0, s) {
            final x $enter;
            final A $exit;
            final String $label;

            {
                AnimatedVisibilityScope.this = animatedVisibilityScope0;
                this.$enter = x0;
                this.$exit = a0;
                this.$label = s;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(1840112047);
                w w1 = w0.then(EnterExitTransitionKt.createModifier(AnimatedVisibilityScope.this.getTransition(), this.$enter, this.$exit, null, this.$label, ((s)o0), 0, 4));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(x0, a0, s) {
            final x $enter;
            final A $exit;
            final String $label;

            {
                AnimatedVisibilityScope.this = animatedVisibilityScope0;
                this.$enter = x0;
                this.$exit = a0;
                this.$label = s;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(1840112047);
                w w1 = w0.then(EnterExitTransitionKt.createModifier(AnimatedVisibilityScope.this.getTransition(), this.$enter, this.$exit, null, this.$label, ((s)o0), 0, 4));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }

    static w animateEnterExit$default(AnimatedVisibilityScope animatedVisibilityScope0, w w0, x x0, A a0, String s, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateEnterExit");
        }
        if((v & 1) != 0) {
            x0 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null);
        }
        if((v & 2) != 0) {
            a0 = EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null);
        }
        if((v & 4) != 0) {
            s = "animateEnterExit";
        }
        return animatedVisibilityScope0.animateEnterExit(w0, x0, a0, s);
    }

    Transition getTransition();
}

