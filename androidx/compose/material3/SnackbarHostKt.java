package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.n;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;

public abstract class SnackbarHostKt {
    public static final void SnackbarHost(SnackbarHostState snackbarHostState0, w w0, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x1BAACC01);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(snackbarHostState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 4) != 0) {
                q0 = V.INSTANCE.getLambda-1$material3_release();
            }
            p2 p20 = snackbarHostState0.getCurrentSnackbarData();
            n n0 = (n)((s)o1).consume(CompositionLocalsKt.getLocalAccessibilityManager());
            boolean z = ((s)o1).changed(p20);
            boolean z1 = ((s)o1).changedInstance(n0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(p20, n0, null) {
                    final n $accessibilityManager;
                    final p2 $currentSnackbarData;
                    int label;

                    {
                        this.$currentSnackbarData = p20;
                        this.$accessibilityManager = n0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.SnackbarHostKt.SnackbarHost.1.1(this.$currentSnackbarData, this.$accessibilityManager, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
                    }

                    public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                        return ((androidx.compose.material3.SnackbarHostKt.SnackbarHost.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                p2 p20 = this.$currentSnackbarData;
                                if(p20 != null) {
                                    long v = SnackbarHostKt.toMillis(((t2)((s2)p20).getVisuals()).getDuration(), ((t2)((s2)this.$currentSnackbarData).getVisuals()).getActionLabel() != null, this.$accessibilityManager);
                                    this.label = 1;
                                    if(DelayKt.delay(v, this) == object1) {
                                        return object1;
                                    }
                                    ((s2)this.$currentSnackbarData).dismiss();
                                    return L.INSTANCE;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                ((s2)this.$currentSnackbarData).dismiss();
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(p20, ((p)object0), ((s)o1), 0);
            SnackbarHostKt.a(snackbarHostState0.getCurrentSnackbarData(), w0, q0, ((s)o1), v2 & 0x3F0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(snackbarHostState0, w0, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final SnackbarHostState $hostState;
                final w $modifier;
                final q $snackbar;

                {
                    this.$hostState = snackbarHostState0;
                    this.$modifier = w0;
                    this.$snackbar = q0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SnackbarHostKt.SnackbarHost(this.$hostState, this.$modifier, this.$snackbar, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(p2 p20, w w0, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xB185AB60);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(p20) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new E0();
                s0.updateRememberedValue(object0);
            }
            s0.startReplaceGroup(0xB516941D);
            if(!A.areEqual(p20, ((E0)object0).getCurrent())) {
                ((E0)object0).setCurrent(p20);
                List list0 = ((E0)object0).getItems();
                ArrayList arrayList0 = new ArrayList(list0.size());
                int v3 = list0.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    arrayList0.add(((p2)((D0)list0.get(v4)).getKey()));
                }
                List list1 = s0.toMutableList(arrayList0);
                if(!list1.contains(p20)) {
                    list1.add(p20);
                }
                ((E0)object0).getItems().clear();
                List list2 = i0.a.fastFilterNotNull(list1);
                Collection collection0 = ((E0)object0).getItems();
                int v5 = list2.size();
                for(int v6 = 0; v6 < v5; ++v6) {
                    p2 p21 = (p2)list2.get(v6);
                    collection0.add(new D0(p21, b.rememberComposableLambda(0x9D5F8A3B, true, new SnackbarHostKt.FadeInFadeOutWithScale.1.1(p21, p20, list1, ((E0)object0)), s0, 54)));
                }
                List list3 = (List)collection0;
            }
            s0.endReplaceGroup();
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p0);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            ((E0)object0).setScope(k.getCurrentRecomposeScope(s0, 0));
            s0.startReplaceGroup(1748085441);
            List list4 = ((E0)object0).getItems();
            int v8 = list4.size();
            for(int v9 = 0; v9 < v8; ++v9) {
                D0 d00 = (D0)list4.get(v9);
                p2 p22 = (p2)d00.component1();
                s0.startMovableGroup(1201076541, p22);
                d00.component2().invoke(b.rememberComposableLambda(0xBC53A981, true, new SnackbarHostKt.FadeInFadeOutWithScale.2.1.1(q0, p22), s0, 54), s0, 6);
                s0.endMovableGroup();
            }
            boolean z = !z.B(s0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SnackbarHostKt.FadeInFadeOutWithScale.3(p20, w1, q0, v, v1));
        }
    }

    public static final void access$FadeInFadeOutWithScale(p2 p20, w w0, q q0, o o0, int v, int v1) {
        SnackbarHostKt.a(p20, w0, q0, o0, v, v1);
    }

    public static final a2 access$animatedOpacity(e e0, boolean z, U7.a a0, o o0, int v, int v1) {
        if((v1 & 4) != 0) {
            a0 = SnackbarHostKt.animatedOpacity.1.INSTANCE;
        }
        Object object0 = ((s)o0).rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = androidx.compose.animation.core.a.Animatable$default((z ? 0.0f : 1.0f), 0.0f, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        Boolean boolean0 = Boolean.valueOf(z);
        boolean z1 = ((s)o0).changedInstance(((Animatable)object0));
        int v2 = 0;
        boolean z2 = (v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(z) || (v & 0x30) == 0x20;
        boolean z3 = ((s)o0).changedInstance(e0);
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(a0) || (v & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object1 = ((s)o0).rememberedValue();
        if((z1 | z2 | z3 | v2) != 0 || object1 == n0.getEmpty()) {
            SnackbarHostKt.animatedOpacity.2.1 snackbarHostKt$animatedOpacity$2$10 = new SnackbarHostKt.animatedOpacity.2.1(((Animatable)object0), z, e0, a0, null);
            ((s)o0).updateRememberedValue(snackbarHostKt$animatedOpacity$2$10);
            object1 = snackbarHostKt$animatedOpacity$2$10;
        }
        EffectsKt.LaunchedEffect(boolean0, ((p)object1), ((s)o0), v >> 3 & 14);
        return ((Animatable)object0).asState();
    }

    public static final a2 access$animatedScale(e e0, boolean z, o o0, int v) {
        Object object0 = ((s)o0).rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = androidx.compose.animation.core.a.Animatable$default((z ? 0.8f : 1.0f), 0.0f, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        Boolean boolean0 = Boolean.valueOf(z);
        boolean z1 = ((s)o0).changedInstance(((Animatable)object0));
        boolean z2 = (v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(z) || (v & 0x30) == 0x20;
        boolean z3 = ((s)o0).changedInstance(e0);
        Object object1 = ((s)o0).rememberedValue();
        if((z1 | z2 | z3) != 0 || object1 == n0.getEmpty()) {
            object1 = new SnackbarHostKt.animatedScale.1.1(((Animatable)object0), z, e0, null);
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(boolean0, ((p)object1), ((s)o0), v >> 3 & 14);
        return ((Animatable)object0).asState();
    }

    public static final long toMillis(SnackbarDuration snackbarDuration0, boolean z, n n0) {
        switch(r2.$EnumSwitchMapping$0[snackbarDuration0.ordinal()]) {
            case 1: {
                return n0 == null ? 0x7FFFFFFFFFFFFFFFL : ((androidx.compose.ui.platform.p)n0).calculateRecommendedTimeoutMillis(0x7FFFFFFFFFFFFFFFL, true, true, z);
            }
            case 2: {
                return n0 == null ? 10000L : ((androidx.compose.ui.platform.p)n0).calculateRecommendedTimeoutMillis(10000L, true, true, z);
            }
            case 3: {
                return n0 == null ? 4000L : ((androidx.compose.ui.platform.p)n0).calculateRecommendedTimeoutMillis(4000L, true, true, z);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

