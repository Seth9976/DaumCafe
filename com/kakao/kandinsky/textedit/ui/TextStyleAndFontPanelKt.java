package com.kakao.kandinsky.textedit.ui;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z.g;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.r;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.font.u;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.KDButtonColors;
import com.kakao.kandinsky.designsystem.common.KDButtonDefaults;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.textedit.R.drawable;
import com.kakao.kandinsky.textedit.contract.FontData;
import com.kakao.kandinsky.textedit.contract.InputState;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003\u00A2\u0006\u0004\b\u0001\u0010\u0002\u001Ai\u0010\u000F\u001A\u00020\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u000E\u0010\u000B\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00032\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\fH\u0001\u00A2\u0006\u0004\b\u000F\u0010\u0010\u001AI\u0010\u0011\u001A\u00020\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003H\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012\u001A3\u0010\u0014\u001A\u00020\u00002\u0012\u0010\u0013\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\f2\u000E\u0010\u000B\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003H\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015\u001A)\u0010\u0017\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\f\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f\u00A2\u0006\u0004\b\u0017\u0010\u0018\u001A\u000F\u0010\u0019\u001A\u00020\u0000H\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0002\u001A?\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00020\u00042\u0012\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u001D2\b\b\u0001\u0010\u001F\u001A\u00020\nH\u0003\u00A2\u0006\u0004\b \u0010!\u001A:\u0010$\u001A\u00020\u00002\b\b\u0002\u0010\u001B\u001A\u00020\u001A2\b\u0010\u001C\u001A\u0004\u0018\u00010\b2\u0012\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u001DH\u0003\u00F8\u0001\u0000\u00A2\u0006\u0004\b\"\u0010#\u001A7\u0010)\u001A\u00020\u00002\b\b\u0002\u0010\u001B\u001A\u00020\u001A2\u0006\u0010%\u001A\u00020\r2\u0006\u0010&\u001A\u00020\u00042\f\u0010(\u001A\b\u0012\u0004\u0012\u00020\u00000\'H\u0003\u00A2\u0006\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006-\u00B2\u0006\u000E\u0010,\u001A\u00020+8\n@\nX\u008A\u008E\u0002"}, d2 = {"Lkotlin/L;", "TextStyleAndFontPanelPreview", "(Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/textedit/contract/InputState;", "", "bold", "italic", "underLine", "Landroidx/compose/ui/text/style/x;", "align", "", "font", "", "Lcom/kakao/kandinsky/textedit/contract/FontData;", "fontList", "TextStyleAndFontPanel", "(Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Ljava/util/List;Landroidx/compose/runtime/o;II)V", "StylePanel", "(Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;Landroidx/compose/runtime/o;I)V", "fontCountList", "FontPanel", "(Ljava/util/List;Lcom/kakao/kandinsky/textedit/contract/InputState;Landroidx/compose/runtime/o;I)V", "T", "subListPerRow", "(Ljava/util/List;)Ljava/util/List;", "VerticalDivider", "Landroidx/compose/ui/w;", "modifier", "value", "Lkotlin/Function1;", "onChange", "iconResource", "StyleToggleButton", "(Landroidx/compose/ui/w;ZLU7/l;ILandroidx/compose/runtime/o;II)V", "AlignButton-aezQfng", "(Landroidx/compose/ui/w;Landroidx/compose/ui/text/style/x;LU7/l;Landroidx/compose/runtime/o;II)V", "AlignButton", "fontData", "selected", "Lkotlin/Function0;", "onClick", "FontToggleButton", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/textedit/contract/FontData;ZLU7/a;Landroidx/compose/runtime/o;II)V", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "textData", "textedit_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextStyleAndFontPanelKt {
    private static final void AlignButton-aezQfng(w w0, x x0, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xC4F2A13A);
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
            v2 |= (((s)o1).changed(x0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            long v3 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU();
            long v4 = b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
            KDButtonColors kDButtonColors0 = KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v3, 0L, v4, o1, KDButtonDefaults.$stable << 15, 11);
            ((s)o1).startReplaceGroup(0x6A215F18);
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0x380) == 0x100 ? 1 : 0) | ((v2 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new a(x0, l0) {
                    final l $onChange;
                    final x $value;

                    {
                        this.$value = x0;
                        this.$onChange = l0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        x x0 = this.$value;
                        androidx.compose.ui.text.style.w w0 = x.Companion;
                        boolean z = false;
                        if((x0 == null ? false : x.equals-impl0(x0.unbox-impl(), w0.getCenter-e0LSkKk()))) {
                            x x1 = x.box-impl(w0.getRight-e0LSkKk());
                            this.$onChange.invoke(x1);
                            return;
                        }
                        if((x0 == null ? false : x.equals-impl0(x0.unbox-impl(), w0.getRight-e0LSkKk()))) {
                            x x2 = x.box-impl(w0.getLeft-e0LSkKk());
                            this.$onChange.invoke(x2);
                            return;
                        }
                        int v = w0.getLeft-e0LSkKk();
                        if(x0 != null) {
                            z = x.equals-impl0(x0.unbox-impl(), v);
                        }
                        if(z) {
                            x x3 = x.box-impl(w0.getCenter-e0LSkKk());
                            this.$onChange.invoke(x3);
                            return;
                        }
                        x x4 = x.box-impl(w0.getRight-e0LSkKk());
                        this.$onChange.invoke(x4);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            KDButtonKt.KDIconButton(((a)object0), w2, x0 != null, kDButtonColors0, null, b.rememberComposableLambda(0x5F81BFB0, true, new p(x0) {
                final x $value;

                {
                    this.$value = x0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    int v1;
                    if((v & 11) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    x x0 = this.$value;
                    androidx.compose.ui.text.style.w w0 = x.Companion;
                    if((x0 == null ? false : x.equals-impl0(x0.unbox-impl(), w0.getCenter-e0LSkKk()))) {
                        v1 = drawable.style_align_center;
                    }
                    else if((x0 == null ? false : x.equals-impl0(x0.unbox-impl(), w0.getRight-e0LSkKk()))) {
                        v1 = drawable.style_align_right;
                    }
                    else {
                        v1 = (x0 == null ? false : x.equals-impl0(x0.unbox-impl(), w0.getLeft-e0LSkKk())) ? drawable.style_align_left : drawable.style_align_center;
                    }
                    IconKt.Icon-ww6aTOc(g.painterResource(v1, o0, 0), null, SizeKt.size-3ABfNKs(w.Companion, 28.0f), 0L, o0, 440, 8);
                }
            }, ((s)o1), 54), ((s)o1), v2 << 3 & 0x70 | 0x30000, 16);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, x0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final w $modifier;
                final l $onChange;
                final x $value;

                {
                    this.$modifier = w0;
                    this.$value = x0;
                    this.$onChange = l0;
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
                    TextStyleAndFontPanelKt.access$AlignButton-aezQfng(this.$modifier, this.$value, this.$onChange, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void FontPanel(List list0, InputState inputState0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x99AB57B5);
        i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 9.0f), o1, 6);
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(9.0f), androidx.compose.ui.g.Companion.getStart(), o1, 6);
        int v1 = k.getCurrentCompositeKeyHash(o1, 0);
        s s0 = (s)o1;
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w0 = n.materializeModifier(s0, w.Companion);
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
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        e.B(f1, s0, w0, s0, -935000128);
        for(Object object0: list0) {
            n0 n01 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(9.0f), androidx.compose.ui.g.Companion.getTop(), s0, 6);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w.Companion);
            f f3 = androidx.compose.ui.node.g.Companion;
            a a1 = f3.getConstructor();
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
            p p1 = z.e(f3, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p1);
            }
            Updater.set-impl(s0, w1, f3.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            s0.startReplaceGroup(820933706);
            for(Object object1: ((List)object0)) {
                FontData fontData0 = (FontData)object1;
                w w2 = X0.weight$default(y00, w.Companion, 1.0f, false, 2, null);
                boolean z = A.areEqual(fontData0.getResource(), inputState0.getValue());
                boolean z1 = true;
                s0.startReplaceGroup(0xF01EC0AC);
                if(((v & 0x70 ^ 0x30) <= 0x20 || !s0.changed(inputState0)) && (v & 0x30) != 0x20) {
                    z1 = false;
                }
                boolean z2 = s0.changed(fontData0);
                Object object2 = s0.rememberedValue();
                if((z1 | z2) != 0 || object2 == o.Companion.getEmpty()) {
                    object2 = new a(inputState0, fontData0) {
                        final InputState $font;
                        final FontData $it;

                        {
                            this.$font = inputState0;
                            this.$it = fontData0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$font.getOnChange().invoke(this.$it.getResource());
                        }
                    };
                    s0.updateRememberedValue(object2);
                }
                s0.endReplaceGroup();
                TextStyleAndFontPanelKt.FontToggleButton(w2, fontData0, !z, FunctionStateKt.skippableLambda(((a)object2), s0, 0), s0, 0, 0);
            }
            s0.endReplaceGroup();
            s0.endNode();
        }
        boolean z3 = !z.B(s0);
        u1 u10 = s0.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, inputState0, v) {
                final int $$changed;
                final InputState $font;
                final List $fontCountList;

                {
                    this.$fontCountList = list0;
                    this.$font = inputState0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextStyleAndFontPanelKt.access$FontPanel(this.$fontCountList, this.$font, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void FontToggleButton(w w0, FontData fontData0, boolean z, a a0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(2001655000);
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
            v2 |= (((s)o1).changed(fontData0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            w1 = (v1 & 1) == 0 ? w0 : w.Companion;
            long v3 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getSecondaryContainer-0d7_KjU();
            long v4 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getSecondaryContainer-0d7_KjU();
            long v5 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU();
            long v6 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getPrimary-0d7_KjU();
            KDButtonColors kDButtonColors0 = KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, v3, v5, v4, v6, o1, KDButtonDefaults.$stable << 15, 1);
            ((s)o1).startReplaceGroup(1790494326);
            r r0 = z ? null : androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getPrimary-0d7_KjU());
            ((s)o1).endReplaceGroup();
            KDButtonKt.KDButton(a0, w1, z, B.k.RoundedCornerShape-0680j_4(8.0f), kDButtonColors0, r0, null, null, b.rememberComposableLambda(0xD488894F, true, new q(fontData0) {
                final FontData $fontData;

                {
                    this.$fontData = fontData0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(C c0, o o0, int v) {
                    A.checkNotNullParameter(c0, "$this$KDButton");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getBodyMedium();
                    Integer integer0 = this.$fontData.getResource();
                    TextKt.Text--4IGK_g(this.$fontData.getAlias(), null, 0L, 0L, null, null, (integer0 == null ? null : u.FontFamily(new androidx.compose.ui.text.font.q[]{y.Font-YpTlLL0$default(integer0.intValue(), null, 0, 0, 14, null)})), 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFFBE);
                }
            }, ((s)o1), 54), ((s)o1), v2 >> 9 & 14 | 0x6000000 | v2 << 3 & 0x70 | v2 & 0x380, 0xC0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, fontData0, z, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final FontData $fontData;
                final w $modifier;
                final a $onClick;
                final boolean $selected;

                {
                    this.$modifier = w0;
                    this.$fontData = fontData0;
                    this.$selected = z;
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
                    TextStyleAndFontPanelKt.access$FontToggleButton(this.$modifier, this.$fontData, this.$selected, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void StylePanel(InputState inputState0, InputState inputState1, InputState inputState2, InputState inputState3, o o0, int v) {
        l l0;
        o o1 = ((s)o0).startRestartGroup(0xCAA1EEE4);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(inputState0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(inputState1) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(inputState2) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changed(inputState3) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU(SizeKt.height-3ABfNKs(t0, 50.0f), W0.INSTANCE.getColorScheme(o1, W0.$stable).getSecondaryContainer-0d7_KjU(), B.k.RoundedCornerShape-0680j_4(8.0f)), 4.0f);
            n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), androidx.compose.ui.g.Companion.getCenterVertically(), o1, 0x30);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            w w2 = SizeKt.fillMaxHeight$default(X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null), 0.0f, 1, null);
            TextStyleAndFontPanelKt.StyleToggleButton(w2, ((Boolean)inputState0.getValue()).booleanValue(), inputState0.getOnChange(), drawable.style_bold, ((s)o1), 0, 0);
            TextStyleAndFontPanelKt.VerticalDivider(((s)o1), 0);
            TextStyleAndFontPanelKt.StyleToggleButton(w2, ((Boolean)inputState1.getValue()).booleanValue(), inputState1.getOnChange(), drawable.style_italic, ((s)o1), 0, 0);
            TextStyleAndFontPanelKt.VerticalDivider(((s)o1), 0);
            TextStyleAndFontPanelKt.StyleToggleButton(w2, ((Boolean)inputState2.getValue()).booleanValue(), inputState2.getOnChange(), drawable.style_underline, ((s)o1), 0, 0);
            TextStyleAndFontPanelKt.VerticalDivider(((s)o1), 0);
            x x0 = inputState3 == null ? null : ((x)inputState3.getValue());
            if(inputState3 == null) {
                l0 = com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1.INSTANCE;
            }
            else {
                l0 = inputState3.getOnChange();
                if(l0 == null) {
                    l0 = com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1.INSTANCE;
                }
            }
            TextStyleAndFontPanelKt.AlignButton-aezQfng(w2, x0, l0, ((s)o1), 0, 0);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(inputState0, inputState1, inputState2, inputState3, v) {
                final int $$changed;
                final InputState $align;
                final InputState $bold;
                final InputState $italic;
                final InputState $underLine;

                {
                    this.$bold = inputState0;
                    this.$italic = inputState1;
                    this.$underLine = inputState2;
                    this.$align = inputState3;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextStyleAndFontPanelKt.access$StylePanel(this.$bold, this.$italic, this.$underLine, this.$align, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/style/x;", "it", "Lkotlin/L;", "invoke-aXe7zB0", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1.INSTANCE = new com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1();
            }

            public com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt.StylePanel.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-aXe7zB0(((x)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-aXe7zB0(int v) {
            }
        }

    }

    private static final void StyleToggleButton(w w0, boolean z, l l0, int v, o o0, int v1, int v2) {
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x396BBC47);
        if((v2 & 1) == 0) {
            v3 = (v1 & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x70) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x380) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0x1C00) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v3 & 5851) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            long v4 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU();
            KDButtonKt.KDIconToggleButton(z, l0, w2, false, KDButtonDefaults.INSTANCE.toggleButtonColors-dPtIKUs(0.0f, 0L, v4, 0L, 0L, 0L, 0L, o1, KDButtonDefaults.$stable << 21, 0x7B), null, b.rememberComposableLambda(0x84A1F272, true, new p(v) {
                final int $iconResource;

                {
                    this.$iconResource = v;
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
                    IconKt.Icon-ww6aTOc(g.painterResource(this.$iconResource, o0, 0), null, SizeKt.size-3ABfNKs(w.Companion, 28.0f), 0L, o0, 440, 8);
                }
            }, o1, 54), o1, v3 >> 3 & 0x70 | (v3 >> 3 & 14 | 0x180000) | v3 << 6 & 0x380, 40);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, z, l0, v, v1, v2) {
                final int $$changed;
                final int $$default;
                final int $iconResource;
                final w $modifier;
                final l $onChange;
                final boolean $value;

                {
                    this.$modifier = w0;
                    this.$value = z;
                    this.$onChange = l0;
                    this.$iconResource = v;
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
                    TextStyleAndFontPanelKt.access$StyleToggleButton(this.$modifier, this.$value, this.$onChange, this.$iconResource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TextStyleAndFontPanel(InputState inputState0, InputState inputState1, InputState inputState2, InputState inputState3, InputState inputState4, List list0, o o0, int v, int v1) {
        List list1;
        int v2;
        A.checkNotNullParameter(inputState0, "bold");
        A.checkNotNullParameter(inputState1, "italic");
        A.checkNotNullParameter(inputState2, "underLine");
        A.checkNotNullParameter(inputState4, "font");
        o o1 = ((s)o0).startRestartGroup(0x9FE611FA);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(inputState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(inputState1) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(inputState2) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changed(inputState3) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((0xE000 & v) == 0) {
            v2 |= (((s)o1).changed(inputState4) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x10000;
        }
        if((v1 & 0x20) != 0x20 || (0x5B6DB & v2) != 74898 || !((s)o1).getSkipping()) {
            List list2 = (v1 & 0x20) == 0 ? list0 : h0.emptyList();
            w w0 = PaddingKt.padding-3ABfNKs(w.Companion, 20.0f);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            TextStyleAndFontPanelKt.StylePanel(inputState0, inputState1, inputState2, inputState3, ((s)o1), v2 & 0x1FFE);
            List list3 = TextStyleAndFontPanelKt.subListPerRow(list2);
            ((s)o1).startReplaceGroup(0xEAF85274);
            if(!list3.isEmpty()) {
                TextStyleAndFontPanelKt.FontPanel(list3, inputState4, ((s)o1), v2 >> 9 & 0x70 | 8);
            }
            boolean z = !z.B(((s)o1));
            list1 = list2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            list1 = list0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(inputState0, inputState1, inputState2, inputState3, inputState4, list1, v, v1) {
                final int $$changed;
                final int $$default;
                final InputState $align;
                final InputState $bold;
                final InputState $font;
                final List $fontList;
                final InputState $italic;
                final InputState $underLine;

                {
                    this.$bold = inputState0;
                    this.$italic = inputState1;
                    this.$underLine = inputState2;
                    this.$align = inputState3;
                    this.$font = inputState4;
                    this.$fontList = list0;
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
                    TextStyleAndFontPanelKt.TextStyleAndFontPanel(this.$bold, this.$italic, this.$underLine, this.$align, this.$font, this.$fontList, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void TextStyleAndFontPanelPreview(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x5097035);
        if(v != 0 || !((s)o1).getSkipping()) {
            List list0 = h0.listOf(new FontData[]{new FontData("111", null), new FontData("나눔고딕", null, 2, null), new FontData("본고딕R", null, 2, null), new FontData("본명조", null, 2, null), new FontData("카카오산스", null, 2, null), new FontData("본고딕L", null, 2, null)});
            s s0 = (s)o1;
            s0.startReplaceGroup(0x9C8BCA0F);
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(new TextData("", 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FFE, null), null, 2, null);
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x9C8BCA60);
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new l(((D0)object0)) {
                    final D0 $textData$delegate;

                    {
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((TextData)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(TextData textData0) {
                        A.checkNotNullParameter(textData0, "data");
                        TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview$lambda$2(this.$textData$delegate, textData0);
                    }
                };
                s0.updateRememberedValue(object1);
            }
            s0.endReplaceGroup();
            Boolean boolean0 = Boolean.valueOf(TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$1(((D0)object0)).getBold());
            s0.startReplaceGroup(-1668560179);
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new l(((l)object1), ((D0)object0)) {
                    final l $onChange;
                    final D0 $textData$delegate;

                    {
                        this.$onChange = l0;
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Boolean)object0).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        TextData textData0 = TextData.copy-A15cKkk$default(TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview$lambda$1(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, z, false, false, 0, null, 0.0f, 0.0f, 0x3F7F, null);
                        this.$onChange.invoke(textData0);
                    }
                };
                s0.updateRememberedValue(object2);
            }
            s0.endReplaceGroup();
            InputState inputState0 = new InputState(boolean0, ((l)object2));
            Boolean boolean1 = Boolean.valueOf(TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$1(((D0)object0)).getItalic());
            s0.startReplaceGroup(-1668560074);
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = new l(((l)object1), ((D0)object0)) {
                    final l $onChange;
                    final D0 $textData$delegate;

                    {
                        this.$onChange = l0;
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Boolean)object0).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        TextData textData0 = TextData.copy-A15cKkk$default(TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview$lambda$1(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, z, false, 0, null, 0.0f, 0.0f, 0x3EFF, null);
                        this.$onChange.invoke(textData0);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            s0.endReplaceGroup();
            InputState inputState1 = new InputState(boolean1, ((l)object3));
            Boolean boolean2 = Boolean.valueOf(TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$1(((D0)object0)).getUnderLine());
            s0.startReplaceGroup(0x9C8BCBA7);
            Object object4 = s0.rememberedValue();
            if(object4 == n0.getEmpty()) {
                object4 = new l(((l)object1), ((D0)object0)) {
                    final l $onChange;
                    final D0 $textData$delegate;

                    {
                        this.$onChange = l0;
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Boolean)object0).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        TextData textData0 = TextData.copy-A15cKkk$default(TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview$lambda$1(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, z, 0, null, 0.0f, 0.0f, 0x3DFF, null);
                        this.$onChange.invoke(textData0);
                    }
                };
                s0.updateRememberedValue(object4);
            }
            s0.endReplaceGroup();
            InputState inputState2 = new InputState(boolean2, ((l)object4));
            x x0 = x.box-impl(TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$1(((D0)object0)).getAlign-e0LSkKk());
            s0.startReplaceGroup(0x9C8BCC13);
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new l(((l)object1), ((D0)object0)) {
                    final l $onChange;
                    final D0 $textData$delegate;

                    {
                        this.$onChange = l0;
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-aXe7zB0(((x)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-aXe7zB0(int v) {
                        TextData textData0 = TextData.copy-A15cKkk$default(TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview$lambda$1(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, v, null, 0.0f, 0.0f, 0x3BFF, null);
                        this.$onChange.invoke(textData0);
                    }
                };
                s0.updateRememberedValue(object5);
            }
            s0.endReplaceGroup();
            InputState inputState3 = new InputState(x0, ((l)object5));
            Integer integer0 = TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$1(((D0)object0)).getFont();
            s0.startReplaceGroup(0x9C8BCC79);
            Object object6 = s0.rememberedValue();
            if(object6 == n0.getEmpty()) {
                object6 = new l(((l)object1), ((D0)object0)) {
                    final l $onChange;
                    final D0 $textData$delegate;

                    {
                        this.$onChange = l0;
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Integer)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Integer integer0) {
                        TextData textData0 = TextData.copy-A15cKkk$default(TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview$lambda$1(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, 0, integer0, 0.0f, 0.0f, 0x37FF, null);
                        this.$onChange.invoke(textData0);
                    }
                };
                s0.updateRememberedValue(object6);
            }
            s0.endReplaceGroup();
            TextStyleAndFontPanelKt.TextStyleAndFontPanel(inputState0, inputState1, inputState2, inputState3, new InputState(integer0, ((l)object6)), list0, s0, 0, 0);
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
                    TextStyleAndFontPanelKt.access$TextStyleAndFontPanelPreview(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final TextData TextStyleAndFontPanelPreview$lambda$1(D0 d00) {
        return (TextData)d00.getValue();
    }

    private static final void TextStyleAndFontPanelPreview$lambda$2(D0 d00, TextData textData0) {
        d00.setValue(textData0);
    }

    private static final void VerticalDivider(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xEF17EFF6);
        if(v != 0 || !((s)o1).getSkipping()) {
            i1.Spacer(BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(PaddingKt.padding-VpY3zN4$default(w.Companion, 2.0f, 0.0f, 2, null), 1.0f, 25.0f), W0.INSTANCE.getColorScheme(o1, W0.$stable).getOutline-0d7_KjU(), null, 2, null), o1, 0);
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
                    TextStyleAndFontPanelKt.access$VerticalDivider(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$AlignButton-aezQfng(w w0, x x0, l l0, o o0, int v, int v1) {
        TextStyleAndFontPanelKt.AlignButton-aezQfng(w0, x0, l0, o0, v, v1);
    }

    public static final void access$FontPanel(List list0, InputState inputState0, o o0, int v) {
        TextStyleAndFontPanelKt.FontPanel(list0, inputState0, o0, v);
    }

    public static final void access$FontToggleButton(w w0, FontData fontData0, boolean z, a a0, o o0, int v, int v1) {
        TextStyleAndFontPanelKt.FontToggleButton(w0, fontData0, z, a0, o0, v, v1);
    }

    public static final void access$StylePanel(InputState inputState0, InputState inputState1, InputState inputState2, InputState inputState3, o o0, int v) {
        TextStyleAndFontPanelKt.StylePanel(inputState0, inputState1, inputState2, inputState3, o0, v);
    }

    public static final void access$StyleToggleButton(w w0, boolean z, l l0, int v, o o0, int v1, int v2) {
        TextStyleAndFontPanelKt.StyleToggleButton(w0, z, l0, v, o0, v1, v2);
    }

    public static final void access$TextStyleAndFontPanelPreview(o o0, int v) {
        TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview(o0, v);
    }

    public static final TextData access$TextStyleAndFontPanelPreview$lambda$1(D0 d00) {
        return TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$1(d00);
    }

    public static final void access$TextStyleAndFontPanelPreview$lambda$2(D0 d00, TextData textData0) {
        TextStyleAndFontPanelKt.TextStyleAndFontPanelPreview$lambda$2(d00, textData0);
    }

    public static final void access$VerticalDivider(o o0, int v) {
        TextStyleAndFontPanelKt.VerticalDivider(o0, v);
    }

    public static final List subListPerRow(List list0) {
        List list1;
        A.checkNotNullParameter(list0, "<this>");
        switch(list0.size()) {
            case 2: {
                list1 = f0.listOf(2);
                break;
            }
            case 3: {
                list1 = f0.listOf(3);
                break;
            }
            case 4: {
                list1 = h0.listOf(new Integer[]{2, 2});
                break;
            }
            case 5: {
                list1 = h0.listOf(new Integer[]{3, 2});
                break;
            }
            case 6: {
                list1 = h0.listOf(new Integer[]{3, 3});
                break;
            }
            case 7: {
                list1 = h0.listOf(new Integer[]{3, 2, 2});
                break;
            }
            case 8: {
                list1 = h0.listOf(new Integer[]{3, 3, 2});
                break;
            }
            case 9: {
                list1 = h0.listOf(new Integer[]{3, 3, 3});
                break;
            }
            default: {
                list1 = h0.emptyList();
            }
        }
        List list2 = new ArrayList();
        int v = 0;
        for(Object object0: list1) {
            int v1 = ((Number)object0).intValue() + v;
            list2.add(list0.subList(v, v1));
            v = v1;
        }
        return list2;
    }
}

