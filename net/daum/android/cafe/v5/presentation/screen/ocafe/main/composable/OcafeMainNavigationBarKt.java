package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import B.e;
import Ca.f;
import U7.a;
import U7.l;
import U7.p;
import Vc.S;
import Vc.i0;
import Vc.l0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.M0;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.O;
import net.daum.android.cafe.v5.presentation.screen.composable.common.TooltipAlignment;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.view.t;
import ud.c;

public abstract class OcafeMainNavigationBarKt {
    public static final void OcafeMainDropdownMenu(boolean z, a a0, l l0, o o0, int v) {
        A.checkNotNullParameter(a0, "onDismissRequest");
        A.checkNotNullParameter(l0, "onMenuAction");
        o o1 = ((s)o0).startRestartGroup(0x584C192B);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            O.CafeDropdownMenu-vd7gRls(null, z, 0.0f, a0, 0L, null, c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0), b.rememberComposableLambda(0x5502481A, true, new S(l0, 6), o1, 54), o1, v1 << 3 & 0x70 | 0xC00000 | v1 << 6 & 0x1C00, 53);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i0(z, a0, l0, v, 1));
        }
    }

    public static final void OcafeMainNavigationBar(t t0, boolean z, boolean z1, boolean z2, float f, l l0, o o0, int v, int v1) {
        boolean z3;
        boolean z4;
        A.checkNotNullParameter(l0, "onNavigationAction");
        o o1 = ((s)o0).startRestartGroup(1698876650);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(z2) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                z4 = (v1 & 8) == 0 ? z2 : net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse();
            }
            else {
                ((s)o1).skipToGroupEnd();
                z4 = z2;
            }
            ((s)o1).endDefaults();
            boolean z5 = ((Boolean)((s)o1).consume(M0.getLocalInspectionMode())).booleanValue();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = Boolean.valueOf(z4 && (z5 || net.daum.android.cafe.util.setting.l.isDev()));
                ((s)o1).updateRememberedValue(object1);
            }
            o0.CafeNavigationBar-zij-EGk(c.INSTANCE.getColors(((s)o1), 6).getTransparent(((s)o1), 0), 0L, null, false, false, true, false, 4.0f, b.rememberComposableLambda(0xF2620BE3, true, new ad.a(l0, ((Boolean)object1).booleanValue(), ((D0)object0), 2), ((s)o1), 54), b.rememberComposableLambda(1587032036, true, new f(z, l0, z1, t0, 3), ((s)o1), 54), b.rememberComposableLambda(0xE12B9EFA, true, new C(f), ((s)o1), 54), ((s)o1), 0x36C30000, 6, 94);
            z3 = z4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z3 = z2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new D(t0, z, z1, z3, f, l0, v, v1));
        }
    }

    public static final void WriteFirstTooltipPopup(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x254EDDEB);
        if(v != 0 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v1 = ((I)object0).getCoroutineScope();
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                ((s)o1).updateRememberedValue(object1);
            }
            Boolean boolean0 = (Boolean)((D0)object1).getValue();
            boolean0.booleanValue();
            boolean z = ((s)o1).changedInstance(v1);
            Object object2 = ((s)o1).rememberedValue();
            if(z || object2 == n0.getEmpty()) {
                object2 = new p(v1, ((D0)object1), null) {
                    final V $scope;
                    final D0 $tooltipVisible$delegate;
                    int label;

                    {
                        this.$scope = v0;
                        this.$tooltipVisible$delegate = d00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt.WriteFirstTooltipPopup.1.1(this.$scope, this.$tooltipVisible$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt.WriteFirstTooltipPopup.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(OcafeMainNavigationBarKt.access$WriteFirstTooltipPopup$lambda$26(this.$tooltipVisible$delegate)) {
                            net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt.WriteFirstTooltipPopup.1.1.1 ocafeMainNavigationBarKt$WriteFirstTooltipPopup$1$1$10 = new p(null) {
                                final D0 $tooltipVisible$delegate;
                                int label;

                                {
                                    this.$tooltipVisible$delegate = d00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt.WriteFirstTooltipPopup.1.1.1(this.$tooltipVisible$delegate, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt.WriteFirstTooltipPopup.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            if(DelayKt.delay(10000L, this) == object1) {
                                                return object1;
                                            }
                                            break;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    OcafeMainNavigationBarKt.access$WriteFirstTooltipPopup$lambda$27(this.$tooltipVisible$delegate, false);
                                    return L.INSTANCE;
                                }
                            };
                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, ocafeMainNavigationBarKt$WriteFirstTooltipPopup$1$1$10, 3, null);
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            EffectsKt.LaunchedEffect(boolean0, ((p)object2), ((s)o1), 0);
            boolean z1 = ((Boolean)((D0)object1).getValue()).booleanValue();
            TooltipAlignment tooltipAlignment0 = TooltipAlignment.BottomCenter;
            Object object3 = ((s)o1).rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = new l0(((D0)object1), 5);
                ((s)o1).updateRememberedValue(object3);
            }
            CafeTooltipPopupKt.CafeAnimatedTooltipPopup-4kj-_NE(z1, null, null, 0L, tooltipAlignment0, ((a)object3), net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.a.INSTANCE.getLambda$1465457775$app_prodRelease(), ((s)o1), 0x1B6000, 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 16));
        }
    }

    public static final boolean access$WriteFirstTooltipPopup$lambda$26(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$WriteFirstTooltipPopup$lambda$27(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }
}

