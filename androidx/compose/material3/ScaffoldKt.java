package androidx.compose.material3;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.material3.internal.K;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class ScaffoldKt {
    public static final float a;

    static {
        ScaffoldKt.a = 16.0f;
    }

    public static final void Scaffold-TvnljyQ(w w0, p p0, p p1, p p2, p p3, int v, long v1, long v2, p1 p10, q q0, o o0, int v3, int v4) {
        long v11;
        long v10;
        p p7;
        p p6;
        p p5;
        p p4;
        p1 p12;
        int v9;
        w w1;
        long v14;
        int v13;
        p p11_1;
        p p10_1;
        p p9;
        p p8;
        long v12;
        w w2;
        int v8;
        p1 p11;
        int v7;
        int v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xB74F930F);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v3) == 0) {
            if((v4 & 0x40) == 0) {
                v6 = v4 & 0x20;
                v7 = ((s)o1).changed(v1) ? 0x100000 : 0x80000;
            }
            else {
                v6 = v4 & 0x20;
                v7 = 0x80000;
            }
            v5 |= v7;
        }
        else {
            v6 = v4 & 0x20;
        }
        if((v3 & 0xC00000) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(v2) ? 0x400000 : 0x800000);
        }
        if((v3 & 0x6000000) == 0) {
            if((v4 & 0x100) == 0) {
                p11 = p10;
                v8 = ((s)o1).changed(p11) ? 0x4000000 : 0x2000000;
            }
            else {
                p11 = p10;
                v8 = 0x2000000;
            }
            v5 |= v8;
        }
        else {
            p11 = p10;
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v5) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                p8 = (v4 & 2) == 0 ? p0 : S.INSTANCE.getLambda-1$material3_release();
                p9 = (v4 & 4) == 0 ? p1 : S.INSTANCE.getLambda-2$material3_release();
                p11_1 = (v4 & 8) == 0 ? p2 : S.INSTANCE.getLambda-3$material3_release();
                p10_1 = (v4 & 16) == 0 ? p3 : S.INSTANCE.getLambda-4$material3_release();
                v13 = v6 == 0 ? v : C0.Companion.getEnd-ERTFSPs();
                if((v4 & 0x40) == 0) {
                    v12 = v1;
                }
                else {
                    v5 &= 0xFFC7FFFF;
                    v12 = W0.INSTANCE.getColorScheme(((s)o1), 6).getBackground-0d7_KjU();
                }
                if((v4 & 0x80) == 0) {
                    v14 = v2;
                }
                else {
                    v14 = I.contentColorFor-ek8zF_U(v12, ((s)o1), v5 >> 18 & 14);
                    v5 &= 0xFE3FFFFF;
                }
                if((v4 & 0x100) != 0) {
                    p11 = Q1.INSTANCE.getContentWindowInsets(((s)o1), 6);
                    v5 &= 0xF1FFFFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 0x40) != 0) {
                    v5 &= 0xFFC7FFFF;
                }
                if((v4 & 0x80) != 0) {
                    v5 &= 0xFE3FFFFF;
                }
                if((v4 & 0x100) != 0) {
                    v5 &= 0xF1FFFFFF;
                }
                w2 = w0;
                v12 = v1;
                p8 = p0;
                p9 = p1;
                p10_1 = p3;
                p11_1 = p2;
                v13 = v;
                v14 = v2;
            }
            ((s)o1).endDefaults();
            int v15 = 0xE000000 & v5 ^ 0x6000000;
            boolean z = v15 > 0x4000000 && ((s)o1).changed(p11) || (v5 & 0x6000000) == 0x4000000;
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new K(p11);
                ((s)o1).updateRememberedValue(object0);
            }
            boolean z1 = ((s)o1).changed(((K)object0));
            boolean z2 = v15 > 0x4000000 && ((s)o1).changed(p11) || (0x6000000 & v5) == 0x4000000;
            Object object1 = ((s)o1).rememberedValue();
            if((z2 | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new l(((K)object0), p11) {
                    final p1 $contentWindowInsets;
                    final K $safeInsets;

                    {
                        this.$safeInsets = k0;
                        this.$contentWindowInsets = p10;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((p1)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(p1 p10) {
                        p1 p11 = t1.exclude(this.$contentWindowInsets, p10);
                        this.$safeInsets.setInsets(p11);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            SurfaceKt.Surface-T9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(w2, ((l)object1)), null, v12, v14, 0.0f, 0.0f, null, b.rememberComposableLambda(0x8A07B92A, true, new p(v13, p8, q0, p11_1, p10_1, ((K)object0), p9) {
                final p $bottomBar;
                final q $content;
                final p $floatingActionButton;
                final int $floatingActionButtonPosition;
                final K $safeInsets;
                final p $snackbarHost;
                final p $topBar;

                {
                    this.$floatingActionButtonPosition = v;
                    this.$topBar = p0;
                    this.$content = q0;
                    this.$snackbarHost = p1;
                    this.$floatingActionButton = p2;
                    this.$safeInsets = k0;
                    this.$bottomBar = p3;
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
                    ScaffoldKt.access$ScaffoldLayout-FMILGgc(this.$floatingActionButtonPosition, this.$topBar, this.$content, this.$snackbarHost, this.$floatingActionButton, this.$safeInsets, this.$bottomBar, o0, 0);
                }
            }, ((s)o1), 54), ((s)o1), v5 >> 12 & 0x380 | 0xC00000 | v5 >> 12 & 0x1C00, 0x72);
            w1 = w2;
            p4 = p8;
            p5 = p9;
            p6 = p10_1;
            v9 = v13;
            v11 = v14;
            p12 = p11;
            p7 = p11_1;
            v10 = v12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v9 = v;
            p12 = p11;
            p4 = p0;
            p5 = p1;
            p6 = p3;
            p7 = p2;
            v10 = v1;
            v11 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, p4, p5, p7, p6, v9, v10, v11, p12, q0, v3, v4) {
                final int $$changed;
                final int $$default;
                final p $bottomBar;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final p1 $contentWindowInsets;
                final p $floatingActionButton;
                final int $floatingActionButtonPosition;
                final w $modifier;
                final p $snackbarHost;
                final p $topBar;

                {
                    this.$modifier = w0;
                    this.$topBar = p0;
                    this.$bottomBar = p1;
                    this.$snackbarHost = p2;
                    this.$floatingActionButton = p3;
                    this.$floatingActionButtonPosition = v;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$contentWindowInsets = p10;
                    this.$content = q0;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ScaffoldKt.Scaffold-TvnljyQ(this.$modifier, this.$topBar, this.$bottomBar, this.$snackbarHost, this.$floatingActionButton, this.$floatingActionButtonPosition, this.$containerColor, this.$contentColor, this.$contentWindowInsets, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void access$ScaffoldLayout-FMILGgc(int v, p p0, q q0, p p1, p p2, p1 p10, p p3, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xC5DADE7A);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changed(p10) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(p3) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 0x1C00) == 0x800 ? 1 : 0) | ((0x70000 & v2) == 0x20000 ? 1 : 0) | ((0xE000 & v2) == 0x4000 ? 1 : 0) | ((v2 & 14) == 4 ? 1 : 0) | ((0x380000 & v2) == 0x100000 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new ScaffoldKt.ScaffoldLayout.1.1(p0, p1, p2, v, p10, p3, q0);
                ((s)o1).updateRememberedValue(object0);
            }
            SubcomposeLayoutKt.SubcomposeLayout(null, ((p)object0), ((s)o1), 0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ScaffoldKt.ScaffoldLayout.2(v, p0, q0, p1, p2, p10, p3, v1));
        }
    }

    public static final float access$getFabSpacing$p() {
        return ScaffoldKt.a;
    }
}

