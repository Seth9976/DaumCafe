package net.daum.android.cafe.v5.presentation.screen.home;

import O7.a;
import U7.l;
import U7.p;
import androidx.compose.material3.W2;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.s;
import dev.chrisbanes.haze.h;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class HomeStateKt {
    public static final o rememberHomeState-T042LqI(W2 w20, h h0, long v, boolean z, boolean z1, l l0, androidx.compose.runtime.o o0, int v1) {
        A.checkNotNullParameter(w20, "topAppBarState");
        A.checkNotNullParameter(h0, "hazeState");
        A.checkNotNullParameter(l0, "onTopThemeChanged");
        boolean z2 = true;
        int v2 = ((v1 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(h0)) && (v1 & 0x30) != 0x20 ? 0 : 1;
        int v3 = ((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(w20)) && (v1 & 6) != 4 ? 0 : 1;
        int v4 = ((0xE000 & v1 ^ 0x6000) <= 0x4000 || !((s)o0).changed(z1)) && (v1 & 0x6000) != 0x4000 ? 0 : 1;
        Object object0 = ((s)o0).rememberedValue();
        if((v2 | v3 | v4) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            o o1 = new o(h0, w20, v, z, z1, null);
            ((s)o0).updateRememberedValue(o1);
            object0 = o1;
        }
        Boolean boolean0 = Boolean.valueOf(((o)object0).isNavThemeNight());
        if(((0x70000 & v1 ^ 0x30000) <= 0x20000 || !((s)o0).changed(l0)) && (v1 & 0x30000) != 0x20000) {
            z2 = false;
        }
        boolean z3 = ((s)o0).changed(((o)object0));
        Object object1 = ((s)o0).rememberedValue();
        if((z3 | z2) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object1 = new p(l0, ((o)object0), null) {
                final o $homeState;
                final l $onTopThemeChanged;
                int label;

                {
                    this.$onTopThemeChanged = l0;
                    this.$homeState = o0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.home.HomeStateKt.rememberHomeState.1.1(this.$onTopThemeChanged, this.$homeState, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.home.HomeStateKt.rememberHomeState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    Boolean boolean0 = a.boxBoolean(this.$homeState.isNavThemeNight());
                    this.$onTopThemeChanged.invoke(boolean0);
                    return L.INSTANCE;
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(boolean0, ((p)object1), ((s)o0), 0);
        return (o)object0;
    }
}

