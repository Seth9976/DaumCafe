package androidx.compose.foundation.text;

import U7.l;
import U7.q;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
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
import g0.e;
import g0.j;
import kotlin.L;

public abstract class HeightInLinesModifierKt {
    public static final int DefaultMinLines = 1;

    // 去混淆评级： 低(20)
    public static final w heightInLines(w w0, k0 k00, int v, int v1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l(v, v1, k00) {
            final int $maxLines$inlined;
            final int $minLines$inlined;
            final k0 $textStyle$inlined;

            {
                this.$minLines$inlined = v;
                this.$maxLines$inlined = v1;
                this.$textStyle$inlined = k00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("heightInLines");
                n00.getProperties().set("minLines", this.$minLines$inlined);
                n00.getProperties().set("maxLines", this.$maxLines$inlined);
                n00.getProperties().set("textStyle", this.$textStyle$inlined);
            }
        }, new q(v, v1, k00) {
            final int $maxLines;
            final int $minLines;
            final k0 $textStyle;

            {
                this.$minLines = v;
                this.$maxLines = v1;
                this.$textStyle = k00;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                s s0 = (s)o0;
                s0.startReplaceGroup(408240218);
                HeightInLinesModifierKt.validateMinMaxLines(this.$minLines, this.$maxLines);
                if(this.$minLines == 1 && this.$maxLines == 0x7FFFFFFF) {
                    s0.endReplaceGroup();
                    return w.Companion;
                }
                e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
                androidx.compose.ui.text.font.s s1 = (androidx.compose.ui.text.font.s)s0.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                LayoutDirection layoutDirection0 = (LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
                boolean z = s0.changed(this.$textStyle);
                boolean z1 = s0.changed(layoutDirection0);
                k0 k00 = this.$textStyle;
                Object object0 = s0.rememberedValue();
                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = m0.resolveDefaults(k00, layoutDirection0);
                    s0.updateRememberedValue(object0);
                }
                boolean z2 = s0.changed(s1);
                boolean z3 = s0.changed(((k0)object0));
                Object object1 = s0.rememberedValue();
                if((z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
                    t t0 = ((k0)object0).getFontFamily();
                    T t1 = ((k0)object0).getFontWeight();
                    if(t1 == null) {
                        t1 = T.Companion.getNormal();
                    }
                    H h0 = ((k0)object0).getFontStyle-4Lr2A7w();
                    int v1 = h0 == null ? H.Companion.getNormal-_-LCdwA() : h0.unbox-impl();
                    J j0 = ((k0)object0).getFontSynthesis-ZQGJjVo();
                    object1 = ((FontFamilyResolverImpl)s1).resolve-DPcqOEQ(t0, t1, v1, (j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl()));
                    s0.updateRememberedValue(object1);
                }
                Object object2 = androidx.compose.foundation.text.HeightInLinesModifierKt.heightInLines.2.invoke$lambda$2(((a2)object1));
                boolean z4 = s0.changed(e0);
                boolean z5 = s0.changed(s1);
                boolean z6 = s0.changed(this.$textStyle);
                boolean z7 = s0.changed(layoutDirection0);
                boolean z8 = s0.changed(object2);
                Object object3 = s0.rememberedValue();
                if((z8 | (z4 | z5 | z6 | z7)) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = A.getHeight-impl(S.computeSizeForDefaultText(((k0)object0), e0, s1, S.getEmptyTextReplacement(), 1));
                    s0.updateRememberedValue(object3);
                }
                int v2 = ((Number)object3).intValue();
                Object object4 = androidx.compose.foundation.text.HeightInLinesModifierKt.heightInLines.2.invoke$lambda$2(((a2)object1));
                boolean z9 = s0.changed(e0);
                boolean z10 = s0.changed(s1);
                boolean z11 = s0.changed(this.$textStyle);
                boolean z12 = s0.changed(layoutDirection0);
                boolean z13 = s0.changed(object4);
                Object object5 = s0.rememberedValue();
                if((z12 | (z9 | z10 | z11) | z13) != 0 || object5 == o.Companion.getEmpty()) {
                    object5 = A.getHeight-impl(S.computeSizeForDefaultText(((k0)object0), e0, s1, S.getEmptyTextReplacement() + '\n' + S.getEmptyTextReplacement(), 2));
                    s0.updateRememberedValue(object5);
                }
                int v3 = ((Number)object5).intValue() - v2;
                Integer integer0 = null;
                Integer integer1 = this.$minLines == 1 ? null : ((int)((this.$minLines - 1) * v3 + v2));
                int v4 = this.$maxLines;
                if(v4 != 0x7FFFFFFF) {
                    integer0 = (int)((v4 - 1) * v3 + v2);
                }
                float f = integer1 == null ? j.Companion.getUnspecified-D9Ej5fM() : e0.toDp-u2uoSUM(((int)integer1));
                w w1 = SizeKt.heightIn-VpY3zN4(w.Companion, f, (integer0 == null ? j.Companion.getUnspecified-D9Ej5fM() : e0.toDp-u2uoSUM(((int)integer0))));
                s0.endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final Object invoke$lambda$2(a2 a20) {
                return a20.getValue();
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(v, v1, k00) {
            final int $maxLines;
            final int $minLines;
            final k0 $textStyle;

            {
                this.$minLines = v;
                this.$maxLines = v1;
                this.$textStyle = k00;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                s s0 = (s)o0;
                s0.startReplaceGroup(408240218);
                HeightInLinesModifierKt.validateMinMaxLines(this.$minLines, this.$maxLines);
                if(this.$minLines == 1 && this.$maxLines == 0x7FFFFFFF) {
                    s0.endReplaceGroup();
                    return w.Companion;
                }
                e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
                androidx.compose.ui.text.font.s s1 = (androidx.compose.ui.text.font.s)s0.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                LayoutDirection layoutDirection0 = (LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
                boolean z = s0.changed(this.$textStyle);
                boolean z1 = s0.changed(layoutDirection0);
                k0 k00 = this.$textStyle;
                Object object0 = s0.rememberedValue();
                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = m0.resolveDefaults(k00, layoutDirection0);
                    s0.updateRememberedValue(object0);
                }
                boolean z2 = s0.changed(s1);
                boolean z3 = s0.changed(((k0)object0));
                Object object1 = s0.rememberedValue();
                if((z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
                    t t0 = ((k0)object0).getFontFamily();
                    T t1 = ((k0)object0).getFontWeight();
                    if(t1 == null) {
                        t1 = T.Companion.getNormal();
                    }
                    H h0 = ((k0)object0).getFontStyle-4Lr2A7w();
                    int v1 = h0 == null ? H.Companion.getNormal-_-LCdwA() : h0.unbox-impl();
                    J j0 = ((k0)object0).getFontSynthesis-ZQGJjVo();
                    object1 = ((FontFamilyResolverImpl)s1).resolve-DPcqOEQ(t0, t1, v1, (j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl()));
                    s0.updateRememberedValue(object1);
                }
                Object object2 = androidx.compose.foundation.text.HeightInLinesModifierKt.heightInLines.2.invoke$lambda$2(((a2)object1));
                boolean z4 = s0.changed(e0);
                boolean z5 = s0.changed(s1);
                boolean z6 = s0.changed(this.$textStyle);
                boolean z7 = s0.changed(layoutDirection0);
                boolean z8 = s0.changed(object2);
                Object object3 = s0.rememberedValue();
                if((z8 | (z4 | z5 | z6 | z7)) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = A.getHeight-impl(S.computeSizeForDefaultText(((k0)object0), e0, s1, S.getEmptyTextReplacement(), 1));
                    s0.updateRememberedValue(object3);
                }
                int v2 = ((Number)object3).intValue();
                Object object4 = androidx.compose.foundation.text.HeightInLinesModifierKt.heightInLines.2.invoke$lambda$2(((a2)object1));
                boolean z9 = s0.changed(e0);
                boolean z10 = s0.changed(s1);
                boolean z11 = s0.changed(this.$textStyle);
                boolean z12 = s0.changed(layoutDirection0);
                boolean z13 = s0.changed(object4);
                Object object5 = s0.rememberedValue();
                if((z12 | (z9 | z10 | z11) | z13) != 0 || object5 == o.Companion.getEmpty()) {
                    object5 = A.getHeight-impl(S.computeSizeForDefaultText(((k0)object0), e0, s1, S.getEmptyTextReplacement() + '\n' + S.getEmptyTextReplacement(), 2));
                    s0.updateRememberedValue(object5);
                }
                int v3 = ((Number)object5).intValue() - v2;
                Integer integer0 = null;
                Integer integer1 = this.$minLines == 1 ? null : ((int)((this.$minLines - 1) * v3 + v2));
                int v4 = this.$maxLines;
                if(v4 != 0x7FFFFFFF) {
                    integer0 = (int)((v4 - 1) * v3 + v2);
                }
                float f = integer1 == null ? j.Companion.getUnspecified-D9Ej5fM() : e0.toDp-u2uoSUM(((int)integer1));
                w w1 = SizeKt.heightIn-VpY3zN4(w.Companion, f, (integer0 == null ? j.Companion.getUnspecified-D9Ej5fM() : e0.toDp-u2uoSUM(((int)integer0))));
                s0.endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final Object invoke$lambda$2(a2 a20) {
                return a20.getValue();
            }
        });
    }

    public static w heightInLines$default(w w0, k0 k00, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 1;
        }
        if((v2 & 4) != 0) {
            v1 = 0x7FFFFFFF;
        }
        return HeightInLinesModifierKt.heightInLines(w0, k00, v, v1);
    }

    public static final void validateMinMaxLines(int v, int v1) {
        if(v <= 0 || v1 <= 0) {
            throw new IllegalArgumentException(("both minLines " + v + " and maxLines " + v1 + " must be greater than zero").toString());
        }
        if(v > v1) {
            throw new IllegalArgumentException(("minLines " + v + " must be less than or equal to maxLines " + v1).toString());
        }
    }
}

