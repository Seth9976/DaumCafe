package com.kakao.kandinsky.designsystem.common;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import android.view.MotionEvent;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.W0;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001Af\u0010\u000F\u001A\u00020\u00062\b\b\u0002\u0010\u0001\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0014\b\u0002\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\b\u0002\u0010\u000B\u001A\u00020\n2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00060\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000E\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/w;", "modifier", "Landroidx/compose/foundation/layout/O0;", "boundPadding", "Lkotlin/Function1;", "LO/l;", "Lkotlin/L;", "updatePreviewBounds", "Lkotlin/Function0;", "toolbarContent", "Landroidx/compose/ui/graphics/b0;", "bottomBackground", "bottomBarContent", "RotatableScreen-FHprtrg", "(Landroidx/compose/ui/w;Landroidx/compose/foundation/layout/O0;LU7/l;LU7/p;JLU7/p;Landroidx/compose/runtime/o;II)V", "RotatableScreen", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class RotatableScreenKt {
    public static final void RotatableScreen-FHprtrg(w w0, O0 o00, l l0, p p0, long v, p p1, o o0, int v1, int v2) {
        long v6;
        p p3;
        l l2;
        O0 o02;
        w w1;
        p p8;
        w w5;
        p p4;
        w w2;
        int v5;
        long v4;
        p p2;
        l l1;
        O0 o01;
        int v3;
        A.checkNotNullParameter(p1, "bottomBarContent");
        o o1 = ((s)o0).startRestartGroup(-831940644);
        if((v2 & 1) == 0) {
            v3 = (v1 & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            o01 = o00;
        }
        else if((v1 & 0x70) == 0) {
            o01 = o00;
            v3 |= (((s)o1).changed(o01) ? 0x20 : 16);
        }
        else {
            o01 = o00;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            l1 = l0;
        }
        else if((v1 & 0x380) == 0) {
            l1 = l0;
            v3 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        else {
            l1 = l0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            p2 = p0;
        }
        else if((v1 & 0x1C00) == 0) {
            p2 = p0;
            v3 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        else {
            p2 = p0;
        }
        if((0xE000 & v1) == 0) {
            if((v2 & 16) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x4000 : 0x2000;
            }
            else {
                v4 = v;
                v5 = 0x2000;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x70000) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((0x5B6DB & v3) != 74898 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v1 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    o01 = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, 0.0f, 3, null);
                }
                if((v2 & 4) != 0) {
                    l1 = com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.1.INSTANCE;
                }
                if((v2 & 8) != 0) {
                    p2 = null;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                    v4 = W0.INSTANCE.getColorScheme(s0, W0.$stable).getSurface-0d7_KjU();
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                w2 = w0;
            }
            s0.endDefaults();
            s0.startReplaceGroup(0x2B986F47);
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = p2 == null ? null : MovableContentKt.movableContentOf(p2);
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x2B986F99);
            Object object1 = s0.rememberedValue();
            if((v3 & 0x70000) == 0x20000 || object1 == n0.getEmpty()) {
                object1 = MovableContentKt.movableContentOf(p1);
                s0.updateRememberedValue(object1);
            }
            s0.endReplaceGroup();
            if(s0.consume(OrientationKt.getLocalOrientation()) == Orientation.Portrait) {
                s0.startReplaceGroup(0x2B987020);
                w w3 = SizeKt.fillMaxSize$default(w2, 0.0f, 1, null);
                Arrangement arrangement0 = Arrangement.INSTANCE;
                d d0 = g.Companion;
                n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
                int v7 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
                w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
                p4 = p2;
                f f1 = androidx.compose.ui.node.g.Companion;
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
                p p5 = z.e(f1, s0, n00, s0, f0);
                if(s0.getInserting()) {
                    w5 = w2;
                    z.w(v7, s0, v7, p5);
                }
                else {
                    w5 = w2;
                    if(!A.areEqual(s0.rememberedValue(), v7)) {
                        z.w(v7, s0, v7, p5);
                    }
                }
                Updater.set-impl(s0, w4, f1.getSetModifier());
                H h0 = H.INSTANCE;
                s0.startReplaceGroup(-1776662903);
                if(((p)object0) != null) {
                    ((p)object0).invoke(s0, 6);
                }
                s0.endReplaceGroup();
                PreviewSpacerKt.PreviewSpacer(h0, o01, l1, s0, 6 | v3 & 0x70 | v3 & 0x380, 0);
                w w6 = PointerInteropFilter_androidKt.pointerInteropFilter$default(BackgroundKt.background-bw27NRU$default(w.Companion, v4, null, 2, null), null, com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.2.1.INSTANCE, 1, null);
                n0 n01 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
                int v8 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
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
                p p6 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v8)) {
                    z.w(v8, s0, v8, p6);
                }
                ((p)object1).invoke(s0, e.g(f1, s0, w7, 0));
            }
            else {
                w5 = w2;
                p4 = p2;
                s0.startReplaceGroup(731410803);
                w w8 = SizeKt.fillMaxSize$default(w5, 0.0f, 1, null);
                Arrangement arrangement1 = Arrangement.INSTANCE;
                d d1 = g.Companion;
                n0 n02 = F.columnMeasurePolicy(arrangement1.getTop(), d1.getStart(), s0, 0);
                int v9 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                w w9 = androidx.compose.ui.n.materializeModifier(s0, w8);
                f f4 = androidx.compose.ui.node.g.Companion;
                a a2 = f4.getConstructor();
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
                p p7 = z.e(f4, s0, n02, s0, f3);
                if(s0.getInserting()) {
                    p8 = (p)object1;
                    z.w(v9, s0, v9, p7);
                }
                else {
                    Object object2 = s0.rememberedValue();
                    p8 = (p)object1;
                    if(!A.areEqual(object2, v9)) {
                        z.w(v9, s0, v9, p7);
                    }
                }
                e.B(f4, s0, w9, s0, 0x961A47DC);
                if(((p)object0) != null) {
                    ((p)object0).invoke(s0, 6);
                }
                s0.endReplaceGroup();
                t t0 = w.Companion;
                w w10 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
                n0 n03 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(arrangement1.getStart(), d1.getTop(), s0, 0);
                int v10 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f5 = s0.getCurrentCompositionLocalMap();
                w w11 = androidx.compose.ui.n.materializeModifier(s0, w10);
                a a3 = f4.getConstructor();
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
                p p9 = z.e(f4, s0, n03, s0, f5);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v10)) {
                    z.w(v10, s0, v10, p9);
                }
                Updater.set-impl(s0, w11, f4.getSetModifier());
                PreviewSpacerKt.PreviewSpacer(Y0.INSTANCE, o01, l1, s0, v3 & 0x380 | (6 | v3 & 0x70), 0);
                w w12 = PointerInteropFilter_androidKt.pointerInteropFilter$default(BackgroundKt.background-bw27NRU$default(t0, v4, null, 2, null), null, com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.3.1.1.INSTANCE, 1, null);
                n0 n04 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(arrangement1.getStart(), d1.getTop(), s0, 0);
                int v11 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f6 = s0.getCurrentCompositionLocalMap();
                w w13 = androidx.compose.ui.n.materializeModifier(s0, w12);
                a a4 = f4.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a4);
                }
                else {
                    s0.useNode();
                }
                p p10 = z.e(f4, s0, n04, s0, f6);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v11)) {
                    z.w(v11, s0, v11, p10);
                }
                p8.invoke(s0, e.g(f4, s0, w13, 0));
                s0.endNode();
            }
            s0.endNode();
            s0.endNode();
            s0.endReplaceGroup();
            o02 = o01;
            l2 = l1;
            v6 = v4;
            p3 = p4;
            w1 = w5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o02 = o01;
            l2 = l1;
            p3 = p2;
            v6 = v4;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, o02, l2, p3, v6, p1, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $bottomBackground;
                final p $bottomBarContent;
                final O0 $boundPadding;
                final w $modifier;
                final p $toolbarContent;
                final l $updatePreviewBounds;

                {
                    this.$modifier = w0;
                    this.$boundPadding = o00;
                    this.$updatePreviewBounds = l0;
                    this.$toolbarContent = p0;
                    this.$bottomBackground = v;
                    this.$bottomBarContent = p1;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    RotatableScreenKt.RotatableScreen-FHprtrg(this.$modifier, this.$boundPadding, this.$updatePreviewBounds, this.$toolbarContent, this.$bottomBackground, this.$bottomBarContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.1();
            }

            public com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((O.l)object0));
                return L.INSTANCE;
            }

            public final void invoke(O.l l0) {
                A.checkNotNullParameter(l0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/MotionEvent;", "invoke", "(Landroid/view/MotionEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.2.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.2.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.2.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.2.1();
            }

            public com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.2.1() {
                super(1);
            }

            public final Boolean invoke(MotionEvent motionEvent0) {
                A.checkNotNullParameter(motionEvent0, "it");
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((MotionEvent)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/MotionEvent;", "invoke", "(Landroid/view/MotionEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.3.1.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.3.1.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.3.1.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.3.1.1();
            }

            public com.kakao.kandinsky.designsystem.common.RotatableScreenKt.RotatableScreen.3.1.1() {
                super(1);
            }

            public final Boolean invoke(MotionEvent motionEvent0) {
                A.checkNotNullParameter(motionEvent0, "it");
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((MotionEvent)object0));
            }
        }

    }
}

