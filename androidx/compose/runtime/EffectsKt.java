package androidx.compose.runtime;

import U7.a;
import U7.l;
import U7.p;
import java.util.Arrays;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.D;
import kotlinx.coroutines.M0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.P0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class EffectsKt {
    public static final a0 a;

    static {
        EffectsKt.a = new a0();
    }

    @f
    public static final void DisposableEffect(l l0, o o0, int v) {
        throw new IllegalStateException("DisposableEffect must provide one or more \'key\' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.");
    }

    public static final void DisposableEffect(Object object0, l l0, o o0, int v) {
        boolean z = ((s)o0).changed(object0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == o.Companion.getEmpty()) {
            object1 = new X(l0);
            ((s)o0).updateRememberedValue(object1);
        }
        X x0 = (X)object1;
    }

    public static final void DisposableEffect(Object object0, Object object1, l l0, o o0, int v) {
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(object1);
        Object object2 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new X(l0);
            ((s)o0).updateRememberedValue(object2);
        }
        X x0 = (X)object2;
    }

    public static final void DisposableEffect(Object object0, Object object1, Object object2, l l0, o o0, int v) {
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(object1);
        boolean z2 = ((s)o0).changed(object2);
        Object object3 = ((s)o0).rememberedValue();
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new X(l0);
            ((s)o0).updateRememberedValue(object3);
        }
        X x0 = (X)object3;
    }

    public static final void DisposableEffect(Object[] arr_object, l l0, o o0, int v) {
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        boolean z = false;
        for(int v1 = 0; v1 < arr_object1.length; ++v1) {
            z |= ((s)o0).changed(arr_object1[v1]);
        }
        if(z || ((s)o0).rememberedValue() == o.Companion.getEmpty()) {
            ((s)o0).updateRememberedValue(new X(l0));
        }
    }

    @f
    public static final void LaunchedEffect(p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xCFFE54A5);
        if((v & 1) != 0 || !((s)o1).getSkipping()) {
            throw new IllegalStateException("LaunchedEffect must provide one or more \'key\' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
        }
        ((s)o1).skipToGroupEnd();
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, v) {
                final int $$changed;
                final p $block;

                {
                    this.$block = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    EffectsKt.LaunchedEffect(this.$block, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void LaunchedEffect(Object object0, p p0, o o0, int v) {
        m m0 = ((s)o0).getApplyCoroutineContext();
        boolean z = ((s)o0).changed(object0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == o.Companion.getEmpty()) {
            object1 = new p0(m0, p0);
            ((s)o0).updateRememberedValue(object1);
        }
        p0 p00 = (p0)object1;
    }

    public static final void LaunchedEffect(Object object0, Object object1, p p0, o o0, int v) {
        m m0 = ((s)o0).getApplyCoroutineContext();
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(object1);
        Object object2 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new p0(m0, p0);
            ((s)o0).updateRememberedValue(object2);
        }
        p0 p00 = (p0)object2;
    }

    public static final void LaunchedEffect(Object object0, Object object1, Object object2, p p0, o o0, int v) {
        m m0 = ((s)o0).getApplyCoroutineContext();
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(object1);
        boolean z2 = ((s)o0).changed(object2);
        Object object3 = ((s)o0).rememberedValue();
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new p0(m0, p0);
            ((s)o0).updateRememberedValue(object3);
        }
        p0 p00 = (p0)object3;
    }

    public static final void LaunchedEffect(Object[] arr_object, p p0, o o0, int v) {
        m m0 = ((s)o0).getApplyCoroutineContext();
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        boolean z = false;
        for(int v1 = 0; v1 < arr_object1.length; ++v1) {
            z |= ((s)o0).changed(arr_object1[v1]);
        }
        if(z || ((s)o0).rememberedValue() == o.Companion.getEmpty()) {
            ((s)o0).updateRememberedValue(new p0(m0, p0));
        }
    }

    public static final void SideEffect(a a0, o o0, int v) {
        ((s)o0).recordSideEffect(a0);
    }

    public static final V createCompositionCoroutineScope(m m0, o o0) {
        M0 m00 = N0.Key;
        if(m0.get(m00) != null) {
            D d0 = Q0.Job$default(null, 1, null);
            ((P0)d0).completeExceptionally(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
            return W.CoroutineScope(((P0)d0));
        }
        m m1 = ((s)o0).getApplyCoroutineContext();
        return W.CoroutineScope(m1.plus(Q0.Job(((N0)m1.get(m00)))).plus(m0));
    }

    public static final V rememberCoroutineScope(a a0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            a0 = androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1.INSTANCE;
        }
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = new I(EffectsKt.createCompositionCoroutineScope(((m)a0.invoke()), ((s)o0)));
            ((s)o0).updateRememberedValue(object0);
        }
        return ((I)object0).getCoroutineScope();

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1 extends Lambda implements a {
            public static final androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1 INSTANCE;

            static {
                androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1.INSTANCE = new androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1();
            }

            public androidx.compose.runtime.EffectsKt.rememberCoroutineScope.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final EmptyCoroutineContext invoke() {
                return EmptyCoroutineContext.INSTANCE;
            }
        }

    }
}

