package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;

public abstract class OcafeDrawerStateKt {
    public static final a rememberOcafeDrawerState(Sc.a a0, o o0, int v) {
        A.checkNotNullParameter(a0, "stateHolder");
        m m0 = (m)((s)o0).consume(CompositionLocalsKt.getLocalFocusManager());
        UserSideMenu userSideMenu0 = (UserSideMenu)a0.getData();
        ((s)o0).startReplaceGroup(0x778B067);
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = new a(m0, null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        boolean z = ((s)o0).changed(((a)object0));
        boolean z1 = ((s)o0).changedInstance(userSideMenu0);
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object1 == n0.getEmpty()) {
            object1 = new p(((a)object0), userSideMenu0, null) {
                final a $state;
                final UserSideMenu $userSideMenu;
                int label;

                {
                    this.$state = a0;
                    this.$userSideMenu = userSideMenu0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1(this.$state, this.$userSideMenu, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            h h0 = j.filterNotNull(new net.daum.android.cafe.v5.presentation.screen.drawer.composable.d(N1.snapshotFlow(new b(this.$state, 0)), this.$state, this.$userSideMenu));
                            c c0 = new c(this.$state);
                            this.label = 1;
                            return h0.collect(c0, this) == object1 ? object1 : L.INSTANCE;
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

                private static final Y invokeSuspend$lambda$0(a a0) {
                    return a0.getQuery();
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(userSideMenu0, ((p)object1), ((s)o0), 0);
        ((s)o0).endReplaceGroup();
        return (a)object0;
    }
}

