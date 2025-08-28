package androidx.compose.material3;

import G.b0;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class SnackbarKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;

    static {
        SnackbarKt.a = 600.0f;
        SnackbarKt.b = 30.0f;
        SnackbarKt.c = 16.0f;
        SnackbarKt.d = 8.0f;
        SnackbarKt.e = 2.0f;
        SnackbarKt.f = 6.0f;
        SnackbarKt.g = 8.0f;
        SnackbarKt.h = 12.0f;
    }

    public static final void Snackbar-eQBnUkQ(w w0, p p0, p p1, boolean z, w1 w10, long v, long v1, long v2, long v3, p p2, o o0, int v4, int v5) {
        long v10;
        long v9;
        long v8;
        boolean z1;
        p p5;
        p p4;
        w w1;
        long v7;
        w1 w11;
        long v14;
        boolean z2;
        p p6;
        w w2;
        long v13;
        long v12;
        long v11;
        w1 w12;
        p p3;
        int v6;
        o o1 = ((s)o0).startRestartGroup(0xB6575B65);
        if((v5 & 1) == 0) {
            v6 = (v4 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v4 : v4;
        }
        else {
            v6 = v4 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
            p3 = p0;
        }
        else if((v4 & 0x30) == 0) {
            p3 = p0;
            v6 |= (((s)o1).changedInstance(p3) ? 0x20 : 16);
        }
        else {
            p3 = p0;
        }
        if((v5 & 4) != 0) {
            v6 |= 0x180;
        }
        else if((v4 & 0x180) == 0) {
            v6 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v4 & 0xC00) == 0) {
            v6 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v4 & 0x6000) == 0) {
            v6 |= ((v5 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v4) == 0) {
            v6 |= ((v5 & 0x20) != 0 || !((s)o1).changed(v) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v4) == 0) {
            v6 |= ((v5 & 0x40) != 0 || !((s)o1).changed(v1) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v4) == 0) {
            v6 |= ((v5 & 0x80) != 0 || !((s)o1).changed(v2) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v4) == 0) {
            v6 |= ((v5 & 0x100) != 0 || !((s)o1).changed(v3) ? 0x2000000 : 0x4000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((v4 & 0x30000000) == 0) {
            v6 |= (((s)o1).changedInstance(p2) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v6) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v4 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v5 & 1) == 0 ? w0 : w.Companion;
                p6 = null;
                if((v5 & 2) != 0) {
                    p3 = null;
                }
                if((v5 & 4) == 0) {
                    p6 = p1;
                }
                z2 = (v5 & 8) == 0 ? z : false;
                if((v5 & 16) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = q2.INSTANCE.getShape(((s)o1), 6);
                    v6 &= 0xFFFF1FFF;
                }
                if((v5 & 0x20) == 0) {
                    v11 = v;
                }
                else {
                    v11 = q2.INSTANCE.getColor(((s)o1), 6);
                    v6 &= 0xFFF8FFFF;
                }
                if((v5 & 0x40) == 0) {
                    v12 = v1;
                }
                else {
                    v12 = q2.INSTANCE.getContentColor(((s)o1), 6);
                    v6 &= 0xFFC7FFFF;
                }
                if((v5 & 0x80) == 0) {
                    v13 = v2;
                }
                else {
                    v13 = q2.INSTANCE.getActionContentColor(((s)o1), 6);
                    v6 &= 0xFE3FFFFF;
                }
                if((v5 & 0x100) == 0) {
                    v14 = v3;
                }
                else {
                    v14 = q2.INSTANCE.getDismissActionContentColor(((s)o1), 6);
                    v6 &= 0xF1FFFFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v5 & 16) != 0) {
                    v6 &= 0xFFFF1FFF;
                }
                if((v5 & 0x20) != 0) {
                    v6 &= 0xFFF8FFFF;
                }
                if((v5 & 0x40) != 0) {
                    v6 &= 0xFFC7FFFF;
                }
                if((v5 & 0x80) != 0) {
                    v6 &= 0xFE3FFFFF;
                }
                if((v5 & 0x100) != 0) {
                    v6 &= 0xF1FFFFFF;
                }
                w12 = w10;
                v11 = v;
                v12 = v1;
                v13 = v2;
                w2 = w0;
                p6 = p1;
                z2 = z;
                v14 = v3;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(w2, w12, v11, v12, 0.0f, b0.INSTANCE.getContainerElevation-D9Ej5fM(), null, b.rememberComposableLambda(0x92F18D2A, true, new p(z2, p3, p2, p6, v13, v14) {
                final p $action;
                final long $actionContentColor;
                final boolean $actionOnNewLine;
                final p $content;
                final p $dismissAction;
                final long $dismissActionContentColor;

                {
                    this.$actionOnNewLine = z;
                    this.$action = p0;
                    this.$content = p1;
                    this.$dismissAction = p2;
                    this.$actionContentColor = v;
                    this.$dismissActionContentColor = v1;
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
                    k0 k00 = a3.getValue(b0.INSTANCE.getSupportingTextFont(), o0, 6);
                    k0 k01 = a3.getValue(b0.INSTANCE.getActionLabelTextFont(), o0, 6);
                    CompositionLocalKt.CompositionLocalProvider(TextKt.getLocalTextStyle().provides(k00), b.rememberComposableLambda(835891690, true, new p(this.$action, this.$content, this.$dismissAction, k01, this.$actionContentColor, this.$dismissActionContentColor) {
                        final p $action;
                        final long $actionContentColor;
                        final boolean $actionOnNewLine;
                        final k0 $actionTextStyle;
                        final p $content;
                        final p $dismissAction;
                        final long $dismissActionContentColor;

                        {
                            this.$actionOnNewLine = z;
                            this.$action = p0;
                            this.$content = p1;
                            this.$dismissAction = p2;
                            this.$actionTextStyle = k00;
                            this.$actionContentColor = v;
                            this.$dismissActionContentColor = v1;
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
                            if(this.$actionOnNewLine && this.$action != null) {
                                ((s)o0).startReplaceGroup(0xCFAD7705);
                                SnackbarKt.access$NewLineButtonSnackbar-kKq0p4A(this.$content, this.$action, this.$dismissAction, this.$actionTextStyle, this.$actionContentColor, this.$dismissActionContentColor, ((s)o0), 0);
                                ((s)o0).endReplaceGroup();
                                return;
                            }
                            ((s)o0).startReplaceGroup(-810701708);
                            SnackbarKt.access$OneRowSnackbar-kKq0p4A(this.$content, this.$action, this.$dismissAction, this.$actionTextStyle, this.$actionContentColor, this.$dismissActionContentColor, ((s)o0), 0);
                            ((s)o0).endReplaceGroup();
                        }
                    }, o0, 54), o0, a1.$stable | 0x30);
                }
            }, ((s)o1), 54), ((s)o1), v6 >> 9 & 0x1C00 | (v6 & 14 | 0xC30000 | v6 >> 9 & 0x70 | v6 >> 9 & 0x380), 80);
            p5 = p6;
            w1 = w2;
            w11 = w12;
            p4 = p3;
            z1 = z2;
            v10 = v13;
            v8 = v11;
            v7 = v14;
            v9 = v12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w11 = w10;
            v7 = v3;
            w1 = w0;
            p4 = p3;
            p5 = p1;
            z1 = z;
            v8 = v;
            v9 = v1;
            v10 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, p4, p5, z1, w11, v8, v9, v10, v7, p2, v4, v5) {
                final int $$changed;
                final int $$default;
                final p $action;
                final long $actionContentColor;
                final boolean $actionOnNewLine;
                final long $containerColor;
                final p $content;
                final long $contentColor;
                final p $dismissAction;
                final long $dismissActionContentColor;
                final w $modifier;
                final w1 $shape;

                {
                    this.$modifier = w0;
                    this.$action = p0;
                    this.$dismissAction = p1;
                    this.$actionOnNewLine = z;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$actionContentColor = v2;
                    this.$dismissActionContentColor = v3;
                    this.$content = p2;
                    this.$$changed = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SnackbarKt.Snackbar-eQBnUkQ(this.$modifier, this.$action, this.$dismissAction, this.$actionOnNewLine, this.$shape, this.$containerColor, this.$contentColor, this.$actionContentColor, this.$dismissActionContentColor, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Snackbar-sDKtq54(p2 p20, w w0, boolean z, w1 w10, long v, long v1, long v2, long v3, long v4, o o0, int v5, int v6) {
        long v17;
        long v16;
        long v15;
        long v14;
        w1 w11;
        boolean z1;
        w w1;
        long v13;
        a a0;
        long v27;
        long v23;
        int v22;
        long v21;
        long v20;
        w1 w12;
        boolean z2;
        w w2;
        long v19;
        long v18;
        long v26;
        long v25;
        long v24;
        int v12;
        long v11;
        int v10;
        int v9;
        int v8;
        int v7;
        o o1 = ((s)o0).startRestartGroup(0x105E641F);
        if((v6 & 1) == 0) {
            v7 = (v5 & 6) == 0 ? (((s)o1).changed(p20) ? 4 : 2) | v5 : v5;
        }
        else {
            v7 = v5 | 6;
        }
        if((v6 & 2) != 0) {
            v7 |= 0x30;
        }
        else if((v5 & 0x30) == 0) {
            v7 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v6 & 4) != 0) {
            v7 |= 0x180;
        }
        else if((v5 & 0x180) == 0) {
            v7 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v5 & 0xC00) == 0) {
            v7 |= ((v6 & 8) != 0 || !((s)o1).changed(w10) ? 0x400 : 0x800);
        }
        if((v5 & 0x6000) == 0) {
            v7 |= ((v6 & 16) != 0 || !((s)o1).changed(v) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v5) == 0) {
            if((v6 & 0x20) == 0) {
                v8 = v7;
                v9 = ((s)o1).changed(v1) ? 0x20000 : 0x10000;
            }
            else {
                v8 = v7;
                v9 = 0x10000;
            }
            v10 = v9 | v8;
        }
        else {
            v10 = v7;
        }
        if((0x180000 & v5) == 0) {
            v10 |= ((v6 & 0x40) != 0 || !((s)o1).changed(v2) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v5) == 0) {
            v10 |= ((v6 & 0x80) != 0 || !((s)o1).changed(v3) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v5) == 0) {
            if((v6 & 0x100) == 0) {
                v11 = v4;
                v12 = ((s)o1).changed(v11) ? 0x4000000 : 0x2000000;
            }
            else {
                v11 = v4;
                v12 = 0x2000000;
            }
            v10 |= v12;
        }
        else {
            v11 = v4;
        }
        if((0x2492493 & v10) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v5 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v6 & 2) == 0 ? w0 : w.Companion;
                z2 = (v6 & 4) == 0 ? z : false;
                if((v6 & 8) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = q2.INSTANCE.getShape(((s)o1), 6);
                    v10 &= 0xFFFFE3FF;
                }
                if((v6 & 16) == 0) {
                    v20 = v;
                }
                else {
                    v20 = q2.INSTANCE.getColor(((s)o1), 6);
                    v10 &= 0xFFFF1FFF;
                }
                if((v6 & 0x20) == 0) {
                    v24 = v1;
                }
                else {
                    v24 = q2.INSTANCE.getContentColor(((s)o1), 6);
                    v10 &= 0xFFF8FFFF;
                }
                if((v6 & 0x40) == 0) {
                    v25 = v2;
                }
                else {
                    v25 = q2.INSTANCE.getActionColor(((s)o1), 6);
                    v10 &= 0xFFC7FFFF;
                }
                if((v6 & 0x80) == 0) {
                    v26 = v3;
                }
                else {
                    v26 = q2.INSTANCE.getActionContentColor(((s)o1), 6);
                    v10 &= 0xFE3FFFFF;
                }
                if((v6 & 0x100) != 0) {
                    v11 = q2.INSTANCE.getDismissActionContentColor(((s)o1), 6);
                    v10 &= 0xF1FFFFFF;
                }
                v19 = v11;
                v22 = v10;
                v18 = v26;
                v21 = v24;
                v23 = v25;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v6 & 8) != 0) {
                    v10 &= 0xFFFFE3FF;
                }
                if((v6 & 16) != 0) {
                    v10 &= 0xFFFF1FFF;
                }
                if((v6 & 0x20) != 0) {
                    v10 &= 0xFFF8FFFF;
                }
                if((v6 & 0x40) != 0) {
                    v10 &= 0xFFC7FFFF;
                }
                if((v6 & 0x80) != 0) {
                    v10 &= 0xFE3FFFFF;
                }
                if((v6 & 0x100) != 0) {
                    v10 &= 0xF1FFFFFF;
                }
                v18 = v3;
                v19 = v11;
                w2 = w0;
                z2 = z;
                w12 = w10;
                v20 = v;
                v21 = v1;
                v22 = v10;
                v23 = v2;
            }
            ((s)o1).endDefaults();
            String s = ((t2)((s2)p20).getVisuals()).getActionLabel();
            ((s)o1).startReplaceGroup(0x5D103B12);
            if(s == null) {
                v27 = v23;
                a0 = null;
            }
            else {
                v27 = v23;
                a0 = b.rememberComposableLambda(0xADD89A81, true, new p(v23, ((s2)p20), s) {
                    final long $actionColor;
                    final String $actionLabel;
                    final p2 $snackbarData;

                    {
                        this.$actionColor = v;
                        this.$snackbarData = p20;
                        this.$actionLabel = s;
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
                        n n0 = androidx.compose.material3.o.INSTANCE.textButtonColors-ro_MJ88(0L, this.$actionColor, 0L, 0L, o0, 0x6000, 13);
                        boolean z = ((s)o0).changed(this.$snackbarData);
                        p2 p20 = this.$snackbarData;
                        Object object0 = ((s)o0).rememberedValue();
                        if(z || object0 == o.Companion.getEmpty()) {
                            object0 = new U7.a() {
                                final p2 $snackbarData;

                                {
                                    this.$snackbarData = p20;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    ((s2)this.$snackbarData).performAction();
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ButtonKt.TextButton(((U7.a)object0), null, false, null, n0, null, null, null, null, b.rememberComposableLambda(0x1F0F8424, true, new q() {
                            final String $actionLabel;

                            {
                                this.$actionLabel = s;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(X0 x00, o o0, int v) {
                                if((v & 17) == 16 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                TextKt.Text--4IGK_g(this.$actionLabel, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
                            }
                        }, ((s)o0), 54), ((s)o0), 0x30000000, 494);
                    }
                }, ((s)o1), 54);
            }
            ((s)o1).endReplaceGroup();
            ((s)o1).startReplaceGroup(0x5D107184);
            a a1 = ((t2)((s2)p20).getVisuals()).getWithDismissAction() ? b.rememberComposableLambda(0x93F5674F, true, new p(((s2)p20)) {
                final p2 $snackbarData;

                {
                    this.$snackbarData = p20;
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
                    boolean z = ((s)o0).changed(this.$snackbarData);
                    p2 p20 = this.$snackbarData;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new U7.a() {
                            final p2 $snackbarData;

                            {
                                this.$snackbarData = p20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                ((s2)this.$snackbarData).dismiss();
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    IconButtonKt.IconButton(((U7.a)object0), null, false, null, null, W.INSTANCE.getLambda-1$material3_release(), ((s)o0), 0x30000, 30);
                }
            }, ((s)o1), 54) : null;
            ((s)o1).endReplaceGroup();
            SnackbarKt.Snackbar-eQBnUkQ(PaddingKt.padding-3ABfNKs(w2, 12.0f), a0, a1, z2, w12, v20, v21, v18, v19, b.rememberComposableLambda(0xB4846F7A, true, new p(((s2)p20)) {
                final p2 $snackbarData;

                {
                    this.$snackbarData = p20;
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
                    TextKt.Text--4IGK_g(((t2)((s2)this.$snackbarData).getVisuals()).getMessage(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
                }
            }, ((s)o1), 54), ((s)o1), v22 << 3 & 0x380000 | (v22 << 3 & 0x1C00 | 0x30000000 | 0xE000 & v22 << 3 | 0x70000 & v22 << 3) | 0x1C00000 & v22 | 0xE000000 & v22, 0);
            v15 = v21;
            w1 = w2;
            z1 = z2;
            w11 = w12;
            v14 = v20;
            v17 = v18;
            v13 = v19;
            v16 = v27;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v13 = v11;
            w1 = w0;
            z1 = z;
            w11 = w10;
            v14 = v;
            v15 = v1;
            v16 = v2;
            v17 = v3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p20, w1, z1, w11, v14, v15, v16, v17, v13, v5, v6) {
                final int $$changed;
                final int $$default;
                final long $actionColor;
                final long $actionContentColor;
                final boolean $actionOnNewLine;
                final long $containerColor;
                final long $contentColor;
                final long $dismissActionContentColor;
                final w $modifier;
                final w1 $shape;
                final p2 $snackbarData;

                {
                    this.$snackbarData = p20;
                    this.$modifier = w0;
                    this.$actionOnNewLine = z;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$actionColor = v2;
                    this.$actionContentColor = v3;
                    this.$dismissActionContentColor = v4;
                    this.$$changed = v5;
                    this.$$default = v6;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SnackbarKt.Snackbar-sDKtq54(this.$snackbarData, this.$modifier, this.$actionOnNewLine, this.$shape, this.$containerColor, this.$contentColor, this.$actionColor, this.$actionContentColor, this.$dismissActionContentColor, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void access$NewLineButtonSnackbar-kKq0p4A(p p0, p p1, p p2, k0 k00, long v, long v1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0xB093B6D7);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(k00) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(t0, 0.0f, SnackbarKt.a, 1, null), 0.0f, 1, null), SnackbarKt.c, 0.0f, 0.0f, SnackbarKt.e, 6, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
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
            p p3 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p3);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            H h0 = H.INSTANCE;
            w w2 = PaddingKt.padding-qDBjuR0$default(AlignmentLineKt.paddingFromBaseline-VpY3zN4(t0, SnackbarKt.b, SnackbarKt.h), 0.0f, 0.0f, SnackbarKt.d, 0.0f, 11, null);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
            float f3 = SnackbarKt.d;
            U7.a a1 = f1.getConstructor();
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
            p p4 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p4);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            p0.invoke(s0, ((int)(v3 & 14)));
            s0.endNode();
            w w4 = PaddingKt.padding-qDBjuR0$default(h0.align(t0, d0.getEnd()), 0.0f, 0.0f, (p2 == null ? f3 : 0.0f), 0.0f, 11, null);
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
            U7.a a2 = f1.getConstructor();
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
            p p5 = z.e(f1, s0, n02, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p5);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            n0 n03 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getTop(), s0, 0);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f5 = s0.getCurrentCompositionLocalMap();
            w w6 = androidx.compose.ui.n.materializeModifier(s0, t0);
            U7.a a3 = f1.getConstructor();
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
            p p6 = z.e(f1, s0, n03, s0, f5);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p6);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(v)), TextKt.getLocalTextStyle().provides(k00)}, p1, s0, v3 & 0x70 | a1.$stable);
            s0.startReplaceGroup(0x24DF22F5);
            if(p2 != null) {
                CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(v1)), p2, s0, 8 | v3 >> 3 & 0x70);
            }
            s0.endReplaceGroup();
            s0.endNode();
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SnackbarKt.NewLineButtonSnackbar.2(p0, p1, p2, k00, v, v1, v2));
        }
    }

    public static final void access$OneRowSnackbar-kKq0p4A(p p0, p p1, p p2, k0 k00, long v, long v1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(-903235475);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(k00) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-qDBjuR0$default(t0, SnackbarKt.c, 0.0f, (p2 == null ? SnackbarKt.d : 0.0f), 0.0f, 10, null);
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new SnackbarKt.OneRowSnackbar.2.1();  // 初始化器: Ljava/lang/Object;-><init>()V
                s0.updateRememberedValue(object0);
            }
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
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
            p p3 = z.e(f1, s0, ((n0)object0), s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p3);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            w w2 = PaddingKt.padding-VpY3zN4$default(P.layoutId(t0, "text"), 0.0f, SnackbarKt.f, 1, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
            U7.a a1 = f1.getConstructor();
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p4);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            p0.invoke(s0, ((int)(v3 & 14)));
            s0.endNode();
            s0.startReplaceGroup(-904778058);
            if(p1 != null) {
                w w4 = P.layoutId(t0, "action");
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v6 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
                U7.a a2 = f1.getConstructor();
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
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                    z.w(v6, s0, v6, p5);
                }
                Updater.set-impl(s0, w5, f1.getSetModifier());
                CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(v)), TextKt.getLocalTextStyle().provides(k00)}, p1, s0, a1.$stable | v3 & 0x70);
                s0.endNode();
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(-904766579);
            if(p2 != null) {
                w w6 = P.layoutId(t0, "dismissAction");
                n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v7 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
                w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
                U7.a a3 = f1.getConstructor();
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
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                    z.w(v7, s0, v7, p6);
                }
                Updater.set-impl(s0, w7, f1.getSetModifier());
                CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(v1)), p2, s0, v3 >> 3 & 0x70 | a1.$stable);
                s0.endNode();
            }
            boolean z = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SnackbarKt.OneRowSnackbar.3(p0, p1, p2, k00, v, v1, v2));
        }
    }

    public static final float access$getContainerMaxWidth$p() {
        return SnackbarKt.a;
    }

    public static final float access$getHeightToFirstLine$p() {
        return SnackbarKt.b;
    }

    public static final float access$getTextEndExtraSpacing$p() {
        return SnackbarKt.g;
    }
}

