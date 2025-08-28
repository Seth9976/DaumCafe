package com.kakao.kandinsky.base.ui;

import U7.l;
import U7.p;
import android.content.res.Configuration;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import com.kakao.kandinsky.delegate.ImageLibrary;
import com.kakao.kandinsky.delegate.ImageLibraryKt;
import g0.A;
import g0.e;
import kotlin.L;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001AQ\u0010\r\u001A\u00020\f\"\u0004\b\u0000\u0010\u00002\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u0012²\u0006\u0016\u0010\u0010\u001A\u0004\u0018\u00010\u000F\"\u0004\b\u0000\u0010\u00008\n@\nX\u008A\u008E\u0002²\u0006\u0014\u0010\u0011\u001A\u0004\u0018\u00010\u000F\"\u0004\b\u0000\u0010\u00008\nX\u008A\u0084\u0002"}, d2 = {"T", "model", "", "resizeToViewSize", "", "contentDescription", "Landroidx/compose/ui/w;", "modifier", "Landroidx/compose/ui/g;", "alignment", "Landroidx/compose/ui/layout/B;", "contentScale", "Lkotlin/L;", "AsyncImage", "(Ljava/lang/Object;ZLjava/lang/String;Landroidx/compose/ui/w;Landroidx/compose/ui/g;Landroidx/compose/ui/layout/B;Landroidx/compose/runtime/o;II)V", "Lg0/A;", "viewSize", "requireSize", "base_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KDAsyncImageKt {
    public static final void AsyncImage(Object object0, boolean z, String s, w w0, g g0, B b0, o o0, int v, int v1) {
        g g1;
        boolean z1;
        w w3;
        B b1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xC3516410);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(object0) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            w1 = w0;
        }
        else if((v & 0x1C00) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x800 : 0x400);
        }
        else {
            w1 = w0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0xE000) == 0) {
            v2 |= (((s)o1).changed(g0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            b1 = b0;
        }
        else if((v & 0x70000) == 0) {
            b1 = b0;
            v2 |= (((s)o1).changed(b1) ? 0x20000 : 0x10000);
        }
        else {
            b1 = b0;
        }
        if((0x5B6DB & v2) != 74898 || !((s)o1).getSkipping()) {
            boolean z2 = (v1 & 2) == 0 ? z : true;
            w w2 = (v1 & 8) == 0 ? w1 : w.Companion;
            g g2 = (v1 & 16) == 0 ? g0 : g.Companion.getCenter();
            if((v1 & 0x20) != 0) {
                b1 = B.Companion.getFit();
            }
            ((s)o1).startReplaceGroup(0x792841FA);
            Configuration configuration0 = (Configuration)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            e e0 = (e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            long v3 = g0.B.IntSize(e0.roundToPx-0680j_4(((float)configuration0.screenWidthDp)), e0.roundToPx-0680j_4(((float)configuration0.screenHeightDp)));
            ((s)o1).endReplaceGroup();
            ((s)o1).startReplaceGroup(2032681642);
            Object object1 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            A a0 = KDAsyncImageKt.AsyncImage$lambda$3(((D0)object1));
            ((s)o1).startReplaceGroup(2032681699);
            boolean z3 = ((s)o1).changed(a0);
            Object object2 = ((s)o1).rememberedValue();
            if(((v2 & 0x70) == 0x20 | z3) != 0 || object2 == n0.getEmpty()) {
                object2 = S1.mutableStateOf$default((z2 ? KDAsyncImageKt.AsyncImage$lambda$3(((D0)object1)) : A.box-impl(v3)), null, 2, null);
                ((s)o1).updateRememberedValue(object2);
            }
            ((s)o1).endReplaceGroup();
            Object object3 = ((s)o1).consume(ImageLibraryKt.getLocalImageLibrary());
            if(((ImageLibrary)object3) == null) {
                w3 = w2;
            }
            else {
                A a1 = KDAsyncImageKt.AsyncImage$lambda$6(((D0)object2));
                ((s)o1).startReplaceGroup(0x7928440C);
                Object object4 = ((s)o1).rememberedValue();
                if(object4 == n0.getEmpty()) {
                    object4 = new l(((D0)object1)) {
                        final D0 $viewSize$delegate;

                        {
                            this.$viewSize$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((N)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(N n0) {
                            kotlin.jvm.internal.A.checkNotNullParameter(n0, "it");
                            A a0 = A.box-impl(n0.getSize-YbymL2g());
                            KDAsyncImageKt.access$AsyncImage$lambda$4(this.$viewSize$delegate, a0);
                        }
                    };
                    ((s)o1).updateRememberedValue(object4);
                }
                ((s)o1).endReplaceGroup();
                w3 = w2;
                ((ImageLibrary)object3).AsyncImage-v934gDM(object0, a1, s, B0.onGloballyPositioned(w2, ((l)object4)), g2, b1, ((s)o1), 0x200000 | v2 & 8 | v2 & 14 | v2 & 0x380 | 0xE000 & v2 | v2 & 0x70000);
            }
            w1 = w3;
            z1 = z2;
            g1 = g2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z1 = z;
            g1 = g0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, z1, s, w1, g1, b1, v, v1) {
                final int $$changed;
                final int $$default;
                final g $alignment;
                final String $contentDescription;
                final B $contentScale;
                final Object $model;
                final w $modifier;
                final boolean $resizeToViewSize;

                {
                    this.$model = object0;
                    this.$resizeToViewSize = z;
                    this.$contentDescription = s;
                    this.$modifier = w0;
                    this.$alignment = g0;
                    this.$contentScale = b0;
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
                    KDAsyncImageKt.AsyncImage(this.$model, this.$resizeToViewSize, this.$contentDescription, this.$modifier, this.$alignment, this.$contentScale, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final A AsyncImage$lambda$3(D0 d00) {
        return (A)d00.getValue();
    }

    private static final void AsyncImage$lambda$4(D0 d00, A a0) {
        d00.setValue(a0);
    }

    private static final A AsyncImage$lambda$6(D0 d00) {
        return (A)d00.getValue();
    }

    public static final void access$AsyncImage$lambda$4(D0 d00, A a0) {
        KDAsyncImageKt.AsyncImage$lambda$4(d00, a0);
    }
}

