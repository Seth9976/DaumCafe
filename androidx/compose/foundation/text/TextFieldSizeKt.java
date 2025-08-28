package androidx.compose.foundation.text;

import U7.l;
import U7.q;
import Z7.B;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.m0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.A;
import g0.c;
import g0.e;
import kotlin.L;

public abstract class TextFieldSizeKt {
    public static final w textFieldMinSize(w w0, k0 k00) {
        return n.composed$default(w0, null, new q(k00) {
            final k0 $style;

            {
                this.$style = k00;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x5E56A525);
                e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
                androidx.compose.ui.text.font.s s0 = (androidx.compose.ui.text.font.s)((s)o0).consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                Object object0 = ((s)o0).consume(CompositionLocalsKt.getLocalLayoutDirection());
                boolean z = ((s)o0).changed(this.$style);
                boolean z1 = ((s)o0).changed(((LayoutDirection)object0));
                k0 k00 = this.$style;
                Object object1 = ((s)o0).rememberedValue();
                if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = m0.resolveDefaults(k00, ((LayoutDirection)object0));
                    ((s)o0).updateRememberedValue(object1);
                }
                boolean z2 = ((s)o0).changed(s0);
                boolean z3 = ((s)o0).changed(((k0)object1));
                Object object2 = ((s)o0).rememberedValue();
                if((z2 | z3) != 0 || object2 == o.Companion.getEmpty()) {
                    t t0 = ((k0)object1).getFontFamily();
                    T t1 = ((k0)object1).getFontWeight();
                    if(t1 == null) {
                        t1 = T.Companion.getNormal();
                    }
                    H h0 = ((k0)object1).getFontStyle-4Lr2A7w();
                    int v1 = h0 == null ? H.Companion.getNormal-_-LCdwA() : h0.unbox-impl();
                    J j0 = ((k0)object1).getFontSynthesis-ZQGJjVo();
                    object2 = ((FontFamilyResolverImpl)s0).resolve-DPcqOEQ(t0, t1, v1, (j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl()));
                    ((s)o0).updateRememberedValue(object2);
                }
                k0 k01 = this.$style;
                Object object3 = ((s)o0).rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object3 == n0.getEmpty()) {
                    object3 = new b0(((LayoutDirection)object0), e0, s0, k01, androidx.compose.foundation.text.TextFieldSizeKt.textFieldMinSize.1.invoke$lambda$2(((a2)object2)));
                    ((s)o0).updateRememberedValue(object3);
                }
                ((b0)object3).update(((LayoutDirection)object0), e0, s0, ((k0)object1), androidx.compose.foundation.text.TextFieldSizeKt.textFieldMinSize.1.invoke$lambda$2(((a2)object2)));
                androidx.compose.ui.t t2 = w.Companion;
                boolean z4 = ((s)o0).changedInstance(((b0)object3));
                Object object4 = ((s)o0).rememberedValue();
                if(z4 || object4 == n0.getEmpty()) {
                    object4 = new q() {
                        final b0 $minSizeState;

                        {
                            this.$minSizeState = b00;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            return this.invoke-3p2s80s(((q0)object0), ((androidx.compose.ui.layout.m0)object1), ((c)object2).unbox-impl());
                        }

                        public final o0 invoke-3p2s80s(q0 q00, androidx.compose.ui.layout.m0 m00, long v) {
                            long v1 = this.$minSizeState.getMinSize-YbymL2g();
                            N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, B.coerceIn(A.getWidth-impl(v1), c.getMinWidth-impl(v), c.getMaxWidth-impl(v)), 0, B.coerceIn(A.getHeight-impl(v1), c.getMinHeight-impl(v), c.getMaxHeight-impl(v)), 0, 10, null));
                            return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
                                final N0 $measured;

                                {
                                    this.$measured = n00;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((M0)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(M0 m00) {
                                    M0.placeRelative$default(m00, this.$measured, 0, 0, 0.0f, 4, null);
                                }
                            }, 4, null);
                        }
                    };
                    ((s)o0).updateRememberedValue(object4);
                }
                w w1 = W.layout(t2, ((q)object4));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final Object invoke$lambda$2(a2 a20) {
                return a20.getValue();
            }
        }, 1, null);
    }
}

