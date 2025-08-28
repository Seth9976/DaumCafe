package com.kakao.kandinsky.designsystem.common;

import B.e;
import B.k;
import U7.a;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.t;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u000B\u001AY\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\u0001\u001A\u00020\u00002\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001AU\u0010\u0010\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\n2\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001A;\u0010\u0017\u001A\u00020\u00032\u0006\u0010\u0013\u001A\u00020\u00122\b\b\u0002\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0015\u001A\u00020\u00002\u000E\b\u0002\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001A\u001F\u0010\u0019\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001A\u001A1\u0010\u001B\u001A\u00020\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"", "isSingleImage", "Lkotlin/Function0;", "Lkotlin/L;", "onClickCancel", "onClickConfirm", "onClickMultipleConfirm", "centerContent", "CommonFeatureBottomBar", "(ZLU7/a;LU7/a;LU7/a;LU7/p;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/ui/w;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/C;", "leftContent", "rightContent", "FeatureBottomBar", "(Landroidx/compose/ui/w;LU7/q;LU7/q;LU7/q;Landroidx/compose/runtime/o;II)V", "", "text", "enabled", "isSelected", "onClick", "BottomBarFeatureTypeText", "(Ljava/lang/String;ZZLU7/a;Landroidx/compose/runtime/o;II)V", "FeatureBottomBarLeftContent", "(LU7/a;Landroidx/compose/runtime/o;II)V", "FeatureBottomBarRightContent", "(LU7/a;LU7/a;Landroidx/compose/runtime/o;II)V", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class FeatureBottomBarKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[Orientation.values().length];
            try {
                arr_v[Orientation.Portrait.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Orientation.Landscape.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final void BottomBarFeatureTypeText(String s, boolean z, boolean z1, a a0, o o0, int v, int v1) {
        a a1;
        boolean z3;
        boolean z2;
        int v2;
        A.checkNotNullParameter(s, "text");
        o o1 = ((s)o0).startRestartGroup(0x701E40A);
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
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            boolean z4 = (v1 & 2) == 0 ? z : true;
            boolean z5 = (v1 & 4) == 0 ? z1 : true;
            a a2 = (v1 & 8) == 0 ? a0 : com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.BottomBarFeatureTypeText.1.INSTANCE;
            z3 = z5;
            z2 = z4;
            KDButtonKt.KDButton(a2, PaddingKt.padding-qDBjuR0$default(SizeKt.width-3ABfNKs(w.Companion, 58.0f), 0.0f, 0.0f, 0.0f, 2.0f, 7, null), z4, k.RoundedCornerShape(100), null, null, null, null, b.rememberComposableLambda(0x25173181, true, new q(z5, z4, s) {
                final boolean $enabled;
                final boolean $isSelected;
                final String $text;

                {
                    this.$isSelected = z;
                    this.$enabled = z1;
                    this.$text = s;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(C c0, o o0, int v) {
                    k0 k00;
                    s s1;
                    long v1;
                    s s0;
                    A.checkNotNullParameter(c0, "$this$KDButton");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    if(this.$isSelected || !this.$enabled) {
                        s0 = (s)o0;
                        s0.startReplaceGroup(0x82D59D6);
                        v1 = W0.INSTANCE.getColorScheme(s0, W0.$stable).getSecondary-0d7_KjU();
                    }
                    else {
                        s0 = (s)o0;
                        s0.startReplaceGroup(0x82D59FF);
                        v1 = W0.INSTANCE.getColorScheme(s0, W0.$stable).getOnSecondaryContainer-0d7_KjU();
                    }
                    s0.endReplaceGroup();
                    if(this.$isSelected || !this.$enabled) {
                        s1 = (s)o0;
                        s1.startReplaceGroup(0x82D5A63);
                        k00 = W0.INSTANCE.getTypography(s1, W0.$stable).getHeadlineMedium();
                    }
                    else {
                        s1 = (s)o0;
                        s1.startReplaceGroup(137190032);
                        k00 = W0.INSTANCE.getTypography(s1, W0.$stable).getHeadlineSmall();
                    }
                    s1.endReplaceGroup();
                    x x0 = x.box-impl(x.Companion.getCenter-e0LSkKk());
                    TextKt.Text--4IGK_g(this.$text, null, v1, 0L, null, null, null, 0L, null, x0, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFDFA);
                }
            }, o1, 54), o1, v2 >> 9 & 14 | 0x6000030 | v2 << 3 & 0x380, 0xF0);
            a1 = a2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z2 = z;
            z3 = z1;
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, z2, z3, a1, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $enabled;
                final boolean $isSelected;
                final a $onClick;
                final String $text;

                {
                    this.$text = s;
                    this.$enabled = z;
                    this.$isSelected = z1;
                    this.$onClick = a0;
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
                    FeatureBottomBarKt.BottomBarFeatureTypeText(this.$text, this.$enabled, this.$isSelected, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.BottomBarFeatureTypeText.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.BottomBarFeatureTypeText.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.BottomBarFeatureTypeText.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.BottomBarFeatureTypeText.1();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.BottomBarFeatureTypeText.1() {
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

    public static final void CommonFeatureBottomBar(boolean z, a a0, a a1, a a2, p p0, o o0, int v, int v1) {
        a a5;
        a a4;
        a a3;
        boolean z1;
        int v2;
        A.checkNotNullParameter(p0, "centerContent");
        o o1 = ((s)o0).startRestartGroup(985059627);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            z1 = z;
        }
        else if((v & 14) == 0) {
            z1 = z;
            v2 = (((s)o1).changed(z1) ? 4 : 2) | v;
        }
        else {
            z1 = z;
            v2 = v;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            a3 = a0;
        }
        else if((v & 0x70) == 0) {
            a3 = a0;
            v2 |= (((s)o1).changedInstance(a3) ? 0x20 : 16);
        }
        else {
            a3 = a0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            a4 = a1;
        }
        else if((v & 0x380) == 0) {
            a4 = a1;
            v2 |= (((s)o1).changedInstance(a4) ? 0x100 : 0x80);
        }
        else {
            a4 = a1;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            a5 = a2;
        }
        else if((v & 0x1C00) == 0) {
            a5 = a2;
            v2 |= (((s)o1).changedInstance(a5) ? 0x800 : 0x400);
        }
        else {
            a5 = a2;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0xE000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        boolean z2 = false;
        if((0xB6DB & v2) != 9362 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                z1 = false;
            }
            if((v1 & 2) != 0) {
                a3 = com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.1.INSTANCE;
            }
            if((v1 & 4) != 0) {
                a4 = com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.2.INSTANCE;
            }
            if((v1 & 8) != 0) {
                a5 = null;
            }
            Orientation orientation0 = (Orientation)((s)o1).consume(OrientationKt.getLocalOrientation());
            ((s)o1).startReplaceGroup(0x28D1E741);
            if((v2 & 0xE000) == 0x4000) {
                z2 = true;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z2 || object0 == o.Companion.getEmpty()) {
                object0 = MovableContentKt.movableContentOf(p0);
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            FeatureBottomBarKt.FeatureBottomBar(null, b.rememberComposableLambda(0x5E2FB14, true, new q(a3) {
                final a $onClickCancel;

                {
                    this.$onClickCancel = a0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(C c0, o o0, int v) {
                    A.checkNotNullParameter(c0, "$this$FeatureBottomBar");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    FeatureBottomBarKt.access$FeatureBottomBarLeftContent(this.$onClickCancel, o0, 0, 0);
                }
            }, ((s)o1), 54), b.rememberComposableLambda(0xDD1A7473, true, new q(orientation0, ((p)object0)) {
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.4.WhenMappings {
                    public static final int[] $EnumSwitchMapping$0;

                    static {
                        int[] arr_v = new int[Orientation.values().length];
                        try {
                            arr_v[Orientation.Portrait.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[Orientation.Landscape.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.4.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                    }
                }

                final p $centerContent;
                final Orientation $orientation;

                {
                    this.$orientation = orientation0;
                    this.$centerContent = p0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(C c0, o o0, int v) {
                    A.checkNotNullParameter(c0, "$this$FeatureBottomBar");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    switch(com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.4.WhenMappings.$EnumSwitchMapping$0[this.$orientation.ordinal()]) {
                        case 1: {
                            ((s)o0).startReplaceGroup(0x5D2A7202);
                            p p0 = this.$centerContent;
                            n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), ((s)o0), 0);
                            int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o0), 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w0 = n.materializeModifier(((s)o0), w.Companion);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            a a0 = f1.getConstructor();
                            if(((s)o0).getApplier() == null) {
                                androidx.compose.runtime.k.invalidApplier();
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
                            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p1);
                            }
                            p0.invoke(((s)o0), e.g(f1, ((s)o1), w0, 0));
                            ((s)o0).endNode();
                            ((s)o0).endReplaceGroup();
                            return;
                        }
                        case 2: {
                            ((s)o0).startReplaceGroup(1563062851);
                            t t0 = Arrangement.INSTANCE.spacedBy-0680j_4(12.0f);
                            p p2 = this.$centerContent;
                            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(t0, g.Companion.getStart(), ((s)o0), 6);
                            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o0), 0);
                            F f2 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = n.materializeModifier(((s)o0), w.Companion);
                            f f3 = androidx.compose.ui.node.g.Companion;
                            a a1 = f3.getConstructor();
                            if(((s)o0).getApplier() == null) {
                                androidx.compose.runtime.k.invalidApplier();
                            }
                            ((s)o0).startReusableNode();
                            if(((s)o0).getInserting()) {
                                ((s)o0).createNode(a1);
                            }
                            else {
                                ((s)o0).useNode();
                            }
                            o o2 = Updater.constructor-impl(((s)o0));
                            p p3 = z.e(f3, o2, n01, o2, f2);
                            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                                z.w(v2, ((s)o2), v2, p3);
                            }
                            p2.invoke(((s)o0), e.g(f3, ((s)o2), w1, 0));
                            ((s)o0).endNode();
                            ((s)o0).endReplaceGroup();
                            return;
                        }
                        default: {
                            ((s)o0).startReplaceGroup(1563062942);
                            ((s)o0).endReplaceGroup();
                        }
                    }
                }
            }, ((s)o1), 54), b.rememberComposableLambda(0xB451EDD2, true, new q(a4, z1, a5) {
                final boolean $isSingleImage;
                final a $onClickConfirm;
                final a $onClickMultipleConfirm;

                {
                    this.$onClickConfirm = a0;
                    this.$isSingleImage = z;
                    this.$onClickMultipleConfirm = a1;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(C c0, o o0, int v) {
                    A.checkNotNullParameter(c0, "$this$FeatureBottomBar");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    FeatureBottomBarKt.access$FeatureBottomBarRightContent(this.$onClickConfirm, (this.$isSingleImage ? null : this.$onClickMultipleConfirm), o0, 0, 0);
                }
            }, ((s)o1), 54), ((s)o1), 0xDB0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z1, a3, a4, a5, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $centerContent;
                final boolean $isSingleImage;
                final a $onClickCancel;
                final a $onClickConfirm;
                final a $onClickMultipleConfirm;

                {
                    this.$isSingleImage = z;
                    this.$onClickCancel = a0;
                    this.$onClickConfirm = a1;
                    this.$onClickMultipleConfirm = a2;
                    this.$centerContent = p0;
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
                    FeatureBottomBarKt.CommonFeatureBottomBar(this.$isSingleImage, this.$onClickCancel, this.$onClickConfirm, this.$onClickMultipleConfirm, this.$centerContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.1();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.1() {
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
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.2();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.CommonFeatureBottomBar.2() {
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

    private static final void FeatureBottomBar(w w0, q q0, q q1, q q2, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x8B602C16);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(q2) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w3 = ClickableKt.clickable-XHw0xAI$default(OrientationKt.byOrientation(w2, com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.1.INSTANCE, com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.2.INSTANCE), false, null, null, com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.3.INSTANCE, 6, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            androidx.compose.ui.t t0 = w.Companion;
            w w5 = OrientationKt.byOrientation(t0, new q(boxScopeInstance0) {
                final C $this_Box;

                {
                    this.$this_Box = c0;
                    super(3);
                }

                public final w invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "$this$byOrientation");
                    ((s)o0).startReplaceGroup(0x9D923FE9);
                    w w1 = this.$this_Box.align(w0, g.Companion.getCenterStart());
                    ((s)o0).endReplaceGroup();
                    return w1;
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                }
            }, new q(boxScopeInstance0) {
                final C $this_Box;

                {
                    this.$this_Box = c0;
                    super(3);
                }

                public final w invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "$this$byOrientation");
                    ((s)o0).startReplaceGroup(495206698);
                    w w1 = this.$this_Box.align(w0, g.Companion.getTopCenter());
                    ((s)o0).endReplaceGroup();
                    return w1;
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                }
            });
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            q0.invoke(boxScopeInstance0, s0, ((int)((v2 << 6 & 0x1C00) >> 6 & 0x70 | 6)));
            s0.endNode();
            w w7 = boxScopeInstance0.align(t0, d0.getCenter());
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p2);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            q1.invoke(boxScopeInstance0, s0, ((int)((v2 << 3 & 0x1C00) >> 6 & 0x70 | 6)));
            s0.endNode();
            w w9 = OrientationKt.byOrientation(t0, new q(boxScopeInstance0) {
                final C $this_Box;

                {
                    this.$this_Box = c0;
                    super(3);
                }

                public final w invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "$this$byOrientation");
                    ((s)o0).startReplaceGroup(-2000063455);
                    w w1 = this.$this_Box.align(w0, g.Companion.getCenterEnd());
                    ((s)o0).endReplaceGroup();
                    return w1;
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                }
            }, new q(boxScopeInstance0) {
                final C $this_Box;

                {
                    this.$this_Box = c0;
                    super(3);
                }

                public final w invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "$this$byOrientation");
                    ((s)o0).startReplaceGroup(0xD4402922);
                    w w1 = this.$this_Box.align(w0, g.Companion.getBottomCenter());
                    ((s)o0).endReplaceGroup();
                    return w1;
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                }
            });
            n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w10 = n.materializeModifier(s0, w9);
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n03, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p3);
            }
            Updater.set-impl(s0, w10, f1.getSetModifier());
            q2.invoke(boxScopeInstance0, s0, ((int)((v2 & 0x1C00) >> 6 & 0x70 | 6)));
            s0.endNode();
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, q0, q1, q2, v, v1) {
                final int $$changed;
                final int $$default;
                final q $centerContent;
                final q $leftContent;
                final w $modifier;
                final q $rightContent;

                {
                    this.$modifier = w0;
                    this.$leftContent = q0;
                    this.$centerContent = q1;
                    this.$rightContent = q2;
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
                    FeatureBottomBarKt.access$FeatureBottomBar(this.$modifier, this.$leftContent, this.$centerContent, this.$rightContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.1();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.1() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(2026708750);
                w w1 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w0, 50.0f), 0.0f, 1, null), 10.0f, 0.0f, 2, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.2();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(-1013476529);
                w w1 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(w0, 68.0f), 0.0f, 1, null), 0.0f, 14.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.3 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.3 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.3.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.3();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBar.3() {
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

    private static final void FeatureBottomBarLeftContent(a a0, o o0, int v, int v1) {
        int v2;
        a a1;
        o o1 = ((s)o0).startRestartGroup(-327075534);
        if((v1 & 1) != 0) {
            a1 = a0;
            v2 = v | 6;
        }
        else if((v & 14) == 0) {
            a1 = a0;
            v2 = (((s)o1).changedInstance(a1) ? 4 : 2) | v;
        }
        else {
            a1 = a0;
            v2 = v;
        }
        if((v2 & 11) != 2 || !((s)o1).getSkipping()) {
            a a2 = (v1 & 1) == 0 ? a1 : com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarLeftContent.1.INSTANCE;
            long v3 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU();
            KDButtonColors kDButtonColors0 = KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v3, 0L, 0L, o1, 0x30000, 27);
            KDButtonKt.KDIconButton(a2, SizeKt.size-3ABfNKs(w.Companion, 38.0f), false, kDButtonColors0, null, ComposableSingletons.FeatureBottomBarKt.INSTANCE.getLambda-1$designsystem_release(), o1, v2 & 14 | 0x30030, 20);
            a1 = a2;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a1, v, v1) {
                final int $$changed;
                final int $$default;
                final a $onClickCancel;

                {
                    this.$onClickCancel = a0;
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
                    FeatureBottomBarKt.access$FeatureBottomBarLeftContent(this.$onClickCancel, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarLeftContent.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarLeftContent.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarLeftContent.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarLeftContent.1();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarLeftContent.1() {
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

    private static final void FeatureBottomBarRightContent(a a0, a a1, o o0, int v, int v1) {
        a a7;
        a a6;
        a a3;
        a a2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x4A066809);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            a2 = a0;
        }
        else if((v & 14) == 0) {
            a2 = a0;
            v2 = (((s)o1).changedInstance(a2) ? 4 : 2) | v;
        }
        else {
            a2 = a0;
            v2 = v;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            a3 = a1;
        }
        else if((v & 0x70) == 0) {
            a3 = a1;
            v2 |= (((s)o1).changedInstance(a3) ? 0x20 : 16);
        }
        else {
            a3 = a1;
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            a a4 = (v1 & 1) == 0 ? a2 : com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarRightContent.1.INSTANCE;
            a a5 = (v1 & 2) == 0 ? a3 : null;
            long v3 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getPrimary-0d7_KjU();
            KDButtonColors kDButtonColors0 = KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v3, 0L, 0L, o1, 0x30000, 27);
            androidx.compose.ui.t t0 = w.Companion;
            w w0 = SizeKt.size-3ABfNKs(t0, 38.0f);
            s s0 = (s)o1;
            s0.startReplaceGroup(0x8A9065CA);
            Object object0 = s0.rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = MovableContentKt.movableContentOf(b.composableLambdaInstance(0xBD8CCF38, true, new r(w0, kDButtonColors0) {
                    final KDButtonColors $buttonColor;
                    final w $modifier;

                    {
                        this.$modifier = w0;
                        this.$buttonColor = kDButtonColors0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((a)object0), ((a)object1), ((o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(a a0, a a1, o o0, int v) {
                        A.checkNotNullParameter(a0, "onClickConfirm");
                        int v1 = (v & 14) == 0 ? v | (((s)o0).changedInstance(a0) ? 4 : 2) : v;
                        if((v & 0x70) == 0) {
                            v1 |= (((s)o0).changedInstance(a1) ? 0x20 : 16);
                        }
                        if((v1 & 731) == 0x92 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        ((s)o0).startReplaceGroup(0x6294261B);
                        if(a1 != null) {
                            KDButtonKt.KDIconButton(a1, this.$modifier, false, this.$buttonColor, null, ComposableSingletons.FeatureBottomBarKt.INSTANCE.getLambda-2$designsystem_release(), ((s)o0), 0x30030, 20);
                        }
                        ((s)o0).endReplaceGroup();
                        KDButtonKt.KDIconButton(a0, this.$modifier, false, this.$buttonColor, null, ComposableSingletons.FeatureBottomBarKt.INSTANCE.getLambda-3$designsystem_release(), ((s)o0), v1 & 14 | 0x30030, 20);
                    }
                }));
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)s0.consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                case 1: {
                    a6 = a4;
                    a7 = a5;
                    s0.startReplaceGroup(0x8A90698E);
                    n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), s0, 0x30);
                    int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(s0, t0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a8 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        androidx.compose.runtime.k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a8);
                    }
                    else {
                        s0.useNode();
                    }
                    p p0 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                        z.w(v4, s0, v4, p0);
                    }
                    Updater.set-impl(s0, w1, f1.getSetModifier());
                    ((r)object0).invoke(a6, a7, s0, ((int)(v2 & 14 | 0x180 | v2 & 0x70)));
                    s0.endNode();
                    s0.endReplaceGroup();
                    break;
                }
                case 2: {
                    s0.startReplaceGroup(0x8A906A2C);
                    n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getCenterHorizontally(), s0, 0x30);
                    int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                    F f2 = s0.getCurrentCompositionLocalMap();
                    w w2 = n.materializeModifier(s0, t0);
                    f f3 = androidx.compose.ui.node.g.Companion;
                    a a9 = f3.getConstructor();
                    if(s0.getApplier() == null) {
                        androidx.compose.runtime.k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a9);
                    }
                    else {
                        s0.useNode();
                    }
                    p p1 = z.e(f3, s0, n01, s0, f2);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                        z.w(v5, s0, v5, p1);
                    }
                    Updater.set-impl(s0, w2, f3.getSetModifier());
                    a6 = a4;
                    a7 = a5;
                    ((r)object0).invoke(a6, a7, s0, ((int)(v2 & 14 | 0x180 | v2 & 0x70)));
                    s0.endNode();
                    s0.endReplaceGroup();
                    break;
                }
                default: {
                    s0.startReplaceGroup(0x8A906AB4);
                    s0.endReplaceGroup();
                    a6 = a4;
                    a7 = a5;
                }
            }
            a2 = a6;
            a3 = a7;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a2, a3, v, v1) {
                final int $$changed;
                final int $$default;
                final a $onClickConfirm;
                final a $onClickMultipleConfirm;

                {
                    this.$onClickConfirm = a0;
                    this.$onClickMultipleConfirm = a1;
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
                    FeatureBottomBarKt.access$FeatureBottomBarRightContent(this.$onClickConfirm, this.$onClickMultipleConfirm, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarRightContent.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarRightContent.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarRightContent.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarRightContent.1();
            }

            public com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt.FeatureBottomBarRightContent.1() {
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

    public static final void access$FeatureBottomBar(w w0, q q0, q q1, q q2, o o0, int v, int v1) {
        FeatureBottomBarKt.FeatureBottomBar(w0, q0, q1, q2, o0, v, v1);
    }

    public static final void access$FeatureBottomBarLeftContent(a a0, o o0, int v, int v1) {
        FeatureBottomBarKt.FeatureBottomBarLeftContent(a0, o0, v, v1);
    }

    public static final void access$FeatureBottomBarRightContent(a a0, a a1, o o0, int v, int v1) {
        FeatureBottomBarKt.FeatureBottomBarRightContent(a0, a1, o0, v, v1);
    }
}

