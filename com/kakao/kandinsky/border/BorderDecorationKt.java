package com.kakao.kandinsky.border;

import O.l;
import U7.a;
import U7.p;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.Border;
import com.kakao.kandinsky.designsystem.common.ModifierKt;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import g0.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\'\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Border;", "border", "LO/l;", "displayRect", "", "enabled", "Lkotlin/L;", "BorderDecoration", "(Lcom/kakao/kandinsky/core/kdphoto/Border;LO/l;ZLandroidx/compose/runtime/o;I)V", "border_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class BorderDecorationKt {
    public static final void BorderDecoration(Border border0, l l0, boolean z, o o0, int v) {
        A.checkNotNullParameter(border0, "border");
        A.checkNotNullParameter(l0, "displayRect");
        o o1 = ((s)o0).startRestartGroup(0x424AC7F2);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(border0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(l0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            if(A.areEqual(border0, Border.Companion.getORIGIN())) {
                u1 u10 = ((s)o1).endRestartGroup();
                if(u10 != null) {
                    ((RecomposeScopeImpl)u10).updateScope(new p(border0, l0, z, v) {
                        final int $$changed;
                        final Border $border;
                        final l $displayRect;
                        final boolean $enabled;

                        {
                            this.$border = border0;
                            this.$displayRect = l0;
                            this.$enabled = z;
                            this.$$changed = v;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            BorderDecorationKt.BorderDecoration(this.$border, this.$displayRect, this.$enabled, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                        }
                    });
                }
                return;
            }
            long v2 = DpExtensionKt.toDpSize-Pq9zytI(l0.getSize-NH-jbRc(), o1, 0);
            float f = Math.min(q.getWidth-D9Ej5fM(v2), q.getHeight-D9Ej5fM(v2)) / 5.0f;
            t t0 = w.Companion;
            w w0 = OffsetKt.offset-VpY3zN4(SizeKt.size-6HolHcs(t0, v2), DpExtensionKt.toDp(l0.getLeft(), o1, 0), DpExtensionKt.toDp(l0.getTop(), o1, 0));
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p0 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f2.getSetModifier());
            Painter painter0 = Z.g.painterResource(border0.getIconLeftTop(), ((s)o1), 0);
            w w2 = SizeKt.size-VpY3zN4(t0, f, f);
            ImageKt.Image(painter0, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w2, d0.getTopStart()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter1 = Z.g.painterResource(border0.getIconTop(), ((s)o1), 0);
            w w3 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, f), 0.0f, 1, null), f, 0.0f, 2, null);
            ImageKt.Image(painter1, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w3, d0.getTopCenter()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter2 = Z.g.painterResource(border0.getIconRightTop(), ((s)o1), 0);
            w w4 = SizeKt.size-VpY3zN4(t0, f, f);
            ImageKt.Image(painter2, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w4, d0.getTopEnd()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter3 = Z.g.painterResource(border0.getIconLeft(), ((s)o1), 0);
            w w5 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(t0, f), 0.0f, 1, null), 0.0f, f, 1, null);
            ImageKt.Image(painter3, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w5, d0.getCenterStart()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter4 = Z.g.painterResource(border0.getIconRight(), ((s)o1), 0);
            w w6 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(t0, f), 0.0f, 1, null), 0.0f, f, 1, null);
            ImageKt.Image(painter4, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w6, d0.getCenterEnd()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter5 = Z.g.painterResource(border0.getIconLeftBottom(), ((s)o1), 0);
            w w7 = SizeKt.size-VpY3zN4(t0, f, f);
            ImageKt.Image(painter5, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w7, d0.getBottomStart()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter6 = Z.g.painterResource(border0.getIconBottom(), ((s)o1), 0);
            w w8 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, f), 0.0f, 1, null), f, 0.0f, 2, null);
            ImageKt.Image(painter6, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w8, d0.getBottomCenter()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            Painter painter7 = Z.g.painterResource(border0.getIconRightBottom(), ((s)o1), 0);
            w w9 = SizeKt.size-VpY3zN4(t0, f, f);
            ImageKt.Image(painter7, null, ModifierKt.enabled(BoxScopeInstance.INSTANCE.align(w9, d0.getBottomEnd()), z), null, B.Companion.getFillBounds(), 0.0f, null, ((s)o1), 0x6038, 104);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(border0, l0, z, v) {
                final int $$changed;
                final Border $border;
                final l $displayRect;
                final boolean $enabled;

                {
                    this.$border = border0;
                    this.$displayRect = l0;
                    this.$enabled = z;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BorderDecorationKt.BorderDecoration(this.$border, this.$displayRect, this.$enabled, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

