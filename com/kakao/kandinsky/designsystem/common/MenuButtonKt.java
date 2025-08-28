package com.kakao.kandinsky.designsystem.common;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.material3.Z;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001A/\u0010\u0007\u001A\u00020\u00052\b\b\u0001\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001A7\u0010\u000B\u001A\u00020\u00052\b\b\u0001\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000B\u0010\f\u001A!\u0010\u000E\u001A\u00020\u00052\b\b\u0001\u0010\u0001\u001A\u00020\u00002\u0006\u0010\r\u001A\u00020\u0002H\u0003¢\u0006\u0004\b\u000E\u0010\u000F\"\u0017\u0010\u0011\u001A\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001A\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"", "iconResource", "", "title", "Lkotlin/Function0;", "Lkotlin/L;", "onClick", "MenuIconTextButton", "(ILjava/lang/String;LU7/a;Landroidx/compose/runtime/o;I)V", "", "selected", "MenuIconTextToggleButton", "(ILjava/lang/String;ZLU7/a;Landroidx/compose/runtime/o;I)V", "text", "DefaultIconTextContent", "(ILjava/lang/String;Landroidx/compose/runtime/o;I)V", "Lg0/j;", "MenuButtonWidth", "F", "getMenuButtonWidth", "()F", "MenuButtonHeight", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MenuButtonKt {
    private static final float MenuButtonHeight;
    private static final float MenuButtonWidth;

    static {
        MenuButtonKt.MenuButtonWidth = 50.0f;
        MenuButtonKt.MenuButtonHeight = 48.0f;
    }

    private static final void DefaultIconTextContent(int v, String s, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(460068839);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            long v3 = ((b0)s1.consume(Z.getLocalContentColor())).unbox-impl();
            t t0 = w.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterHorizontally(), s1, 54);
            int v4 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s1, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a0);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v4)) {
                z.w(v4, s1, v4, p0);
            }
            Updater.set-impl(s1, w0, f1.getSetModifier());
            Painter painter0 = Z.g.painterResource(v, s1, v2 & 14);
            w w1 = SizeKt.size-3ABfNKs(t0, 28.0f);
            s1.startReplaceGroup(1122067041);
            int v5 = Long.compare(v3, 16L);
            long v6 = v5 == 0 ? W0.INSTANCE.getColorScheme(s1, W0.$stable).getSecondary-0d7_KjU() : v3;
            s1.endReplaceGroup();
            IconKt.Icon-ww6aTOc(painter0, null, w1, v6, s1, 440, 0);
            i1.Spacer(SizeKt.height-3ABfNKs(t0, 3.0f), s1, 6);
            k0 k00 = W0.INSTANCE.getTypography(s1, W0.$stable).getBodySmall();
            s1.startReplaceGroup(0x42E1634F);
            long v7 = v5 == 0 ? W0.INSTANCE.getColorScheme(s1, W0.$stable).getOnSurface-0d7_KjU() : v3;
            s1.endReplaceGroup();
            TextKt.Text--4IGK_g(s, null, v7, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s1, v2 >> 3 & 14, 0, 0xFFFA);
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, s, v1) {
                final int $$changed;
                final int $iconResource;
                final String $text;

                {
                    this.$iconResource = v;
                    this.$text = s;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MenuButtonKt.access$DefaultIconTextContent(this.$iconResource, this.$text, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void MenuIconTextButton(int v, String s, a a0, o o0, int v1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0x21AF580E);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.size-VpY3zN4(w.Companion, MenuButtonKt.MenuButtonWidth, MenuButtonKt.MenuButtonHeight);
            long v3 = b0.Companion.getUnspecified-0d7_KjU();
            KDButtonKt.KDIconButton(a0, w0, false, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v3, 0L, 0L, o1, 0x30180, 27), null, b.rememberComposableLambda(-749985404, true, new p(v, s) {
                final int $iconResource;
                final String $title;

                {
                    this.$iconResource = v;
                    this.$title = s;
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
                    MenuButtonKt.access$DefaultIconTextContent(this.$iconResource, this.$title, o0, 0);
                }
            }, o1, 54), o1, v2 >> 6 & 14 | 0x30030, 20);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, s, a0, v1) {
                final int $$changed;
                final int $iconResource;
                final a $onClick;
                final String $title;

                {
                    this.$iconResource = v;
                    this.$title = s;
                    this.$onClick = a0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MenuButtonKt.MenuIconTextButton(this.$iconResource, this.$title, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void MenuIconTextToggleButton(int v, String s, boolean z, a a0, o o0, int v1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(-766424906);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startReplaceGroup(0xCD1A6B04);
            Object object0 = ((s)o1).rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new l(a0) {
                    final a $onClick;

                    {
                        this.$onClick = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Boolean)object0).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        this.$onClick.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w0 = SizeKt.size-VpY3zN4(w.Companion, MenuButtonKt.MenuButtonWidth, MenuButtonKt.MenuButtonHeight);
            long v3 = b0.Companion.getUnspecified-0d7_KjU();
            long v4 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getPrimary-0d7_KjU();
            KDButtonKt.KDIconToggleButton(z, ((l)object0), w0, false, KDButtonDefaults.INSTANCE.toggleButtonColors-dPtIKUs(0.0f, 0L, v3, 0L, 0L, 0L, v4, ((s)o1), 0xC00180, 59), null, b.rememberComposableLambda(0x28D2A021, true, new p(v, s) {
                final int $iconResource;
                final String $title;

                {
                    this.$iconResource = v;
                    this.$title = s;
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
                    MenuButtonKt.access$DefaultIconTextContent(this.$iconResource, this.$title, o0, 0);
                }
            }, ((s)o1), 54), ((s)o1), v2 >> 6 & 14 | 0x180180, 40);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, s, z, a0, v1) {
                final int $$changed;
                final int $iconResource;
                final a $onClick;
                final boolean $selected;
                final String $title;

                {
                    this.$iconResource = v;
                    this.$title = s;
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MenuButtonKt.MenuIconTextToggleButton(this.$iconResource, this.$title, this.$selected, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$DefaultIconTextContent(int v, String s, o o0, int v1) {
        MenuButtonKt.DefaultIconTextContent(v, s, o0, v1);
    }

    public static final float getMenuButtonWidth() {
        return MenuButtonKt.MenuButtonWidth;
    }
}

