package com.kakao.kandinsky.decoration;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A)\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/TextData;", "textData", "", "scale", "Landroidx/compose/ui/w;", "modifier", "Lkotlin/L;", "Text", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;FLandroidx/compose/ui/w;Landroidx/compose/runtime/o;II)V", "decoration_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextKt {
    public static final void Text(TextData textData0, float f, w w0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(textData0, "textData");
        o o1 = ((s)o0).startRestartGroup(0xF20F94B0);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(textData0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 4) == 0 ? w0 : w.Companion;
            d d0 = g.Companion;
            boolean z = true;
            w w3 = SizeKt.size-6HolHcs(SizeKt.wrapContentSize(w2, d0.getTopStart(), true), DpExtensionKt.toDpSize-Pq9zytI(textData0.getBoundsSize-NH-jbRc(), o1, 0));
            ((s)o1).startReplaceGroup(0x96FB4A2D);
            if((v2 & 0x70) != 0x20) {
                z = false;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new l(f) {
                    final float $scale;

                    {
                        this.$scale = f;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(x0 x00) {
                        A.checkNotNullParameter(x00, "$this$graphicsLayer");
                        ((q1)x00).setTransformOrigin-__ExYCQ(K1.TransformOrigin(0.0f, 0.0f));
                        ((q1)x00).setScaleX(this.$scale);
                        ((q1)x00).setScaleY(this.$scale);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w4 = BackgroundKt.background-bw27NRU$default(w0.graphicsLayer(w3, ((l)object0)), textData0.getBackgroundWithAlpha-0d7_KjU(), null, 2, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v3 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(((s)o1), w4);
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
            Updater.set-impl(((s)o2), w5, f2.getSetModifier());
            BasicTextKt.BasicText-VhcvRP8(textData0.getText(), null, textData0.getTextStyle(((s)o1), v2 & 14), null, 0, false, 0, 0, null, ((s)o1), 0, 506);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textData0, f, w1, v, v1) {
                final int $$changed;
                final int $$default;
                final w $modifier;
                final float $scale;
                final TextData $textData;

                {
                    this.$textData = textData0;
                    this.$scale = f;
                    this.$modifier = w0;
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
                    TextKt.Text(this.$textData, this.$scale, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

