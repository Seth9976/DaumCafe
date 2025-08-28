package androidx.compose.material3;

import G.D;
import O.c;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import android.content.res.Configuration;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.PredictiveBackHandlerKt;
import androidx.compose.animation.A;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.f;
import androidx.compose.animation.x;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.material3.internal.K;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.F;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import g0.j;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

public abstract class SearchBar_androidKt {
    public static final TextFieldColors a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final E0 j;
    public static final E0 k;
    public static final E0 l;
    public static final x m;
    public static final A n;

    static {
        SearchBar_androidKt.a = new TextFieldColors(b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), new W(b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), null), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), b0.Companion.getUnspecified-0d7_KjU(), null);
        SearchBar_androidKt.b = j.constructor-impl(SearchBarDefaults.INSTANCE.getInputFieldHeight-D9Ej5fM() / 2.0f);
        SearchBar_androidKt.c = 240.0f;
        SearchBar_androidKt.d = 360.0f;
        SearchBar_androidKt.e = 720.0f;
        SearchBar_androidKt.f = 8.0f;
        SearchBar_androidKt.g = 4.0f;
        SearchBar_androidKt.h = 8.0f;
        SearchBar_androidKt.i = 24.0f;
        androidx.compose.animation.core.x x0 = D.INSTANCE.getEasingEmphasizedDecelerateCubicBezier();
        androidx.compose.animation.core.x x1 = new androidx.compose.animation.core.x(0.0f, 1.0f, 0.0f, 1.0f);
        E0 e00 = f.tween(600, 100, x0);
        SearchBar_androidKt.j = e00;
        E0 e01 = f.tween(350, 100, x1);
        SearchBar_androidKt.k = e01;
        SearchBar_androidKt.l = f.tween$default(350, 0, x1, 2, null);
        E0 e02 = f.tween(600, 100, x0);
        E0 e03 = f.tween(350, 100, x1);
        SearchBar_androidKt.m = EnterExitTransitionKt.fadeIn$default(e00, 0.0f, 2, null).plus(EnterExitTransitionKt.expandVertically$default(e02, null, false, null, 14, null));
        SearchBar_androidKt.n = EnterExitTransitionKt.fadeOut$default(e01, 0.0f, 2, null).plus(EnterExitTransitionKt.shrinkVertically$default(e03, null, false, null, 14, null));
    }

    public static final void DockedSearchBar-EQC0FA8(p p0, boolean z, l l0, w w0, w1 w10, S1 s10, float f, float f1, q q0, o o0, int v, int v1) {
        S1 s11;
        w1 w11;
        w w1;
        float f3;
        float f2;
        float f5;
        S1 s12;
        w1 w12;
        w w2;
        float f4;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1209217899);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o1).changed(s10) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 8) == 0 ? w0 : w.Companion;
                if((v1 & 16) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = SearchBarDefaults.INSTANCE.getDockedShape(((s)o1), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    s12 = s10;
                }
                else {
                    s12 = SearchBarDefaults.INSTANCE.colors-dgg9oW8(0L, 0L, ((s)o1), 0x180, 3);
                    v2 &= 0xFFF8FFFF;
                }
                f4 = (v1 & 0x40) == 0 ? f : SearchBarDefaults.INSTANCE.getTonalElevation-D9Ej5fM();
                f5 = (v1 & 0x80) == 0 ? f1 : SearchBarDefaults.INSTANCE.getShadowElevation-D9Ej5fM();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                f4 = f;
                w2 = w0;
                w12 = w10;
                s12 = s10;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            long v3 = I.contentColorFor-ek8zF_U(s12.getContainerColor-0d7_KjU(), ((s)o1), 0);
            boolean z1 = true;
            SurfaceKt.Surface-T9BRK9s(SizeKt.width-3ABfNKs(F.zIndex(w2, 1.0f), SearchBar_androidKt.d), w12, s12.getContainerColor-0d7_KjU(), v3, f4, f5, null, b.rememberComposableLambda(0x345C6870, true, new p(p0, z, s12, q0) {
                final S1 $colors;
                final q $content;
                final boolean $expanded;
                final p $inputField;

                {
                    this.$inputField = p0;
                    this.$expanded = z;
                    this.$colors = s10;
                    this.$content = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    p p0 = this.$inputField;
                    boolean z = this.$expanded;
                    S1 s10 = this.$colors;
                    q q0 = this.$content;
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w0 = n.materializeModifier(((s)o0), w.Companion);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    Updater.set-impl(((s)o1), w0, f1.getSetModifier());
                    p0.invoke(((s)o0), 0);
                    androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(-1743690306, true, new q(q0) {
                        final S1 $colors;
                        final q $content;

                        {
                            this.$colors = s10;
                            this.$content = q0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((AnimatedVisibilityScope)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, o o0, int v) {
                            s s0 = (s)o0;
                            float f = j.constructor-impl(((Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenHeightDp);
                            boolean z = s0.changed(f);
                            Object object0 = s0.rememberedValue();
                            if(z || object0 == o.Companion.getEmpty()) {
                                object0 = j.box-impl(f * 0.666667f);
                                s0.updateRememberedValue(object0);
                            }
                            float f1 = ((j)object0).unbox-impl();
                            boolean z1 = s0.changed(f1);
                            Object object1 = s0.rememberedValue();
                            if(z1 || object1 == o.Companion.getEmpty()) {
                                object1 = j.box-impl(((j)B.coerceAtMost(j.box-impl(SearchBar_androidKt.getDockedExpandedTableMinHeight()), j.box-impl(f1))).unbox-impl());
                                s0.updateRememberedValue(object1);
                            }
                            float f2 = ((j)object1).unbox-impl();
                            w w0 = SizeKt.heightIn-VpY3zN4(w.Companion, f2, f1);
                            S1 s10 = this.$colors;
                            q q0 = this.$content;
                            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s0, 0);
                            int v1 = k.getCurrentCompositeKeyHash(s0, 0);
                            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                            w w1 = n.materializeModifier(s0, w0);
                            androidx.compose.ui.node.f f4 = androidx.compose.ui.node.g.Companion;
                            a a0 = f4.getConstructor();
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
                            p p0 = z.e(f4, s0, n00, s0, f3);
                            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v1)) {
                                z.w(v1, s0, v1, p0);
                            }
                            Updater.set-impl(s0, w1, f4.getSetModifier());
                            DividerKt.HorizontalDivider-9IZ8Weo(null, 0.0f, s10.getDividerColor-0d7_KjU(), s0, 0, 3);
                            q0.invoke(H.INSTANCE, s0, 6);
                            s0.endNode();
                        }
                    }, ((s)o0), 54);
                    AnimatedVisibilityKt.AnimatedVisibility(H.INSTANCE, z, null, SearchBar_androidKt.access$getDockedEnterTransition$p(), SearchBar_androidKt.access$getDockedExitTransition$p(), null, a1, ((s)o0), 1600518, 18);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v2 >> 9 & 0x70 | 0xC00000 | 0xE000 & v2 >> 6 | v2 >> 6 & 0x70000, 0x40);
            if((v2 & 0x380) != 0x100) {
                z1 = false;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new a(l0) {
                    final l $onExpandedChange;

                    {
                        this.$onExpandedChange = l0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$onExpandedChange.invoke(Boolean.FALSE);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            BackHandlerKt.BackHandler(z, ((a)object0), ((s)o1), v2 >> 3 & 14, 0);
            w1 = w2;
            w11 = w12;
            f2 = f4;
            s11 = s12;
            f3 = f5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f2 = f;
            f3 = f1;
            w1 = w0;
            w11 = w10;
            s11 = s10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, z, l0, w1, w11, s11, f2, f3, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final S1 $colors;
                final q $content;
                final boolean $expanded;
                final p $inputField;
                final w $modifier;
                final l $onExpandedChange;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;

                {
                    this.$inputField = p0;
                    this.$expanded = z;
                    this.$onExpandedChange = l0;
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$colors = s10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$content = q0;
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
                    SearchBar_androidKt.DockedSearchBar-EQC0FA8(this.$inputField, this.$expanded, this.$onExpandedChange, this.$modifier, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public static final void DockedSearchBar-eWTbjVg(String s, l l0, l l1, boolean z, l l2, w w0, boolean z1, p p0, p p1, p p2, w1 w10, S1 s10, float f, float f1, androidx.compose.foundation.interaction.o o0, q q0, o o1, int v, int v1, int v2) {
        androidx.compose.foundation.interaction.o o3;
        float f3;
        float f2;
        S1 s11;
        w1 w11;
        p p5;
        p p4;
        p p3;
        boolean z2;
        w w1;
        androidx.compose.foundation.interaction.o o4;
        int v8;
        float f5;
        float f4;
        S1 s12;
        w1 w12;
        p p8;
        p p7;
        p p6;
        boolean z3;
        int v3;
        o o2 = ((s)o1).startRestartGroup(0x4D6DFFC5);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(s) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(l1) ? 0x100 : 0x80);
        }
        int v4 = 0x400;
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v5 = 0x2000;
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        int v6 = 0x10000;
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o2).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x20000000 : 0x10000000);
        }
        int v7 = (v1 & 6) == 0 ? v1 | ((v2 & 0x400) != 0 || !((s)o2).changed(w10) ? 2 : 4) : v1;
        if((v1 & 0x30) == 0) {
            v7 |= ((v2 & 0x800) != 0 || !((s)o2).changed(s10) ? 16 : 0x20);
        }
        if((v2 & 0x1000) != 0) {
            v7 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v7 |= (((s)o2).changed(f) ? 0x100 : 0x80);
        }
        if((v2 & 0x2000) != 0) {
            v7 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            if(((s)o2).changed(f1)) {
                v4 = 0x800;
            }
            v7 |= v4;
        }
        if((v2 & 0x4000) != 0) {
            v7 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            if(((s)o2).changed(o0)) {
                v5 = 0x4000;
            }
            v7 |= v5;
        }
        if((0x8000 & v2) != 0) {
            v7 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            if(((s)o2).changedInstance(q0)) {
                v6 = 0x20000;
            }
            v7 |= v6;
        }
        if((306783379 & v3) != 306783378 || (74899 & v7) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v2 & 0x20) == 0 ? w0 : w.Companion;
                z3 = (v2 & 0x40) == 0 ? z1 : true;
                p6 = (v2 & 0x80) == 0 ? p0 : null;
                p7 = (v2 & 0x100) == 0 ? p1 : null;
                p8 = (v2 & 0x200) == 0 ? p2 : null;
                if((v2 & 0x400) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = SearchBarDefaults.INSTANCE.getDockedShape(((s)o2), 6);
                    v7 &= -15;
                }
                if((v2 & 0x800) == 0) {
                    s12 = s10;
                }
                else {
                    s12 = SearchBarDefaults.INSTANCE.colors-dgg9oW8(0L, 0L, ((s)o2), 0x180, 3);
                    v7 &= 0xFFFFFF8F;
                }
                f4 = (v2 & 0x1000) == 0 ? f : SearchBarDefaults.INSTANCE.getTonalElevation-D9Ej5fM();
                f5 = (v2 & 0x2000) == 0 ? f1 : SearchBarDefaults.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v2 & 0x4000) == 0) {
                    v8 = v7;
                    o4 = o0;
                }
                else {
                    v8 = v7;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x400) != 0) {
                    v7 &= -15;
                }
                if((v2 & 0x800) != 0) {
                    v7 &= 0xFFFFFF8F;
                }
                w1 = w0;
                z3 = z1;
                p6 = p0;
                p7 = p1;
                p8 = p2;
                w12 = w10;
                s12 = s10;
                f4 = f;
                f5 = f1;
                v8 = v7;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            SearchBar_androidKt.DockedSearchBar-EQC0FA8(b.rememberComposableLambda(-303118761, true, new p(s12, s, l0, l1, z, l2, z3, p6, p7, p8, o4) {
                final boolean $active;
                final S1 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $leadingIcon;
                final l $onActiveChange;
                final l $onQueryChange;
                final l $onSearch;
                final p $placeholder;
                final String $query;
                final p $trailingIcon;

                {
                    this.$colors = s10;
                    this.$query = s;
                    this.$onQueryChange = l0;
                    this.$onSearch = l1;
                    this.$active = z;
                    this.$onActiveChange = l2;
                    this.$enabled = z1;
                    this.$placeholder = p0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$interactionSource = o0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    SearchBarDefaults.INSTANCE.InputField(this.$query, this.$onQueryChange, this.$onSearch, this.$active, this.$onActiveChange, w0, this.$enabled, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$colors.getInputFieldColors(), this.$interactionSource, o0, 0x30000, 0x180, 0);
                }
            }, ((s)o2), 54), z, l2, w1, w12, s12, f4, f5, q0, ((s)o2), 6 | v3 >> 6 & 0x70 | v3 >> 6 & 0x380 | v3 >> 6 & 0x1C00 | 0xE000 & v8 << 12 | 0x70000 & v8 << 12 | 0x380000 & v8 << 12 | v8 << 12 & 0x1C00000 | v8 << 9 & 0xE000000, 0);
            p4 = p7;
            o3 = o4;
            f2 = f4;
            w11 = w12;
            s11 = s12;
            z2 = z3;
            f3 = f5;
            p3 = p6;
            p5 = p8;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            p3 = p0;
            p4 = p1;
            p5 = p2;
            w11 = w10;
            s11 = s10;
            f2 = f;
            f3 = f1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, l0, l1, z, l2, w1, z2, p3, p4, p5, w11, s11, f2, f3, o3, q0, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final boolean $active;
                final S1 $colors;
                final q $content;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $leadingIcon;
                final w $modifier;
                final l $onActiveChange;
                final l $onQueryChange;
                final l $onSearch;
                final p $placeholder;
                final String $query;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;
                final p $trailingIcon;

                {
                    this.$query = s;
                    this.$onQueryChange = l0;
                    this.$onSearch = l1;
                    this.$active = z;
                    this.$onActiveChange = l2;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$placeholder = p0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = s10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$interactionSource = o0;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SearchBar_androidKt.DockedSearchBar-eWTbjVg(this.$query, this.$onQueryChange, this.$onSearch, this.$active, this.$onActiveChange, this.$modifier, this.$enabled, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public static final void SearchBar-WuY5d9Q(String s, l l0, l l1, boolean z, l l2, w w0, boolean z1, p p0, p p1, p p2, w1 w10, S1 s10, float f, float f1, p1 p10, androidx.compose.foundation.interaction.o o0, q q0, o o1, int v, int v1, int v2) {
        androidx.compose.foundation.interaction.o o3;
        p1 p11;
        float f3;
        float f2;
        S1 s11;
        w1 w11;
        p p5;
        p p4;
        p p3;
        boolean z2;
        w w1;
        p1 p12;
        int v8;
        androidx.compose.foundation.interaction.o o4;
        float f5;
        float f4;
        S1 s12;
        w1 w12;
        p p8;
        p p7;
        p p6;
        boolean z3;
        p1 p13;
        boolean z5;
        int v3;
        o o2 = ((s)o1).startRestartGroup(1001512593);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(s) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(l1) ? 0x100 : 0x80);
        }
        int v4 = 0x400;
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v5 = 0x2000;
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        int v6 = 0x20000;
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o2).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x20000000 : 0x10000000);
        }
        int v7 = (v1 & 6) == 0 ? v1 | ((v2 & 0x400) != 0 || !((s)o2).changed(w10) ? 2 : 4) : v1;
        if((v1 & 0x30) == 0) {
            v7 |= ((v2 & 0x800) != 0 || !((s)o2).changed(s10) ? 16 : 0x20);
        }
        if((v2 & 0x1000) != 0) {
            v7 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v7 |= (((s)o2).changed(f) ? 0x100 : 0x80);
        }
        if((v2 & 0x2000) != 0) {
            v7 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            if(((s)o2).changed(f1)) {
                v4 = 0x800;
            }
            v7 |= v4;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 0x4000) == 0 && ((s)o2).changed(p10)) {
                v5 = 0x4000;
            }
            v7 |= v5;
        }
        if((0x8000 & v2) != 0) {
            v7 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            if(!((s)o2).changed(o0)) {
                v6 = 0x10000;
            }
            v7 |= v6;
        }
        if((v2 & 0x10000) != 0) {
            v7 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v7 |= (((s)o2).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((306783379 & v3) != 306783378 || (0x92493 & v7) != 0x92492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v2 & 0x20) == 0 ? w0 : w.Companion;
                boolean z4 = (v2 & 0x40) == 0 ? z1 : true;
                p6 = (v2 & 0x80) == 0 ? p0 : null;
                p8 = (v2 & 0x200) == 0 ? p2 : null;
                if((v2 & 0x400) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = SearchBarDefaults.INSTANCE.getInputFieldShape(((s)o2), 6);
                    v7 &= -15;
                }
                if((v2 & 0x800) == 0) {
                    s12 = s10;
                }
                else {
                    s12 = SearchBarDefaults.INSTANCE.colors-dgg9oW8(0L, 0L, ((s)o2), 0x180, 3);
                    v7 &= 0xFFFFFF8F;
                }
                f4 = (v2 & 0x1000) == 0 ? f : SearchBarDefaults.INSTANCE.getTonalElevation-D9Ej5fM();
                f5 = (v2 & 0x2000) == 0 ? f1 : SearchBarDefaults.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v2 & 0x4000) == 0) {
                    z5 = z4;
                    p13 = p10;
                }
                else {
                    z5 = z4;
                    p13 = SearchBarDefaults.INSTANCE.getWindowInsets(((s)o2), 6);
                    v7 &= 0xFFFF1FFF;
                }
                p7 = (v2 & 0x100) == 0 ? p1 : null;
                if((0x8000 & v2) == 0) {
                    o4 = o0;
                    v8 = v7;
                }
                else {
                    v8 = v7;
                    o4 = null;
                }
                p12 = p13;
                z3 = z5;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x400) != 0) {
                    v7 &= -15;
                }
                if((v2 & 0x800) != 0) {
                    v7 &= 0xFFFFFF8F;
                }
                if((v2 & 0x4000) != 0) {
                    v7 &= 0xFFFF1FFF;
                }
                w1 = w0;
                z3 = z1;
                p6 = p0;
                p7 = p1;
                p8 = p2;
                w12 = w10;
                s12 = s10;
                f4 = f;
                f5 = f1;
                o4 = o0;
                v8 = v7;
                p12 = p10;
            }
            ((s)o2).endDefaults();
            SearchBar_androidKt.SearchBar-Y92LkZI(b.rememberComposableLambda(0xBAF89FB1, true, new p(s12, s, l0, l1, z, l2, z3, p6, p7, p8, o4) {
                final boolean $active;
                final S1 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $leadingIcon;
                final l $onActiveChange;
                final l $onQueryChange;
                final l $onSearch;
                final p $placeholder;
                final String $query;
                final p $trailingIcon;

                {
                    this.$colors = s10;
                    this.$query = s;
                    this.$onQueryChange = l0;
                    this.$onSearch = l1;
                    this.$active = z;
                    this.$onActiveChange = l2;
                    this.$enabled = z1;
                    this.$placeholder = p0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$interactionSource = o0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                    SearchBarDefaults.INSTANCE.InputField(this.$query, this.$onQueryChange, this.$onSearch, this.$active, this.$onActiveChange, w0, this.$enabled, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$colors.getInputFieldColors(), this.$interactionSource, o0, 0x30000, 0x180, 0);
                }
            }, ((s)o2), 54), z, l2, w1, w12, s12, f4, f5, p12, q0, ((s)o2), 6 | v3 >> 6 & 0x70 | v3 >> 6 & 0x380 | v3 >> 6 & 0x1C00 | 0xE000 & v8 << 12 | 0x70000 & v8 << 12 | 0x380000 & v8 << 12 | 0x1C00000 & v8 << 12 | v8 << 12 & 0xE000000 | v8 << 9 & 0x70000000, 0);
            p11 = p12;
            f2 = f4;
            o3 = o4;
            w11 = w12;
            s11 = s12;
            z2 = z3;
            p4 = p7;
            f3 = f5;
            p3 = p6;
            p5 = p8;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            p3 = p0;
            p4 = p1;
            p5 = p2;
            w11 = w10;
            s11 = s10;
            f2 = f;
            f3 = f1;
            p11 = p10;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, l0, l1, z, l2, w1, z2, p3, p4, p5, w11, s11, f2, f3, p11, o3, q0, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final boolean $active;
                final S1 $colors;
                final q $content;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $leadingIcon;
                final w $modifier;
                final l $onActiveChange;
                final l $onQueryChange;
                final l $onSearch;
                final p $placeholder;
                final String $query;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;
                final p $trailingIcon;
                final p1 $windowInsets;

                {
                    this.$query = s;
                    this.$onQueryChange = l0;
                    this.$onSearch = l1;
                    this.$active = z;
                    this.$onActiveChange = l2;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$placeholder = p0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$shape = w10;
                    this.$colors = s10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$windowInsets = p10;
                    this.$interactionSource = o0;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SearchBar_androidKt.SearchBar-WuY5d9Q(this.$query, this.$onQueryChange, this.$onSearch, this.$active, this.$onActiveChange, this.$modifier, this.$enabled, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$windowInsets, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void SearchBar-Y92LkZI(p p0, boolean z, l l0, w w0, w1 w10, S1 s10, float f, float f1, p1 p10, q q0, o o0, int v, int v1) {
        w w1;
        S1 s11;
        w1 w11;
        float f4;
        p1 p11;
        float f3;
        int v5;
        Animatable animatable0;
        Boolean boolean1;
        s s0;
        int v3;
        S1 s12;
        w1 w12;
        p1 p12;
        w w2;
        S1 s13;
        w1 w13;
        float f2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x561B9AC9);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o1).changed(s10) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
            f2 = f;
        }
        else if((v & 0x180000) == 0) {
            f2 = f;
            v2 |= (((s)o1).changed(f2) ? 0x100000 : 0x80000);
        }
        else {
            f2 = f;
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= ((v1 & 0x100) != 0 || !((s)o1).changed(p10) ? 0x2000000 : 0x4000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 8) == 0 ? w0 : w.Companion;
                if((v1 & 16) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = SearchBarDefaults.INSTANCE.getInputFieldShape(((s)o1), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    s13 = s10;
                }
                else {
                    s13 = SearchBarDefaults.INSTANCE.colors-dgg9oW8(0L, 0L, ((s)o1), 0x180, 3);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    f2 = SearchBarDefaults.INSTANCE.getTonalElevation-D9Ej5fM();
                }
                float f5 = (v1 & 0x80) == 0 ? f1 : SearchBarDefaults.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v1 & 0x100) == 0) {
                    w2 = w3;
                    p12 = p10;
                    v3 = v2;
                }
                else {
                    w2 = w3;
                    v3 = v2 & 0xF1FFFFFF;
                    p12 = SearchBarDefaults.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                w12 = w13;
                f4 = f2;
                f3 = f5;
                s12 = s13;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x100) != 0) {
                    v2 &= 0xF1FFFFFF;
                }
                w2 = w0;
                f3 = f1;
                p12 = p10;
                f4 = f2;
                w12 = w10;
                s12 = s10;
                v3 = v2;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = androidx.compose.animation.core.a.Animatable$default((z ? 1.0f : 0.0f), 0.0f, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = U0.mutableFloatStateOf(NaNf);
                ((s)o1).updateRememberedValue(object1);
            }
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = androidx.compose.runtime.S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object2);
            }
            Object object3 = ((s)o1).rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = androidx.compose.runtime.S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object3);
            }
            Boolean boolean0 = Boolean.valueOf(z);
            boolean z1 = ((s)o1).changedInstance(((Animatable)object0));
            boolean z2 = true;
            Object object4 = ((s)o1).rememberedValue();
            if((z1 | (v3 & 0x70) == 0x20) != 0 || object4 == n0.getEmpty()) {
                boolean1 = boolean0;
                animatable0 = (Animatable)object0;
                androidx.compose.material3.SearchBar_androidKt.SearchBar.1.1 searchBar_androidKt$SearchBar$1$10 = new p(((Animatable)object0), z, ((z0)object1), ((D0)object2), ((D0)object3), null) {
                    final Animatable $animationProgress;
                    final D0 $currentBackEvent;
                    final boolean $expanded;
                    final z0 $finalBackProgress;
                    final D0 $firstBackEvent;
                    int label;

                    {
                        this.$animationProgress = animatable0;
                        this.$expanded = z;
                        this.$finalBackProgress = z00;
                        this.$firstBackEvent = d00;
                        this.$currentBackEvent = d01;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.SearchBar_androidKt.SearchBar.1.1(this.$animationProgress, this.$expanded, this.$finalBackProgress, this.$firstBackEvent, this.$currentBackEvent, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.SearchBar_androidKt.SearchBar.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        androidx.compose.animation.core.H h0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                float f = 0.0f;
                                if(Float.compare(((Number)this.$animationProgress.getValue()).floatValue(), 0.0f) <= 0 || ((Number)this.$animationProgress.getValue()).floatValue() >= 1.0f) {
                                    h0 = this.$expanded ? SearchBar_androidKt.access$getAnimationEnterFloatSpec$p() : SearchBar_androidKt.access$getAnimationExitFloatSpec$p();
                                }
                                else {
                                    h0 = SearchBar_androidKt.access$getAnimationPredictiveBackExitFloatSpec$p();
                                }
                                if(this.$expanded) {
                                    f = 1.0f;
                                }
                                if(((Number)this.$animationProgress.getValue()).floatValue() != f) {
                                    this.label = 1;
                                    if(Animatable.animateTo$default(this.$animationProgress, O7.a.boxFloat(f), h0, null, null, this, 12, null) == object1) {
                                        return object1;
                                    }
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
                        if(!this.$expanded) {
                            this.$finalBackProgress.setFloatValue(NaNf);
                            this.$firstBackEvent.setValue(null);
                            this.$currentBackEvent.setValue(null);
                        }
                        return L.INSTANCE;
                    }
                };
                s0 = (s)o1;
                object4 = searchBar_androidKt$SearchBar$1$10;
                s0.updateRememberedValue(object4);
            }
            else {
                s0 = (s)o1;
                boolean1 = boolean0;
                animatable0 = (Animatable)object0;
            }
            int v4 = v3 >> 3 & 14;
            EffectsKt.LaunchedEffect(boolean1, ((p)object4), s0, v4);
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new MutatorMutex();
                s0.updateRememberedValue(object5);
            }
            boolean z3 = s0.changedInstance(animatable0);
            if((v3 & 0x380) != 0x100) {
                z2 = false;
            }
            Object object6 = s0.rememberedValue();
            if((z3 | z2) != 0 || object6 == n0.getEmpty()) {
                v5 = v3;
                object6 = new p(((MutatorMutex)object5), ((z0)object1), animatable0, l0, ((D0)object2), ((D0)object3), null) {
                    final Animatable $animationProgress;
                    final D0 $currentBackEvent;
                    final z0 $finalBackProgress;
                    final D0 $firstBackEvent;
                    final MutatorMutex $mutatorMutex;
                    final l $onExpandedChange;
                    Object L$0;
                    int label;

                    {
                        this.$mutatorMutex = mutatorMutex0;
                        this.$finalBackProgress = z00;
                        this.$animationProgress = animatable0;
                        this.$onExpandedChange = l0;
                        this.$firstBackEvent = d00;
                        this.$currentBackEvent = d01;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.material3.SearchBar_androidKt.SearchBar.2.1(this.$mutatorMutex, this.$finalBackProgress, this.$animationProgress, this.$onExpandedChange, this.$firstBackEvent, this.$currentBackEvent, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((h)object0), ((d)object1));
                    }

                    public final Object invoke(h h0, d d0) {
                        return ((androidx.compose.material3.SearchBar_androidKt.SearchBar.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.material3.SearchBar_androidKt.SearchBar.2.1.1 searchBar_androidKt$SearchBar$2$1$10 = new l(((h)this.L$0), this.$animationProgress, this.$onExpandedChange, this.$firstBackEvent, this.$currentBackEvent, null) {
                                    final Animatable $animationProgress;
                                    final D0 $currentBackEvent;
                                    final z0 $finalBackProgress;
                                    final D0 $firstBackEvent;
                                    final l $onExpandedChange;
                                    final h $progress;
                                    int label;

                                    {
                                        this.$finalBackProgress = z00;
                                        this.$progress = h0;
                                        this.$animationProgress = animatable0;
                                        this.$onExpandedChange = l0;
                                        this.$firstBackEvent = d00;
                                        this.$currentBackEvent = d01;
                                        super(1, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(d d0) {
                                        return new androidx.compose.material3.SearchBar_androidKt.SearchBar.2.1.1(this.$finalBackProgress, this.$progress, this.$animationProgress, this.$onExpandedChange, this.$firstBackEvent, this.$currentBackEvent, d0);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        return this.invoke(((d)object0));
                                    }

                                    public final Object invoke(d d0) {
                                        return ((androidx.compose.material3.SearchBar_androidKt.SearchBar.2.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                try {
                                                    this.$finalBackProgress.setFloatValue(NaNf);
                                                    T1 t10 = new T1(this.$firstBackEvent, this.$currentBackEvent, this.$animationProgress);
                                                    this.label = 1;
                                                    if(this.$progress.collect(t10, this) == object1) {
                                                        return object1;
                                                    label_9:
                                                        r.throwOnFailure(object0);
                                                    }
                                                    float f = ((Number)this.$animationProgress.getValue()).floatValue();
                                                    this.$finalBackProgress.setFloatValue(f);
                                                    this.$onExpandedChange.invoke(O7.a.boxBoolean(false));
                                                    return L.INSTANCE;
                                                }
                                                catch(CancellationException unused_ex) {
                                                    goto label_14;
                                                }
                                            }
                                            case 1: {
                                                goto label_9;
                                            label_14:
                                                this.label = 2;
                                                if(Animatable.animateTo$default(this.$animationProgress, O7.a.boxFloat(1.0f), SearchBar_androidKt.access$getAnimationPredictiveBackExitFloatSpec$p(), null, null, this, 12, null) == object1) {
                                                    return object1;
                                                }
                                                this.$finalBackProgress.setFloatValue(NaNf);
                                                this.$firstBackEvent.setValue(null);
                                                this.$currentBackEvent.setValue(null);
                                                return L.INSTANCE;
                                            }
                                            case 2: {
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        r.throwOnFailure(object0);
                                        this.$finalBackProgress.setFloatValue(NaNf);
                                        this.$firstBackEvent.setValue(null);
                                        this.$currentBackEvent.setValue(null);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return MutatorMutex.mutate$default(this.$mutatorMutex, null, searchBar_androidKt$SearchBar$2$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
                };
                s0.updateRememberedValue(object6);
            }
            else {
                v5 = v3;
            }
            PredictiveBackHandlerKt.PredictiveBackHandler(z, ((p)object6), s0, v4, 0);
            SearchBar_androidKt.SearchBarImpl-j1jLAyQ(animatable0, ((z0)object1), ((D0)object2), ((D0)object3), w2, p0, w12, s12, f4, f3, p12, q0, s0, Animatable.$stable | 0xDB0 | 0xE000 & v5 << 3 | v5 << 15 & 0x70000 | 0x380000 & v5 << 6 | 0x1C00000 & v5 << 6 | 0xE000000 & v5 << 6 | v5 << 6 & 0x70000000, v5 >> 24 & 0x7E, 0);
            w1 = w2;
            w11 = w12;
            s11 = s12;
            p11 = p12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f3 = f1;
            p11 = p10;
            f4 = f2;
            w11 = w10;
            s11 = s10;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, z, l0, w1, w11, s11, f4, f3, p11, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final S1 $colors;
                final q $content;
                final boolean $expanded;
                final p $inputField;
                final w $modifier;
                final l $onExpandedChange;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$inputField = p0;
                    this.$expanded = z;
                    this.$onExpandedChange = l0;
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$colors = s10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$windowInsets = p10;
                    this.$content = q0;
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
                    SearchBar_androidKt.SearchBar-Y92LkZI(this.$inputField, this.$expanded, this.$onExpandedChange, this.$modifier, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SearchBarImpl-j1jLAyQ(Animatable animatable0, z0 z00, D0 d00, D0 d01, w w0, p p0, w1 w10, S1 s10, float f, float f1, p1 p10, q q0, o o0, int v, int v1, int v2) {
        w1 w11;
        p1 p11;
        float f3;
        float f2;
        S1 s11;
        w w1;
        w1 w16;
        float f5;
        float f4;
        S1 s12;
        w1 w12;
        w w2;
        w1 w13;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-440333505);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(animatable0) : ((s)o1).changedInstance(animatable0)) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changed(z00) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changed(d00) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(d01) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v & 0x180000) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o1).changed(w10) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o1).changed(s10) ? 0x400000 : 0x800000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x20000000 : 0x10000000);
        }
        int v4 = (v1 & 6) == 0 ? v1 | ((v2 & 0x400) != 0 || !((s)o1).changed(p10) ? 2 : 4) : v1;
        if((v2 & 0x800) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((306783379 & v3) != 306783378 || (v4 & 19) != 18 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v2 & 16) == 0 ? w0 : w.Companion;
                if((v2 & 0x40) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = SearchBarDefaults.INSTANCE.getInputFieldShape(s0, 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    s12 = s10;
                }
                else {
                    s12 = SearchBarDefaults.INSTANCE.colors-dgg9oW8(0L, 0L, s0, 0x180, 3);
                    v3 &= 0xFE3FFFFF;
                }
                f4 = (v2 & 0x100) == 0 ? f : SearchBarDefaults.INSTANCE.getTonalElevation-D9Ej5fM();
                float f6 = (v2 & 0x200) == 0 ? f1 : SearchBarDefaults.INSTANCE.getShadowElevation-D9Ej5fM();
                if((v2 & 0x400) == 0) {
                    w2 = w3;
                    p11 = p10;
                }
                else {
                    w2 = w3;
                    v4 &= -15;
                    p11 = SearchBarDefaults.INSTANCE.getWindowInsets(s0, 6);
                }
                w12 = w13;
                f5 = f6;
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x400) != 0) {
                    v4 &= -15;
                }
                w2 = w0;
                w12 = w10;
                s12 = s10;
                f4 = f;
                f5 = f1;
                p11 = p10;
            }
            s0.endDefaults();
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            w1 w14 = SearchBarDefaults.INSTANCE.getInputFieldShape(s0, 6);
            w1 w15 = SearchBarDefaults.INSTANCE.getFullScreenShape(s0, 6);
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.derivedStateOf(N1.structuralEqualityPolicy(), new a(animatable0) {
                    final Animatable $animationProgress;

                    {
                        this.$animationProgress = animatable0;
                        super(0);
                    }

                    public final Boolean invoke() {
                        return ((Number)this.$animationProgress.getValue()).floatValue() == 1.0f;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s0.updateRememberedValue(object0);
            }
            boolean z = s0.changed(((Boolean)((a2)object0).getValue()).booleanValue());
            boolean z1 = (v3 & 0x380000 ^ 0x180000) > 0x100000 && s0.changed(w12) || (v3 & 0x180000) == 0x100000;
            Object object1 = s0.rememberedValue();
            if((z | z1) != 0 || object1 == n0.getEmpty()) {
                if(kotlin.jvm.internal.A.areEqual(w12, w14)) {
                    w16 = new B.g(new q(e0, animatable0) {
                        final Animatable $animationProgress;
                        final e $density;

                        {
                            this.$density = e0;
                            this.$animationProgress = animatable0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke-12SF9DM(((androidx.compose.ui.graphics.U0)object0), ((O.r)object1).unbox-impl(), ((LayoutDirection)object2));
                            return L.INSTANCE;
                        }

                        public final void invoke-12SF9DM(androidx.compose.ui.graphics.U0 u00, long v, LayoutDirection layoutDirection0) {
                            float f = j.constructor-impl((1.0f - ((Number)this.$animationProgress.getValue()).floatValue()) * SearchBar_androidKt.access$getSearchBarCornerRadius$p());
                            float f1 = this.$density.toPx-0680j_4(f);
                            androidx.compose.ui.graphics.U0.addRoundRect$default(u00, O.p.RoundRect-sniSvfs(O.s.toRect-uvyYCjk(v), c.CornerRadius$default(f1, 0.0f, 2, null)), null, 2, null);
                        }
                    });
                }
                else {
                    w16 = ((Boolean)((a2)object0).getValue()).booleanValue() ? w15 : w12;
                }
                s0.updateRememberedValue(w16);
                object1 = w16;
            }
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(-170534294, true, new p(((w1)object1), s12, f4, f5) {
                final w1 $animatedShape;
                final S1 $colors;
                final float $shadowElevation;
                final float $tonalElevation;

                {
                    this.$animatedShape = w10;
                    this.$colors = s10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    long v1 = I.contentColorFor-ek8zF_U(this.$colors.getContainerColor-0d7_KjU(), o0, 0);
                    SurfaceKt.Surface-T9BRK9s(null, this.$animatedShape, this.$colors.getContainerColor-0d7_KjU(), v1, this.$tonalElevation, this.$shadowElevation, null, T.INSTANCE.getLambda-2$material3_release(), o0, 0xC00000, 65);
                }
            }, s0, 54);
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = N1.derivedStateOf(N1.structuralEqualityPolicy(), new a(animatable0) {
                    final Animatable $animationProgress;

                    {
                        this.$animationProgress = animatable0;
                        super(0);
                    }

                    public final Boolean invoke() {
                        return ((Number)this.$animationProgress.getValue()).floatValue() > 0.0f;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s0.updateRememberedValue(object2);
            }
            s0.startReplaceGroup(-1567201454);
            androidx.compose.runtime.internal.a a1 = ((Boolean)((a2)object2).getValue()).booleanValue() ? b.rememberComposableLambda(0x8CFEAEC, true, new p(animatable0, s12, q0) {
                final Animatable $animationProgress;
                final S1 $colors;
                final q $content;

                {
                    this.$animationProgress = animatable0;
                    this.$colors = s10;
                    this.$content = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    t t0 = w.Companion;
                    boolean z = ((s)o0).changedInstance(this.$animationProgress);
                    Animatable animatable0 = this.$animationProgress;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final Animatable $animationProgress;

                            {
                                this.$animationProgress = animatable0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                ((q1)x00).setAlpha(((Number)this.$animationProgress.getValue()).floatValue());
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    w w0 = w0.graphicsLayer(t0, ((l)object0));
                    S1 s10 = this.$colors;
                    q q0 = this.$content;
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((s)o0), 0);
                    int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !kotlin.jvm.internal.A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    DividerKt.HorizontalDivider-9IZ8Weo(null, 0.0f, s10.getDividerColor-0d7_KjU(), ((s)o0), 0, 3);
                    q0.invoke(H.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, s0, 54) : null;
            s0.endReplaceGroup();
            SearchBar_androidKt.a(animatable0, z00, d00, d01, w2, p11, p0, a0, a1, s0, v4 << 15 & 0x70000 | (Animatable.$stable | 0xC00000 | v3 & 14 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0xE000 & v3) | v3 << 3 & 0x380000);
            f3 = f5;
            f2 = f4;
            w1 = w2;
            s11 = s12;
            w11 = w12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s11 = s10;
            f2 = f;
            f3 = f1;
            p11 = p10;
            w11 = w10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(animatable0, z00, d00, d01, w1, p0, w11, s11, f2, f3, p11, q0, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final Animatable $animationProgress;
                final S1 $colors;
                final q $content;
                final D0 $currentBackEvent;
                final z0 $finalBackProgress;
                final D0 $firstBackEvent;
                final p $inputField;
                final w $modifier;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;
                final p1 $windowInsets;

                {
                    this.$animationProgress = animatable0;
                    this.$finalBackProgress = z00;
                    this.$firstBackEvent = d00;
                    this.$currentBackEvent = d01;
                    this.$modifier = w0;
                    this.$inputField = p0;
                    this.$shape = w10;
                    this.$colors = s10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$windowInsets = p10;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SearchBar_androidKt.SearchBarImpl-j1jLAyQ(this.$animationProgress, this.$finalBackProgress, this.$firstBackEvent, this.$currentBackEvent, this.$modifier, this.$inputField, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$windowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void a(Animatable animatable0, z0 z00, D0 d00, D0 d01, w w0, p1 p10, p p0, p p1, p p2, o o0, int v) {
        int v3;
        s s0;
        o o1 = ((s)o0).startRestartGroup(0x42C90FC);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(animatable0) : ((s)o1).changedInstance(animatable0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z00) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(d00) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(d01) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(w0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(p10) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(p2) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v1) != 0x2492492 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new K(null, 1, null);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = F.zIndex(w0, 1.0f);
            Object object1 = ((s)o1).rememberedValue();
            if((v1 & 0x70000) == 0x20000 || object1 == n0.getEmpty()) {
                object1 = new SearchBar_androidKt.SearchBarLayout.1.1(((K)object0), p10);
                ((s)o1).updateRememberedValue(object1);
            }
            w w2 = WindowInsetsPaddingKt.consumeWindowInsets(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(w1, ((l)object1)), p10);
            int v2 = (v1 & 14) == 4 || (v1 & 8) != 0 && ((s)o1).changedInstance(animatable0) ? 1 : 0;
            Object object2 = ((s)o1).rememberedValue();
            if((v2 | ((v1 & 0x1C00) == 0x800 ? 1 : 0) | ((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 0x380) == 0x100 ? 1 : 0)) != 0 || object2 == n0.getEmpty()) {
                v3 = v1;
                s0 = (s)o1;
                SearchBar_androidKt.SearchBarLayout.2.1 searchBar_androidKt$SearchBarLayout$2$10 = new SearchBar_androidKt.SearchBarLayout.2.1(animatable0, ((K)object0), d01, z00, d00);
                s0.updateRememberedValue(searchBar_androidKt$SearchBarLayout$2$10);
                object2 = searchBar_androidKt$SearchBarLayout$2$10;
            }
            else {
                s0 = (s)o1;
                v3 = v1;
            }
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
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
            p p3 = z.e(f1, s0, ((n0)object2), s0, f0);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p3);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            t t0 = w.Companion;
            w w4 = P.layoutId(t0, "Surface");
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), true);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p4 = z.e(f1, s0, n00, s0, f2);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p4);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            p1.invoke(s0, ((int)(v3 >> 21 & 14)));
            s0.endNode();
            w w6 = P.layoutId(t0, "InputField");
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), true);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, w6);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p5 = z.e(f1, s0, n01, s0, f3);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p5);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            p0.invoke(s0, ((int)(v3 >> 18 & 14)));
            s0.endNode();
            s0.startReplaceGroup(0xBE01B49F);
            if(p2 != null) {
                w w8 = P.layoutId(t0, "Content");
                n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), true);
                int v7 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
                w w9 = n.materializeModifier(s0, w8);
                a a3 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a3);
                }
                else {
                    s0.useNode();
                }
                p p6 = z.e(f1, s0, n02, s0, f4);
                if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v7)) {
                    z.w(v7, s0, v7, p6);
                }
                p2.invoke(s0, B.e.g(f1, s0, w9, 0));
                s0.endNode();
            }
            boolean z = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SearchBar_androidKt.SearchBarLayout.4(animatable0, z00, d00, d01, w0, p10, p0, p1, p2, v));
        }
    }

    public static final void access$SearchBarLayout(Animatable animatable0, z0 z00, D0 d00, D0 d01, w w0, p1 p10, p p0, p p1, p p2, o o0, int v) {
        SearchBar_androidKt.a(animatable0, z00, d00, d01, w0, p10, p0, p1, p2, o0, v);
    }

    public static final float access$calculatePredictiveBackMultiplier(androidx.activity.d d0, float f, float f1) {
        if(d0 != null) {
            if(Float.isNaN(f1)) {
                return 1.0f;
            }
            return f1 <= 0.0f ? 0.0f : f / f1;
        }
        return 0.0f;
    }

    public static final int access$calculatePredictiveBackOffsetX-rOvwMX4(long v, int v1, androidx.activity.d d0, LayoutDirection layoutDirection0, float f, float f1) {
        int v2 = -1;
        if(d0 != null && f1 != 0.0f) {
            int v3 = d0.getSwipeEdge() == 0 ? 1 : -1;
            if(layoutDirection0 == LayoutDirection.Ltr) {
                v2 = 1;
            }
            return W7.d.roundToInt((1.0f - f) * (((float)g0.c.getMaxWidth-impl(v)) * 0.05f - ((float)v1)) * f1 * ((float)v3) * ((float)v2));
        }
        return 0;
    }

    public static final int access$calculatePredictiveBackOffsetY-dzo92Q0(long v, int v1, androidx.activity.d d0, androidx.activity.d d1, int v2, int v3, float f) {
        if(d1 != null && d0 != null && f != 0.0f) {
            float f1 = d0.getTouchY() - d1.getTouchY();
            return W7.d.roundToInt(((float)i0.b.lerp(0, Math.min(Math.max(0, (g0.c.getMaxHeight-impl(v) - v2) / 2 - v1), v3), Math.abs(f1) / ((float)g0.c.getMaxHeight-impl(v)))) * f * Math.signum(f1));
        }
        return 0;
    }

    public static final androidx.compose.animation.core.H access$getAnimationEnterFloatSpec$p() {
        return SearchBar_androidKt.j;
    }

    public static final androidx.compose.animation.core.H access$getAnimationExitFloatSpec$p() {
        return SearchBar_androidKt.k;
    }

    public static final androidx.compose.animation.core.H access$getAnimationPredictiveBackExitFloatSpec$p() {
        return SearchBar_androidKt.l;
    }

    public static final x access$getDockedEnterTransition$p() {
        return SearchBar_androidKt.m;
    }

    public static final A access$getDockedExitTransition$p() {
        return SearchBar_androidKt.n;
    }

    public static final float access$getSearchBarCornerRadius$p() {
        return SearchBar_androidKt.b;
    }

    public static final float access$getSearchBarIconOffsetX$p() {
        return SearchBar_androidKt.g;
    }

    public static final float access$getSearchBarMaxWidth$p() {
        return SearchBar_androidKt.e;
    }

    public static final float access$getSearchBarPredictiveBackMaxOffsetY$p() {
        return SearchBar_androidKt.i;
    }

    public static final float access$getSearchBarPredictiveBackMinMargin$p() {
        return SearchBar_androidKt.h;
    }

    public static final TextFieldColors access$getUnspecifiedTextFieldColors$p() {
        return SearchBar_androidKt.a;
    }

    public static final float getDockedExpandedTableMinHeight() {
        return SearchBar_androidKt.c;
    }

    public static final float getSearchBarMinWidth() {
        return SearchBar_androidKt.d;
    }

    public static final float getSearchBarVerticalPadding() {
        return SearchBar_androidKt.f;
    }
}

