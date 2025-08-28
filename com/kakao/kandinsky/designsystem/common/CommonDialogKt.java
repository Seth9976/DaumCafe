package com.kakao.kandinsky.designsystem.common;

import U7.a;
import U7.p;
import Z.k;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.t;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import com.google.common.base.z;
import com.kakao.kandinsky.core.designsystem.R.string;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0006\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001A?\u0010\t\u001A\u00020\u00002\b\b\u0001\u0010\u0004\u001A\u00020\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00032\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00000\u00062\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00000\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001A?\u0010\t\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\u000B2\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00000\u00062\u000E\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00000\u0006H\u0003¢\u0006\u0004\b\t\u0010\u000E\u001A/\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00000\u00062\u000E\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00000\u0006H\u0003¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlin/L;", "PreviewCommonDialog", "(Landroidx/compose/runtime/o;I)V", "", "titleResId", "messageResId", "Lkotlin/Function0;", "onCancel", "onConfirm", "CommonDialog", "(IILU7/a;LU7/a;Landroidx/compose/runtime/o;I)V", "", "title", "message", "(Ljava/lang/String;Ljava/lang/String;LU7/a;LU7/a;Landroidx/compose/runtime/o;II)V", "DialogButtons", "(LU7/a;LU7/a;Landroidx/compose/runtime/o;II)V", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CommonDialogKt {
    public static final void CommonDialog(int v, int v1, a a0, a a1, o o0, int v2) {
        A.checkNotNullParameter(a0, "onCancel");
        A.checkNotNullParameter(a1, "onConfirm");
        o o1 = ((s)o0).startRestartGroup(0x53294FD2);
        int v3 = (v2 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x70) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x380) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 0x1C00) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v3 & 5851) != 1170 || !((s)o1).getSkipping()) {
            CommonDialogKt.CommonDialog(k.stringResource(v, o1, v3 & 14), k.stringResource(v1, o1, v3 >> 3 & 14), a0, a1, o1, v3 & 0x1F80, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, v1, a0, a1, v2) {
                final int $$changed;
                final int $messageResId;
                final a $onCancel;
                final a $onConfirm;
                final int $titleResId;

                {
                    this.$titleResId = v;
                    this.$messageResId = v1;
                    this.$onCancel = a0;
                    this.$onConfirm = a1;
                    this.$$changed = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CommonDialogKt.CommonDialog(this.$titleResId, this.$messageResId, this.$onCancel, this.$onConfirm, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void CommonDialog(String s, String s1, a a0, a a1, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(602190380);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 4) != 0) {
                a0 = com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.2.INSTANCE;
            }
            if((v1 & 8) != 0) {
                a1 = com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.3.INSTANCE;
            }
            AndroidDialog_androidKt.Dialog(a0, null, b.rememberComposableLambda(0x4EF51935, true, new p(s, s1, a0, a1) {
                final String $message;
                final a $onCancel;
                final a $onConfirm;
                final String $title;

                {
                    this.$title = s;
                    this.$message = s1;
                    this.$onCancel = a0;
                    this.$onConfirm = a1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 11) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    t t0 = w.Companion;
                    w w0 = f.clip(PaddingKt.padding-VpY3zN4$default(t0, 12.0f, 0.0f, 2, null), B.k.RoundedCornerShape-0680j_4(12.0f));
                    W0 w00 = W0.INSTANCE;
                    int v1 = W0.$stable;
                    w w1 = BackgroundKt.background-bw27NRU$default(w0, w00.getColorScheme(o0, v1).getOnBackground-0d7_KjU(), null, 2, null);
                    String s = this.$title;
                    String s1 = this.$message;
                    a a0 = this.$onCancel;
                    a a1 = this.$onConfirm;
                    n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getCenterHorizontally(), o0, 0x30);
                    int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = n.materializeModifier(((s)o0), w1);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                    a a2 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        androidx.compose.runtime.k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a2);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p0);
                    }
                    Updater.set-impl(((s)o1), w2, f1.getSetModifier());
                    w w3 = PaddingKt.padding-qDBjuR0(t0, 40.0f, 34.5f, 40.0f, 8.0f);
                    k0 k00 = w00.getTypography(((s)o0), v1).getHeadlineLarge();
                    TextKt.Text--4IGK_g(s, w3, w00.getColorScheme(((s)o0), v1).getOnTertiaryContainer-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o0), 0, 0, 0xFFF8);
                    w w4 = PaddingKt.padding-VpY3zN4$default(t0, 40.0f, 0.0f, 2, null);
                    k0 k01 = w00.getTypography(((s)o0), v1).getBodyMedium();
                    TextKt.Text--4IGK_g(s1, w4, w00.getColorScheme(((s)o0), v1).getOnSecondary-0d7_KjU(), 0L, null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, k01, ((s)o0), 0x30, 0, 0xFDF8);
                    CommonDialogKt.access$DialogButtons(a0, a1, ((s)o0), 0, 0);
                    ((s)o0).endNode();
                }
            }, o1, 54), o1, v2 >> 6 & 14 | 0x180, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, s1, a0, a1, v, v1) {
                final int $$changed;
                final int $$default;
                final String $message;
                final a $onCancel;
                final a $onConfirm;
                final String $title;

                {
                    this.$title = s;
                    this.$message = s1;
                    this.$onCancel = a0;
                    this.$onConfirm = a1;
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
                    CommonDialogKt.access$CommonDialog(this.$title, this.$message, this.$onCancel, this.$onConfirm, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.2();
            }

            public com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.3 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.3 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.3.INSTANCE = new com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.3();
            }

            public com.kakao.kandinsky.designsystem.common.CommonDialogKt.CommonDialog.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    private static final void DialogButtons(a a0, a a1, o o0, int v, int v1) {
        a a3;
        a a2;
        int v6;
        int v2;
        o o1 = ((s)o0).startRestartGroup(56081782);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            a2 = (v1 & 1) == 0 ? a0 : com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.1.INSTANCE;
            a3 = (v1 & 2) == 0 ? a1 : com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.2.INSTANCE;
            t t0 = w.Companion;
            w w0 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 0.0f, 30.0f, 0.0f, 0.0f, 13, null), 52.0f);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a4 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a4);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            W0 w00 = W0.INSTANCE;
            int v4 = W0.$stable;
            DividerKt.Divider-9IZ8Weo(null, 0.5f, w00.getColorScheme(s0, v4).getOnSurface-0d7_KjU(), s0, 0x30, 1);
            n0 n01 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s0, 0x30);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, t0);
            a a5 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a5);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting()) {
                v6 = v4;
                z.w(v5, s0, v5, p1);
            }
            else {
                v6 = v4;
                if(!A.areEqual(s0.rememberedValue(), v5)) {
                    z.w(v5, s0, v5, p1);
                }
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            w w3 = SizeKt.fillMaxHeight$default(X0.weight$default(y00, t0, 1.0f, false, 2, null), 0.0f, 1, null);
            androidx.compose.ui.semantics.k k0 = l.Companion;
            w w4 = ClickableKt.clickable-XHw0xAI$default(w3, false, null, l.box-impl(k0.getButton-o7Vup1c()), a2, 3, null);
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v7 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            a a6 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a6);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p2);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            String s1 = k.stringResource(string.dialog_cancel, s0, 0);
            k0 k00 = w00.getTypography(s0, v6).getHeadlineLarge();
            TextKt.Text--4IGK_g(s1, null, w00.getColorScheme(s0, v6).getOnTertiaryContainer-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFFA);
            s0.endNode();
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(t0, 0.0f, 1, null), 0.5f), w00.getColorScheme(s0, v6).getOnSurface-0d7_KjU(), null, 2, null), s0, 0);
            w w6 = ClickableKt.clickable-XHw0xAI$default(SizeKt.fillMaxHeight$default(X0.weight$default(y00, t0, 1.0f, false, 2, null), 0.0f, 1, null), false, null, l.box-impl(k0.getButton-o7Vup1c()), a3, 3, null);
            n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v8 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, w6);
            a a7 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a7);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n03, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v8)) {
                z.w(v8, s0, v8, p3);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            String s2 = k.stringResource(string.dialog_confirm, s0, 0);
            k0 k01 = w00.getTypography(s0, v6).getHeadlineLarge();
            T t1 = T.Companion.getBold();
            TextKt.Text--4IGK_g(s2, null, w00.getColorScheme(s0, v6).getOnTertiaryContainer-0d7_KjU(), 0L, null, t1, null, 0L, null, null, 0L, 0, false, 0, 0, null, k01, s0, 0x30000, 0, 0xFFDA);
            s0.endNode();
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
            a2 = a0;
            a3 = a1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a2, a3, v, v1) {
                final int $$changed;
                final int $$default;
                final a $onCancel;
                final a $onConfirm;

                {
                    this.$onCancel = a0;
                    this.$onConfirm = a1;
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
                    CommonDialogKt.access$DialogButtons(this.$onCancel, this.$onConfirm, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.1();
            }

            public com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.2();
            }

            public com.kakao.kandinsky.designsystem.common.CommonDialogKt.DialogButtons.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    private static final void PreviewCommonDialog(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xFEFF646A);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.CommonDialogKt.INSTANCE.getLambda-1$designsystem_release(), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;

                {
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CommonDialogKt.access$PreviewCommonDialog(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$DialogButtons(a a0, a a1, o o0, int v, int v1) {
        CommonDialogKt.DialogButtons(a0, a1, o0, v, v1);
    }

    public static final void access$PreviewCommonDialog(o o0, int v) {
        CommonDialogKt.PreviewCommonDialog(o0, v);
    }
}

