package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import g0.E;
import g0.F;
import g0.e;
import g0.k;
import g0.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import ud.c;

public abstract class CafeTextKt {
    public static final void CafeResponsiveTextLayout(w w0, String s, k0 k00, p p0, o o0, int v, int v1) {
        k0 k01;
        String s2;
        w w1;
        w w2;
        String s3;
        k0 k02;
        String s1;
        int v2;
        A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0xD8798744);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            s1 = s;
        }
        else if((v & 0x30) == 0) {
            s1 = s;
            v2 |= (((s)o1).changed(s1) ? 0x20 : 16);
        }
        else {
            s1 = s;
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(k00) ? 0x80 : 0x100);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) != 0) {
                    s1 = "";
                }
                if((v1 & 4) == 0) {
                    k02 = k00;
                }
                else {
                    v2 &= -897;
                    k02 = c.INSTANCE.getTypography(((s)o1), 6).getBody2();
                }
                s3 = s1;
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                k02 = k00;
                s3 = s1;
                w2 = w0;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == o.Companion.getEmpty()) {
                object1 = S1.mutableStateOf$default(q.box-impl(k.DpSize-YgX7TsA(0.0f, 0.0f)), null, 2, null);
                ((s)o1).updateRememberedValue(object1);
            }
            CompositionLocalKt.CompositionLocalProvider(TextKt.getLocalTextStyle().provides(CafeTextKt.rememberResponsiveTextStyle-UuyPYSY(s3, k02, q.getWidth-D9Ej5fM(((q)((D0)object1).getValue()).unbox-impl()), q.getHeight-D9Ej5fM(((q)((D0)object1).getValue()).unbox-impl()), ((s)o1), v2 >> 3 & 0x7E, 0)), b.rememberComposableLambda(0xC84C8C04, true, new v(1, w2, p0, ((e)object0), ((D0)object1)), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
            w1 = w2;
            s2 = s3;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s2 = s1;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(w1, s2, k01, p0, v, v1, 9));
        }
    }

    public static final k0 access$rememberResponsiveTextStyle_UuyPYSY$lambda$15(D0 d00) {
        return (k0)d00.getValue();
    }

    public static final void access$rememberResponsiveTextStyle_UuyPYSY$lambda$16(D0 d00, k0 k00) {
        d00.setValue(k00);
    }

    public static final k0 rememberResponsiveTextStyle-UuyPYSY(String s, k0 k00, float f, float f1, o o0, int v, int v1) {
        A.checkNotNullParameter(s, "text");
        k0 k01 = (v1 & 2) == 0 ? k00 : ((k0)((s)o0).consume(TextKt.getLocalTextStyle()));
        Object object0 = ((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        androidx.compose.ui.text.font.s s1 = (androidx.compose.ui.text.font.s)((s)o0).consume(CompositionLocalsKt.getLocalFontFamilyResolver());
        float f2 = ((e)object0).toPx-0680j_4(f);
        float f3 = ((e)object0).toPx-0680j_4(f1);
        Object object1 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = S1.mutableStateOf$default(k01, null, 2, null);
            ((s)o0).updateRememberedValue(object1);
        }
        Float float0 = f2;
        Float float1 = f3;
        boolean z = ((s)o0).changed(f2);
        boolean z1 = ((s)o0).changed(f3);
        int v2 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(s)) && (v & 6) != 4 ? 0 : 1;
        boolean z2 = ((s)o0).changedInstance(s1);
        boolean z3 = ((s)o0).changed(((e)object0));
        Object object2 = ((s)o0).rememberedValue();
        if((v2 | (z | z1) | z2 | z3) != 0 || object2 == n0.getEmpty()) {
            net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTextKt.rememberResponsiveTextStyle.1.1 cafeTextKt$rememberResponsiveTextStyle$1$10 = new p(f2, f3, s, s1, ((e)object0), ((D0)object1), null) {
                final e $density;
                final androidx.compose.ui.text.font.s $fontFamilyResolver;
                final float $maxHeightPx;
                final float $maxWidthPx;
                final String $text;
                final D0 $textStyle$delegate;
                int label;

                {
                    this.$maxWidthPx = f;
                    this.$maxHeightPx = f1;
                    this.$text = s;
                    this.$fontFamilyResolver = s1;
                    this.$density = e0;
                    this.$textStyle$delegate = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTextKt.rememberResponsiveTextStyle.1.1(this.$maxWidthPx, this.$maxHeightPx, this.$text, this.$fontFamilyResolver, this.$density, this.$textStyle$delegate, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTextKt.rememberResponsiveTextStyle.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    if(this.$maxWidthPx == 0.0f || this.$maxHeightPx == 0.0f) {
                        return L.INSTANCE;
                    }
                    k0 k00 = CafeTextKt.access$rememberResponsiveTextStyle_UuyPYSY$lambda$15(this.$textStyle$delegate);
                    androidx.compose.ui.text.w w0 = net.daum.android.cafe.v5.presentation.screen.composable.util.p.calculateParagraph(this.$text, 1, k00, this.$fontFamilyResolver, this.$density);
                    k0 k01 = k00;
                    while(true) {
                        if(!((AndroidParagraph)w0).getDidExceedMaxLines()) {
                            float f = ((AndroidParagraph)w0).getHeight();
                            if(this.$maxHeightPx < f || this.$maxWidthPx < ((AndroidParagraph)w0).getWidth()) {
                                goto label_10;
                            }
                            break;
                        }
                    label_10:
                        long v = k01.getFontSize-XSAIIZE();
                        F.checkArithmetic--R2X_6o(v);
                        k01 = k0.copy-p1EtxEg$default(k01, 0L, F.pack(v & 0xFF00000000L, ((float)(((double)E.getValue-impl(v)) * 0.9))), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
                        w0 = net.daum.android.cafe.v5.presentation.screen.composable.util.p.calculateParagraph(this.$text, 1, k01, this.$fontFamilyResolver, this.$density);
                    }
                    if(!A.areEqual(k01, CafeTextKt.access$rememberResponsiveTextStyle_UuyPYSY$lambda$15(this.$textStyle$delegate))) {
                        CafeTextKt.access$rememberResponsiveTextStyle_UuyPYSY$lambda$16(this.$textStyle$delegate, k01);
                    }
                    return L.INSTANCE;
                }
            };
            ((s)o0).updateRememberedValue(cafeTextKt$rememberResponsiveTextStyle$1$10);
            object2 = cafeTextKt$rememberResponsiveTextStyle$1$10;
        }
        EffectsKt.LaunchedEffect(float0, float1, ((p)object2), ((s)o0), 0);
        return (k0)((D0)object1).getValue();
    }
}

