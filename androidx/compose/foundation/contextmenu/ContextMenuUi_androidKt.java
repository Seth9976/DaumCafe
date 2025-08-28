package androidx.compose.foundation.contextmenu;

import B.k;
import U7.l;
import U7.p;
import U7.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.u;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class ContextMenuUi_androidKt {
    public static final u a;
    public static final a b;

    static {
        ContextMenuUi_androidKt.a = new u(true, false, false, false, 14, null);
        ContextMenuUi_androidKt.b = new a(b0.Companion.getWhite-0d7_KjU(), b0.Companion.getBlack-0d7_KjU(), b0.Companion.getBlack-0d7_KjU(), b0.copy-wmQWz5c$default(b0.Companion.getBlack-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(b0.Companion.getBlack-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    public static final void ContextMenuColumn(a a0, w w0, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xC916B2E3);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(a0) ? 4 : 2) | v : v;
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
            w w3 = ScrollKt.verticalScroll$default(PaddingKt.padding-VpY3zN4$default(IntrinsicKt.width(BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.q.shadow-s4CzXII$default(w2, e.INSTANCE.getMenuContainerElevation-D9Ej5fM(), k.RoundedCornerShape-0680j_4(e.INSTANCE.getCornerRadius-D9Ej5fM()), false, 0L, 0L, 28, null), a0.getBackgroundColor-0d7_KjU(), null, 2, null), IntrinsicSize.Max), 0.0f, e.INSTANCE.getVerticalPadding-D9Ej5fM(), 1, null), ScrollKt.rememberScrollState(0, o1, 0, 1), false, null, false, 14, null);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o1, 0);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            q0.invoke(H.INSTANCE, ((s)o1), ((int)((v2 << 3 & 0x1C00) >> 6 & 0x70 | 6)));
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final a $colors;
                final q $content;
                final w $modifier;

                {
                    this.$colors = a0;
                    this.$modifier = w0;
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
                    ContextMenuUi_androidKt.ContextMenuColumn(this.$colors, this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @SuppressLint({"ComposableLambdaParameterPosition"})
    public static final void ContextMenuItem(String s, boolean z, a a0, w w0, q q0, U7.a a1, o o0, int v, int v1) {
        q q2;
        w w1;
        q q1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x2F25FB7F);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            q1 = q0;
        }
        else if((v & 0x6000) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x4000 : 0x2000);
        }
        else {
            q1 = q0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 8) == 0 ? w0 : w.Companion;
            if((v1 & 16) != 0) {
                q1 = null;
            }
            e e0 = e.INSTANCE;
            androidx.compose.ui.f f0 = e0.getLabelVerticalTextAlignment();
            t t0 = Arrangement.INSTANCE.spacedBy-0680j_4(e0.getHorizontalPadding-D9Ej5fM());
            s s1 = (s)o1;
            Object object0 = s1.rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((0x70000 & v2) == 0x20000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new U7.a(z, a1) {
                    final boolean $enabled;
                    final U7.a $onClick;

                    {
                        this.$enabled = z;
                        this.$onClick = a0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(this.$enabled) {
                            this.$onClick.invoke();
                        }
                    }
                };
                s1.updateRememberedValue(object0);
            }
            w w3 = PaddingKt.padding-VpY3zN4$default(SizeKt.sizeIn-qDBjuR0(SizeKt.fillMaxWidth$default(ClickableKt.clickable-XHw0xAI$default(w2, z, s, null, ((U7.a)object0), 4, null), 0.0f, 1, null), e0.getContainerWidthMin-D9Ej5fM(), e0.getListItemHeight-D9Ej5fM(), e0.getContainerWidthMax-D9Ej5fM(), e0.getListItemHeight-D9Ej5fM()), e0.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null);
            n0 n00 = W0.rowMeasurePolicy(t0, f0, s1, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f1 = s1.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s1, w3);
            f f2 = androidx.compose.ui.node.g.Companion;
            U7.a a2 = f2.getConstructor();
            if(s1.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a2);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f2, s1, n00, s1, f1);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v3)) {
                z.w(v3, s1, v3, p0);
            }
            Updater.set-impl(s1, w4, f2.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            if(q1 == null) {
                s1.startReplaceGroup(0x210E0CCD);
            }
            else {
                s1.startReplaceGroup(0x210E0CCE);
                w w5 = SizeKt.requiredSizeIn-qDBjuR0$default(w.Companion, e0.getIconSize-D9Ej5fM(), 0.0f, e0.getIconSize-D9Ej5fM(), e0.getIconSize-D9Ej5fM(), 2, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
                androidx.compose.runtime.F f3 = s1.getCurrentCompositionLocalMap();
                w w6 = n.materializeModifier(s1, w5);
                U7.a a3 = f2.getConstructor();
                if(s1.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a3);
                }
                else {
                    s1.useNode();
                }
                p p1 = z.e(f2, s1, n01, s1, f3);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v4)) {
                    z.w(v4, s1, v4, p1);
                }
                Updater.set-impl(s1, w6, f2.getSetModifier());
                q1.invoke(b0.box-impl((z ? a0.getIconColor-0d7_KjU() : a0.getDisabledIconColor-0d7_KjU())), s1, 0);
                s1.endNode();
            }
            s1.endReplaceGroup();
            k0 k00 = e0.textStyle-8_81llA((z ? a0.getTextColor-0d7_KjU() : a0.getDisabledTextColor-0d7_KjU()));
            q2 = q1;
            BasicTextKt.BasicText-VhcvRP8(s, y00.weight(w.Companion, 1.0f, true), k00, null, 0, false, 1, 0, null, s1, v2 & 14 | 0x180000, 440);
            s1.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            q2 = q1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, z, a0, w1, q2, a1, v, v1) {
                final int $$changed;
                final int $$default;
                final a $colors;
                final boolean $enabled;
                final String $label;
                final q $leadingIcon;
                final w $modifier;
                final U7.a $onClick;

                {
                    this.$label = s;
                    this.$enabled = z;
                    this.$colors = a0;
                    this.$modifier = w0;
                    this.$leadingIcon = q0;
                    this.$onClick = a1;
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
                    ContextMenuUi_androidKt.ContextMenuItem(this.$label, this.$enabled, this.$colors, this.$modifier, this.$leadingIcon, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ContextMenuPopup(androidx.compose.ui.window.t t0, U7.a a0, w w0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(712057293);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 4) != 0) {
                w0 = w.Companion;
            }
            ContextMenuUi_androidKt.ContextMenuPopup(t0, a0, w0, ContextMenuUi_androidKt.computeContextMenuColors(0, 0, o1, 0, 3), l0, o1, v2 & 0x3FE | v2 << 3 & 0xE000, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(t0, a0, w0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $contextMenuBuilderBlock;
                final w $modifier;
                final U7.a $onDismiss;
                final androidx.compose.ui.window.t $popupPositionProvider;

                {
                    this.$popupPositionProvider = t0;
                    this.$onDismiss = a0;
                    this.$modifier = w0;
                    this.$contextMenuBuilderBlock = l0;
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
                    ContextMenuUi_androidKt.ContextMenuPopup(this.$popupPositionProvider, this.$onDismiss, this.$modifier, this.$contextMenuBuilderBlock, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ContextMenuPopup(androidx.compose.ui.window.t t0, U7.a a0, w w0, a a1, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x56425B5B);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(a1) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 4) == 0 ? w1 : w.Companion;
            androidx.compose.runtime.internal.a a2 = b.rememberComposableLambda(0x2F709E7D, true, new p(a1, w2, l0) {
                final a $colors;
                final l $contextMenuBuilderBlock;
                final w $modifier;

                {
                    this.$colors = a0;
                    this.$modifier = w0;
                    this.$contextMenuBuilderBlock = l0;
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
                    androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x44F1A924, true, new q(this.$colors) {
                        final a $colors;
                        final l $contextMenuBuilderBlock;

                        {
                            this.$contextMenuBuilderBlock = l0;
                            this.$colors = a0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((G)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(G g0, o o0, int v) {
                            if((v & 17) == 16 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            Object object0 = ((s)o0).rememberedValue();
                            if(object0 == o.Companion.getEmpty()) {
                                object0 = new ContextMenuScope();
                                ((s)o0).updateRememberedValue(object0);
                            }
                            ((ContextMenuScope)object0).clear$foundation_release();
                            this.$contextMenuBuilderBlock.invoke(((ContextMenuScope)object0));
                            ((ContextMenuScope)object0).Content$foundation_release(this.$colors, ((s)o0), 0);
                        }
                    }, o0, 54);
                    ContextMenuUi_androidKt.ContextMenuColumn(this.$colors, this.$modifier, a0, o0, 0x180, 0);
                }
            }, o1, 54);
            AndroidPopup_androidKt.Popup(t0, a0, ContextMenuUi_androidKt.a, a2, o1, v2 & 14 | 0xD80 | v2 & 0x70, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(t0, a0, w1, a1, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final a $colors;
                final l $contextMenuBuilderBlock;
                final w $modifier;
                final U7.a $onDismiss;
                final androidx.compose.ui.window.t $popupPositionProvider;

                {
                    this.$popupPositionProvider = t0;
                    this.$onDismiss = a0;
                    this.$modifier = w0;
                    this.$colors = a1;
                    this.$contextMenuBuilderBlock = l0;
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
                    ContextMenuUi_androidKt.ContextMenuPopup(this.$popupPositionProvider, this.$onDismiss, this.$modifier, this.$colors, this.$contextMenuBuilderBlock, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final a computeContextMenuColors(int v, int v1, o o0, int v2, int v3) {
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Configuration configuration0 = (Configuration)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        boolean z = ((s)o0).changed(context0);
        boolean z1 = ((s)o0).changed(configuration0);
        Object object0 = ((s)o0).rememberedValue();
        if((z1 | z) != 0 || object0 == o.Companion.getEmpty()) {
            a a0 = ContextMenuUi_androidKt.b;
            long v4 = a0.getBackgroundColor-0d7_KjU();
            TypedArray typedArray0 = context0.obtainStyledAttributes(((v3 & 1) == 0 ? v : 0x1030086), new int[]{0x1010031});
            int v5 = e0.toArgb-8_81llA(v4);
            int v6 = typedArray0.getColor(0, v5);
            typedArray0.recycle();
            if(v6 != v5) {
                v4 = e0.Color(v6);
            }
            TypedArray typedArray1 = context0.obtainStyledAttributes(((v3 & 2) == 0 ? v1 : 0x1030080), new int[]{0x1010036});
            ColorStateList colorStateList0 = typedArray1.getColorStateList(0);
            typedArray1.recycle();
            long v7 = a0.getTextColor-0d7_KjU();
            int v8 = e0.toArgb-8_81llA(v7);
            Integer integer0 = null;
            Integer integer1 = colorStateList0 == null ? null : colorStateList0.getColorForState(new int[]{0x101009E}, v8);
            if(integer1 != null && ((int)integer1) != v8) {
                v7 = e0.Color(((int)integer1));
            }
            long v9 = a0.getDisabledTextColor-0d7_KjU();
            int v10 = e0.toArgb-8_81llA(v9);
            if(colorStateList0 != null) {
                integer0 = colorStateList0.getColorForState(new int[]{0xFEFEFF62}, v10);
            }
            long v11 = integer0 == null || ((int)integer0) == v10 ? v9 : e0.Color(((int)integer0));
            object0 = new a(v4, v7, v7, v11, v11, null);
            ((s)o0).updateRememberedValue(object0);
        }
        return (a)object0;
    }

    public static final a getDefaultContextMenuColors() {
        return ContextMenuUi_androidKt.b;
    }

    public static void getDefaultContextMenuColors$annotations() {
    }
}

