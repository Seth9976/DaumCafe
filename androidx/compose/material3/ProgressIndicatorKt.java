package androidx.compose.material3;

import G.Q;
import O.r;
import U7.a;
import U7.l;
import U7.p;
import Z7.A;
import Z7.B;
import Z7.h;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.N;
import androidx.compose.animation.core.U;
import androidx.compose.animation.core.x;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.e;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.y;

public abstract class ProgressIndicatorKt {
    public static final float a;
    public static final w b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final x f;
    public static final x g;
    public static final x h;
    public static final x i;
    public static final x j;

    static {
        ProgressIndicatorKt.a = 10.0f;
        ProgressIndicatorKt.b = PaddingKt.padding-VpY3zN4$default(q.semantics(W.layout(w.Companion, ProgressIndicatorKt.IncreaseSemanticsBounds.1.INSTANCE), true, ProgressIndicatorKt.IncreaseSemanticsBounds.2.INSTANCE), 0.0f, 10.0f, 1, null);
        ProgressIndicatorKt.c = 240.0f;
        ProgressIndicatorKt.d = Q.INSTANCE.getTrackThickness-D9Ej5fM();
        ProgressIndicatorKt.e = j.constructor-impl(Q.INSTANCE.getSize-D9Ej5fM() - j.constructor-impl(Q.INSTANCE.getTrackThickness-D9Ej5fM() * 2.0f));
        ProgressIndicatorKt.f = new x(0.2f, 0.0f, 0.8f, 1.0f);
        ProgressIndicatorKt.g = new x(0.4f, 0.0f, 1.0f, 1.0f);
        ProgressIndicatorKt.h = new x(0.0f, 0.0f, 0.65f, 1.0f);
        ProgressIndicatorKt.i = new x(0.1f, 0.0f, 0.45f, 1.0f);
        ProgressIndicatorKt.j = new x(0.4f, 0.0f, 0.2f, 1.0f);
    }

    @f
    public static final void CircularProgressIndicator-DUhRLBM(float f, w w0, long v, float f1, long v1, int v2, o o0, int v3, int v4) {
        long v11;
        float f2;
        long v10;
        w w1;
        int v9;
        long v12;
        float f3;
        w w2;
        int v8;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xA83E2731);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(f) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v1) ? 0x2000 : 0x4000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
            v8 = v2;
        }
        else if((0x30000 & v3) == 0) {
            v8 = v2;
            v5 |= (((s)o1).changed(v8) ? 0x20000 : 0x10000);
        }
        else {
            v8 = v2;
        }
        if((74899 & v5) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) != 0) {
                    v6 = F1.INSTANCE.getCircularColor(((s)o1), 6);
                    v5 &= -897;
                }
                f3 = (v4 & 8) == 0 ? f1 : F1.INSTANCE.getCircularStrokeWidth-D9Ej5fM();
                if((v4 & 16) == 0) {
                    v12 = v1;
                }
                else {
                    v12 = F1.INSTANCE.getCircularTrackColor(((s)o1), 6);
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x20) != 0) {
                    v8 = F1.INSTANCE.getCircularDeterminateStrokeCap-KaPHkGw();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                w2 = w0;
                f3 = f1;
                v12 = v1;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            if((v5 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new a(f) {
                    final float $progress;

                    {
                        this.$progress = f;
                        super(0);
                    }

                    public final Float invoke() {
                        return this.$progress;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY(((a)object0), w2, v6, f3, v12, v8, 0.0f, ((s)o1), v5 & 0x7FFF0, 0x40);
            v9 = v8;
            w1 = w2;
            f2 = f3;
            v10 = v6;
            v11 = v12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v9 = v8;
            w1 = w0;
            v10 = v6;
            f2 = f1;
            v11 = v1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, w1, v10, f2, v11, v9, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $progress;
                final int $strokeCap;
                final float $strokeWidth;
                final long $trackColor;

                {
                    this.$progress = f;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$strokeWidth = f1;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.CircularProgressIndicator-DUhRLBM(this.$progress, this.$modifier, this.$color, this.$strokeWidth, this.$trackColor, this.$strokeCap, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void CircularProgressIndicator-DUhRLBM(a a0, w w0, long v, float f, long v1, int v2, o o0, int v3, int v4) {
        int v10;
        float f2;
        w w2;
        long v12;
        float f3;
        int v11;
        int v9;
        long v8;
        float f1;
        int v7;
        long v6;
        w w1;
        int v5;
        o o1 = ((s)o0).startRestartGroup(-761680467);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
            w1 = w0;
        }
        else if((v3 & 0x30) == 0) {
            w1 = w0;
            v5 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
            f1 = f;
        }
        else if((v3 & 0xC00) == 0) {
            f1 = f;
            v5 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        else {
            f1 = f;
        }
        if((v3 & 0x6000) == 0) {
            if((v4 & 16) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x4000 : 0x2000;
            }
            else {
                v8 = v1;
                v9 = 0x2000;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x20000 : 0x10000);
        }
        if((74899 & v5) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v4 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v4 & 4) != 0) {
                    v6 = F1.INSTANCE.getCircularColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    f1 = F1.INSTANCE.getCircularStrokeWidth-D9Ej5fM();
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                    v8 = F1.INSTANCE.getCircularDeterminateTrackColor(((s)o1), 6);
                }
                if((v4 & 0x20) == 0) {
                label_84:
                    v11 = v5;
                    f3 = f1;
                    v12 = v8;
                    v10 = v2;
                }
                else {
                    v11 = v5;
                    v10 = F1.INSTANCE.getCircularDeterminateStrokeCap-KaPHkGw();
                    f3 = f1;
                    v12 = v8;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                goto label_84;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY(a0, w1, v6, f3, v12, v10, F1.INSTANCE.getCircularIndicatorTrackGapSize-D9Ej5fM(), ((s)o1), v11 & 14 | 0x180000 | v11 & 0x70 | v11 & 0x380 | v11 & 0x1C00 | 0xE000 & v11 | v11 & 0x70000, 0);
            v8 = v12;
            f2 = f3;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            f2 = f1;
            v10 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, v6, f2, v8, v10, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final a $progress;
                final int $strokeCap;
                final float $strokeWidth;
                final long $trackColor;

                {
                    this.$progress = a0;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$strokeWidth = f;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.CircularProgressIndicator-DUhRLBM(this.$progress, this.$modifier, this.$color, this.$strokeWidth, this.$trackColor, this.$strokeCap, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void CircularProgressIndicator-IyT6zlY(a a0, w w0, long v, float f, long v1, int v2, float f1, o o0, int v3, int v4) {
        float f3;
        int v12;
        float f2;
        long v11;
        long v10;
        w w1;
        w w2;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x94C736F5);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            if((v4 & 16) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x4000 : 0x2000;
            }
            else {
                v8 = v1;
                v9 = 0x2000;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v5) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) != 0) {
                    v6 = F1.INSTANCE.getCircularColor(((s)o1), 6);
                    v5 &= -897;
                }
                f2 = (v4 & 8) == 0 ? f : F1.INSTANCE.getCircularStrokeWidth-D9Ej5fM();
                if((v4 & 16) == 0) {
                    v10 = v8;
                }
                else {
                    v10 = F1.INSTANCE.getCircularDeterminateTrackColor(((s)o1), 6);
                    v5 &= 0xFFFF1FFF;
                }
                v12 = (v4 & 0x20) == 0 ? v2 : F1.INSTANCE.getCircularDeterminateStrokeCap-KaPHkGw();
                f3 = (v4 & 0x40) == 0 ? f1 : F1.INSTANCE.getCircularIndicatorTrackGapSize-D9Ej5fM();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                w2 = w0;
                v10 = v8;
                f2 = f;
                v12 = v2;
                f3 = f1;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            if((v5 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new a(a0) {
                    final a $progress;

                    {
                        this.$progress = a0;
                        super(0);
                    }

                    public final Float invoke() {
                        return B.coerceIn(((Number)this.$progress.invoke()).floatValue(), 0.0f, 1.0f);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            androidx.compose.ui.graphics.drawscope.o o2 = new androidx.compose.ui.graphics.drawscope.o(((e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f2), 0.0f, v12, 0, null, 26, null);
            boolean z = ((s)o1).changed(((a)object0));
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new l(((a)object0)) {
                    final a $coercedProgress;

                    {
                        this.$coercedProgress = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setProgressBarRangeInfo(w0, new androidx.compose.ui.semantics.j(((Number)this.$coercedProgress.invoke()).floatValue(), A.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            w w3 = SizeKt.size-3ABfNKs(q.semantics(w2, true, ((l)object1)), ProgressIndicatorKt.e);
            boolean z1 = ((s)o1).changed(((a)object0));
            int v13 = ((0xE000 & v5 ^ 0x6000) <= 0x4000 || !((s)o1).changed(v10)) && (v5 & 0x6000) != 0x4000 ? 0 : 1;
            boolean z2 = ((s)o1).changedInstance(o2);
            int v14 = ((v5 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(v6)) && (v5 & 0x180) != 0x100 ? 0 : 1;
            Object object2 = ((s)o1).rememberedValue();
            if(((v5 & 0x70000) == 0x20000 | z1 | ((0x380000 & v5) == 0x100000 ? 1 : 0) | ((v5 & 0x1C00) == 0x800 ? 1 : 0) | v13 | z2 | v14) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new l(((a)object0), v12, f3, f2, v10, o2, v6) {
                    final a $coercedProgress;
                    final long $color;
                    final float $gapSize;
                    final androidx.compose.ui.graphics.drawscope.o $stroke;
                    final int $strokeCap;
                    final float $strokeWidth;
                    final long $trackColor;

                    {
                        this.$coercedProgress = a0;
                        this.$strokeCap = v;
                        this.$gapSize = f;
                        this.$strokeWidth = f1;
                        this.$trackColor = v1;
                        this.$stroke = o0;
                        this.$color = v2;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = ((Number)this.$coercedProgress.invoke()).floatValue();
                        int v = B1.Companion.getButt-KaPHkGw();
                        float f1 = (B1.equals-impl0(this.$strokeCap, v) || r.getHeight-impl(drawScope0.getSize-NH-jbRc()) > r.getWidth-impl(drawScope0.getSize-NH-jbRc()) ? this.$gapSize : this.$gapSize + this.$strokeWidth) / ((float)(((double)drawScope0.toDp-u2uoSUM(r.getWidth-impl(drawScope0.getSize-NH-jbRc()))) * 3.141593)) * 360.0f;
                        ProgressIndicatorKt.access$drawCircularIndicator-42QJj7c(drawScope0, Math.min(f * 360.0f, f1) + (270.0f + f * 360.0f), 360.0f - f * 360.0f - Math.min(f * 360.0f, f1) * 2.0f, this.$trackColor, this.$stroke);
                        ProgressIndicatorKt.access$drawDeterminateCircularIndicator-42QJj7c(drawScope0, 270.0f, f * 360.0f, this.$color, this.$stroke);
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            CanvasKt.Canvas(w3, ((l)object2), ((s)o1), 0);
            w1 = w2;
            v11 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v10 = v8;
            v11 = v6;
            f2 = f;
            v12 = v2;
            f3 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, v11, f2, v10, v12, f3, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final float $gapSize;
                final w $modifier;
                final a $progress;
                final int $strokeCap;
                final float $strokeWidth;
                final long $trackColor;

                {
                    this.$progress = a0;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$strokeWidth = f;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$gapSize = f1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY(this.$progress, this.$modifier, this.$color, this.$strokeWidth, this.$trackColor, this.$strokeCap, this.$gapSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void CircularProgressIndicator-LxG7B9w(w w0, long v, float f, long v1, int v2, o o0, int v3, int v4) {
        long v13;
        float f2;
        int v12;
        long v11;
        w w1;
        w w2;
        int v10;
        int v9;
        long v8;
        float f1;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xF917F061);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            if((v4 & 2) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x20 : 16;
            }
            else {
                v6 = v;
                v7 = 16;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
            f1 = f;
        }
        else if((v3 & 0x180) == 0) {
            f1 = f;
            v5 |= (((s)o1).changed(f1) ? 0x100 : 0x80);
        }
        else {
            f1 = f;
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x800 : 0x400;
            }
            else {
                v8 = v1;
                v9 = 0x400;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
            v10 = v2;
        }
        else if((v3 & 0x6000) == 0) {
            v10 = v2;
            v5 |= (((s)o1).changed(v10) ? 0x4000 : 0x2000);
        }
        else {
            v10 = v2;
        }
        if((v5 & 9363) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 2) != 0) {
                    v6 = F1.INSTANCE.getCircularColor(s0, 6);
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    f1 = F1.INSTANCE.getCircularStrokeWidth-D9Ej5fM();
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                    v8 = F1.INSTANCE.getCircularIndeterminateTrackColor(s0, 6);
                }
                if((v4 & 16) != 0) {
                    v10 = F1.INSTANCE.getCircularIndeterminateStrokeCap-KaPHkGw();
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v4 & 2) != 0) {
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                w2 = w0;
            }
            s0.endDefaults();
            androidx.compose.ui.graphics.drawscope.o o2 = new androidx.compose.ui.graphics.drawscope.o(((e)s0.consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f1), 0.0f, v10, 0, null, 26, null);
            InfiniteTransition infiniteTransition0 = InfiniteTransitionKt.rememberInfiniteTransition(null, s0, 0, 1);
            N n0 = androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.tween$default(6660, 0, G.getLinearEasing(), 2, null), null, 0L, 6, null);
            a2 a20 = InfiniteTransitionKt.animateValue(infiniteTransition0, 0, 5, H0.getVectorConverter(y.INSTANCE), n0, null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 12, 16);
            a2 a21 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 286.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.tween$default(0x534, 0, G.getLinearEasing(), 2, null), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            a2 a22 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 290.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.keyframes(androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.endAngle.1.INSTANCE), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            a2 a23 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 290.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.keyframes(androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.startAngle.1.INSTANCE), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            w w3 = SizeKt.size-3ABfNKs(ProgressSemanticsKt.progressSemantics(w2), ProgressIndicatorKt.e);
            boolean z = (v5 & 0x1C00 ^ 0xC00) > 0x800 && s0.changed(v8) || (v5 & 0xC00) == 0x800;
            boolean z1 = s0.changedInstance(o2);
            boolean z2 = s0.changed(a20);
            boolean z3 = s0.changed(a22);
            boolean z4 = s0.changed(a23);
            boolean z5 = s0.changed(a21);
            int v14 = ((v5 & 0x70 ^ 0x30) <= 0x20 || !s0.changed(v6)) && (v5 & 0x30) != 0x20 ? 0 : 1;
            Object object0 = s0.rememberedValue();
            if((v14 | (z | z1 | z2 | z3 | z4 | z5 | ((v5 & 0x380) == 0x100 ? 1 : 0))) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new l(v8, o2, a20, a22, a23, a21, f1, v6) {
                    final a2 $baseRotation;
                    final long $color;
                    final a2 $currentRotation;
                    final a2 $endAngle;
                    final a2 $startAngle;
                    final androidx.compose.ui.graphics.drawscope.o $stroke;
                    final float $strokeWidth;
                    final long $trackColor;

                    {
                        this.$trackColor = v;
                        this.$stroke = o0;
                        this.$currentRotation = a20;
                        this.$endAngle = a21;
                        this.$startAngle = a22;
                        this.$baseRotation = a23;
                        this.$strokeWidth = f;
                        this.$color = v1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        ProgressIndicatorKt.access$drawCircularIndicatorTrack-bw27NRU(drawScope0, this.$trackColor, this.$stroke);
                        float f = ((Number)this.$currentRotation.getValue()).floatValue();
                        float f1 = Math.abs(((Number)this.$endAngle.getValue()).floatValue() - ((Number)this.$startAngle.getValue()).floatValue());
                        float f2 = ((Number)this.$baseRotation.getValue()).floatValue();
                        ProgressIndicatorKt.access$drawIndeterminateCircularIndicator-hrjfTZI(drawScope0, ((Number)this.$startAngle.getValue()).floatValue() + (f2 + (f * 216.0f % 360.0f - 90.0f)), this.$strokeWidth, f1, this.$color, this.$stroke);
                    }
                };
                s0.updateRememberedValue(object0);
            }
            CanvasKt.Canvas(w3, ((l)object0), s0, 0);
            f2 = f1;
            w1 = w2;
            v11 = v6;
            v13 = v8;
            v12 = v10;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v11 = v6;
            v12 = v10;
            f2 = f1;
            v13 = v8;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v11, f2, v13, v12, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final int $strokeCap;
                final float $strokeWidth;
                final long $trackColor;

                {
                    this.$modifier = w0;
                    this.$color = v;
                    this.$strokeWidth = f;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(this.$modifier, this.$color, this.$strokeWidth, this.$trackColor, this.$strokeCap, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.endAngle.1 extends Lambda implements l {
            public static final androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.endAngle.1 INSTANCE;

            static {
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.endAngle.1.INSTANCE = new androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.endAngle.1();
            }

            public androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.endAngle.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U)object0));
                return L.INSTANCE;
            }

            public final void invoke(U u0) {
                u0.setDurationMillis(0x534);
                u0.using(u0.at(0.0f, 0), ProgressIndicatorKt.access$getCircularEasing$p());
                u0.at(290.0f, 666);
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.startAngle.1 extends Lambda implements l {
            public static final androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.startAngle.1 INSTANCE;

            static {
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.startAngle.1.INSTANCE = new androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.startAngle.1();
            }

            public androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator.startAngle.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U)object0));
                return L.INSTANCE;
            }

            public final void invoke(U u0) {
                u0.setDurationMillis(0x534);
                u0.using(u0.at(0.0f, 666), ProgressIndicatorKt.access$getCircularEasing$p());
                u0.at(290.0f, u0.getDurationMillis());
            }
        }

    }

    @f
    public static final void CircularProgressIndicator-MBs18nI(float f, w w0, long v, float f1, o o0, int v1, int v2) {
        float f2;
        w w1;
        long v6;
        w w2;
        int v5;
        long v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x1802DE6C);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(f) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x100 : 0x80;
            }
            else {
                v4 = v;
                v5 = 0x80;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 2) == 0 ? w0 : w.Companion;
                if((v2 & 4) != 0) {
                    v3 &= -897;
                    v4 = F1.INSTANCE.getCircularColor(((s)o1), 6);
                }
                if((v2 & 8) == 0) {
                    v6 = v4;
                    f2 = f1;
                }
                else {
                    f2 = F1.INSTANCE.getCircularStrokeWidth-D9Ej5fM();
                    v6 = v4;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                v6 = v4;
                f2 = f1;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.CircularProgressIndicator-DUhRLBM(f, w2, v6, f2, F1.INSTANCE.getCircularTrackColor(((s)o1), 6), F1.INSTANCE.getCircularDeterminateStrokeCap-KaPHkGw(), ((s)o1), v3 & 14 | 0x30000 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00, 0);
            w1 = w2;
            v4 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f2 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, w1, v4, f2, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $progress;
                final float $strokeWidth;

                {
                    this.$progress = f;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$strokeWidth = f1;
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
                    ProgressIndicatorKt.CircularProgressIndicator-MBs18nI(this.$progress, this.$modifier, this.$color, this.$strokeWidth, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void CircularProgressIndicator-aM-cp0Q(w w0, long v, float f, o o0, int v1, int v2) {
        w w1;
        w w2;
        float f1;
        int v5;
        long v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x3875079C);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            if((v2 & 2) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x20 : 16;
            }
            else {
                v4 = v;
                v5 = 16;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            f1 = f;
        }
        else if((v1 & 0x180) == 0) {
            f1 = f;
            v3 |= (((s)o1).changed(f1) ? 0x100 : 0x80);
        }
        else {
            f1 = f;
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    v4 = F1.INSTANCE.getCircularColor(((s)o1), 6);
                    v3 &= 0xFFFFFF8F;
                }
                if((v2 & 4) != 0) {
                    f1 = F1.INSTANCE.getCircularStrokeWidth-D9Ej5fM();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(w2, v4, f1, F1.INSTANCE.getCircularTrackColor(((s)o1), 6), F1.INSTANCE.getCircularIndeterminateStrokeCap-KaPHkGw(), ((s)o1), v3 & 14 | 0x6000 | v3 & 0x70 | v3 & 0x380, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v4, f1, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $strokeWidth;

                {
                    this.$modifier = w0;
                    this.$color = v;
                    this.$strokeWidth = f;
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
                    ProgressIndicatorKt.CircularProgressIndicator-aM-cp0Q(this.$modifier, this.$color, this.$strokeWidth, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LinearProgressIndicator-2cYBFYY(w w0, long v, long v1, int v2, o o0, int v3, int v4) {
        w w1;
        w w2;
        int v10;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xE3939CB1);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            if((v4 & 2) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x20 : 16;
            }
            else {
                v6 = v;
                v7 = 16;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x100 : 0x80;
            }
            else {
                v8 = v1;
                v9 = 0x80;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
            v10 = v2;
        }
        else if((v3 & 0xC00) == 0) {
            v10 = v2;
            v5 |= (((s)o1).changed(v10) ? 0x800 : 0x400);
        }
        else {
            v10 = v2;
        }
        if((v5 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 2) != 0) {
                    v6 = F1.INSTANCE.getLinearColor(((s)o1), 6);
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v8 = F1.INSTANCE.getLinearTrackColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v10 = F1.INSTANCE.getLinearStrokeCap-KaPHkGw();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 2) != 0) {
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(w2, v6, v8, v10, F1.INSTANCE.getLinearIndicatorTrackGapSize-D9Ej5fM(), ((s)o1), v5 & 14 | 0x6000 | v5 & 0x70 | v5 & 0x380 | v5 & 0x1C00, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v6, v8, v10, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final int $strokeCap;
                final long $trackColor;

                {
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-2cYBFYY(this.$modifier, this.$color, this.$trackColor, this.$strokeCap, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LinearProgressIndicator-GJbTh5U(a a0, w w0, long v, long v1, int v2, float f, l l0, o o0, int v3, int v4) {
        int v13;
        float f1;
        long v12;
        long v11;
        l l2;
        w w1;
        float f2;
        int v14;
        w w2;
        int v10;
        l l1;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(-339970038);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x800 : 0x400;
            }
            else {
                v8 = v1;
                v9 = 0x400;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x180000) == 0) {
            if((v4 & 0x40) == 0) {
                l1 = l0;
                v10 = ((s)o1).changedInstance(l1) ? 0x100000 : 0x80000;
            }
            else {
                l1 = l0;
                v10 = 0x80000;
            }
            v5 |= v10;
        }
        else {
            l1 = l0;
        }
        if((0x92493 & v5) != 0x92492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) != 0) {
                    v6 = F1.INSTANCE.getLinearColor(s0, 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v8 = F1.INSTANCE.getLinearTrackColor(s0, 6);
                    v5 &= 0xFFFFE3FF;
                }
                v14 = (v4 & 16) == 0 ? v2 : F1.INSTANCE.getLinearStrokeCap-KaPHkGw();
                f2 = (v4 & 0x20) == 0 ? f : F1.INSTANCE.getLinearIndicatorTrackGapSize-D9Ej5fM();
                if((v4 & 0x40) != 0) {
                    int v15 = ((v5 & 0x380 ^ 0x180) <= 0x100 || !s0.changed(v6)) && (v5 & 0x180) != 0x100 ? 0 : 1;
                    Object object0 = s0.rememberedValue();
                    if((v15 | ((0xE000 & v5) == 0x4000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                        object0 = new l(v6, v14) {
                            final long $color;
                            final int $strokeCap;

                            {
                                this.$color = v;
                                this.$strokeCap = v1;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((DrawScope)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(DrawScope drawScope0) {
                                float f = F1.INSTANCE.getLinearTrackStopIndicatorSize-D9Ej5fM();
                                F1.INSTANCE.drawStopIndicator-EgI2THU(drawScope0, f, this.$color, this.$strokeCap);
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    v5 &= 0xFFC7FFFF;
                    l1 = (l)object0;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 0x40) != 0) {
                    v5 &= 0xFFC7FFFF;
                }
                w2 = w0;
                v14 = v2;
                f2 = f;
            }
            s0.endDefaults();
            Object object1 = s0.rememberedValue();
            if((v5 & 14) == 4 || object1 == o.Companion.getEmpty()) {
                object1 = new a(a0) {
                    final a $progress;

                    {
                        this.$progress = a0;
                        super(0);
                    }

                    public final Float invoke() {
                        return B.coerceIn(((Number)this.$progress.invoke()).floatValue(), 0.0f, 1.0f);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                s0.updateRememberedValue(object1);
            }
            w w3 = w2.then(ProgressIndicatorKt.b);
            boolean z = s0.changed(((a)object1));
            Object object2 = s0.rememberedValue();
            if(z || object2 == o.Companion.getEmpty()) {
                object2 = new l(((a)object1)) {
                    final a $coercedProgress;

                    {
                        this.$coercedProgress = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setProgressBarRangeInfo(w0, new androidx.compose.ui.semantics.j(((Number)this.$coercedProgress.invoke()).floatValue(), A.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                s0.updateRememberedValue(object2);
            }
            w w4 = SizeKt.size-VpY3zN4(q.semantics(w3, true, ((l)object2)), ProgressIndicatorKt.c, ProgressIndicatorKt.d);
            boolean z1 = s0.changed(((a)object1));
            int v16 = ((v5 & 0x1C00 ^ 0xC00) <= 0x800 || !s0.changed(v8)) && (v5 & 0xC00) != 0x800 ? 0 : 1;
            int v17 = ((v5 & 0x380 ^ 0x180) <= 0x100 || !s0.changed(v6)) && (v5 & 0x180) != 0x100 ? 0 : 1;
            int v18 = ((0x380000 & v5 ^ 0x180000) <= 0x100000 || !s0.changed(l1)) && (v5 & 0x180000) != 0x100000 ? 0 : 1;
            Object object3 = s0.rememberedValue();
            if((((0x70000 & v5) == 0x20000 ? 1 : 0) | ((0xE000 & v5) == 0x4000 ? 1 : 0) | z1 | v16 | v17 | v18) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new l(v14, f2, ((a)object1), v8, v6, l1) {
                    final a $coercedProgress;
                    final long $color;
                    final l $drawStopIndicator;
                    final float $gapSize;
                    final int $strokeCap;
                    final long $trackColor;

                    {
                        this.$strokeCap = v;
                        this.$gapSize = f;
                        this.$coercedProgress = a0;
                        this.$trackColor = v1;
                        this.$color = v2;
                        this.$drawStopIndicator = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = r.getHeight-impl(drawScope0.getSize-NH-jbRc());
                        int v = B1.Companion.getButt-KaPHkGw();
                        float f1 = B1.equals-impl0(this.$strokeCap, v) || r.getHeight-impl(drawScope0.getSize-NH-jbRc()) > r.getWidth-impl(drawScope0.getSize-NH-jbRc()) ? this.$gapSize : j.constructor-impl(drawScope0.toDp-u2uoSUM(f) + this.$gapSize);
                        float f2 = drawScope0.toDp-u2uoSUM(r.getWidth-impl(drawScope0.getSize-NH-jbRc()));
                        float f3 = ((Number)this.$coercedProgress.invoke()).floatValue();
                        float f4 = Math.min(f3, f1 / f2) + f3;
                        if(f4 <= 1.0f) {
                            ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, f4, 1.0f, this.$trackColor, f, this.$strokeCap);
                        }
                        ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, 0.0f, f3, this.$color, f, this.$strokeCap);
                        this.$drawStopIndicator.invoke(drawScope0);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            CanvasKt.Canvas(w4, ((l)object3), s0, 0);
            v13 = v14;
            l2 = l1;
            v11 = v6;
            w1 = w2;
            f1 = f2;
            v12 = v8;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            l2 = l1;
            v11 = v6;
            v12 = v8;
            f1 = f;
            v13 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, v11, v12, v13, f1, l2, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final l $drawStopIndicator;
                final float $gapSize;
                final w $modifier;
                final a $progress;
                final int $strokeCap;
                final long $trackColor;

                {
                    this.$progress = a0;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$gapSize = f;
                    this.$drawStopIndicator = l0;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(this.$progress, this.$modifier, this.$color, this.$trackColor, this.$strokeCap, this.$gapSize, this.$drawStopIndicator, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LinearProgressIndicator-RIQooxk(w w0, long v, long v1, o o0, int v2, int v3) {
        w w1;
        w w2;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x22E72F03);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x20 : 16;
            }
            else {
                v5 = v;
                v6 = 16;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x100 : 0x80;
            }
            else {
                v7 = v1;
                v8 = 0x80;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((v4 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    v5 = F1.INSTANCE.getLinearColor(((s)o1), 6);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v7 = F1.INSTANCE.getLinearTrackColor(((s)o1), 6);
                    v4 &= -897;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(w2, v5, v7, F1.INSTANCE.getLinearStrokeCap-KaPHkGw(), 0.0f, ((s)o1), v4 & 14 | 0xC00 | v4 & 0x70 | v4 & 0x380, 16);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v5, v7, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final long $trackColor;

                {
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-RIQooxk(this.$modifier, this.$color, this.$trackColor, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LinearProgressIndicator-_5eSR-E(float f, w w0, long v, long v1, int v2, o o0, int v3, int v4) {
        int v10;
        int v9;
        long v8;
        int v7;
        long v6;
        w w1;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x35F79B61);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(f) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
            w1 = w0;
        }
        else if((v3 & 0x30) == 0) {
            w1 = w0;
            v5 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x800 : 0x400;
            }
            else {
                v8 = v1;
                v9 = 0x400;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
            v10 = v2;
        }
        else if((v3 & 0x6000) == 0) {
            v10 = v2;
            v5 |= (((s)o1).changed(v10) ? 0x4000 : 0x2000);
        }
        else {
            v10 = v2;
        }
        if((v5 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v4 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v4 & 4) != 0) {
                    v6 = F1.INSTANCE.getLinearColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v8 = F1.INSTANCE.getLinearTrackColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v10 = F1.INSTANCE.getLinearStrokeCap-KaPHkGw();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            if((v5 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new a(f) {
                    final float $progress;

                    {
                        this.$progress = f;
                        super(0);
                    }

                    public final Float invoke() {
                        return this.$progress;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(((a)object0), w1, v6, v8, v10, 0.0f, null, ((s)o1), v5 & 0xFFF0, 0x60);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, w1, v6, v8, v10, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $progress;
                final int $strokeCap;
                final long $trackColor;

                {
                    this.$progress = f;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-_5eSR-E(this.$progress, this.$modifier, this.$color, this.$trackColor, this.$strokeCap, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LinearProgressIndicator-_5eSR-E(a a0, w w0, long v, long v1, int v2, o o0, int v3, int v4) {
        int v11;
        long v10;
        w w2;
        long v15;
        int v14;
        int v13;
        long v12;
        int v9;
        long v8;
        int v7;
        long v6;
        w w1;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x94E41365);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
            w1 = w0;
        }
        else if((v3 & 0x30) == 0) {
            w1 = w0;
            v5 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x100 : 0x80;
            }
            else {
                v6 = v;
                v7 = 0x80;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x800 : 0x400;
            }
            else {
                v8 = v1;
                v9 = 0x400;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x4000 : 0x2000);
        }
        if((v5 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v4 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v4 & 4) != 0) {
                    v6 = F1.INSTANCE.getLinearColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v8 = F1.INSTANCE.getLinearTrackColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                label_73:
                    v15 = v6;
                    v12 = v8;
                    v13 = v5;
                    v14 = v2;
                }
                else {
                    v12 = v8;
                    v13 = v5;
                    v14 = F1.INSTANCE.getLinearStrokeCap-KaPHkGw();
                    v15 = v6;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                goto label_73;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(a0, w1, v15, v12, v14, F1.INSTANCE.getLinearIndicatorTrackGapSize-D9Ej5fM(), null, ((s)o1), v13 & 14 | 0x30000 | v13 & 0x70 | v13 & 0x380 | v13 & 0x1C00 | v13 & 0xE000, 0x40);
            v11 = v14;
            v6 = v15;
            w2 = w1;
            v10 = v12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            v10 = v8;
            v11 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, v6, v10, v11, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final a $progress;
                final int $strokeCap;
                final long $trackColor;

                {
                    this.$progress = a0;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-_5eSR-E(this.$progress, this.$modifier, this.$color, this.$trackColor, this.$strokeCap, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LinearProgressIndicator-eaDK9VM(float f, w w0, long v, long v1, o o0, int v2, int v3) {
        long v7;
        w w1;
        long v9;
        long v8;
        w w2;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xE9C8C9B3);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(f) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x100 : 0x80;
            }
            else {
                v5 = v;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0xC00) == 0) {
            v4 |= ((v3 & 8) != 0 || !((s)o1).changed(v1) ? 0x400 : 0x800);
        }
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 2) == 0 ? w0 : w.Companion;
                if((v3 & 4) != 0) {
                    v5 = F1.INSTANCE.getLinearColor(((s)o1), 6);
                    v4 &= -897;
                }
                if((v3 & 8) == 0) {
                    v8 = v5;
                    v9 = v1;
                }
                else {
                    v4 &= 0xFFFFE3FF;
                    v9 = F1.INSTANCE.getLinearTrackColor(((s)o1), 6);
                    v8 = v5;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                w2 = w0;
                v8 = v5;
                v9 = v1;
            }
            ((s)o1).endDefaults();
            ProgressIndicatorKt.LinearProgressIndicator-_5eSR-E(f, w2, v8, v9, F1.INSTANCE.getLinearStrokeCap-KaPHkGw(), ((s)o1), v4 & 14 | 0x6000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00, 0);
            w1 = w2;
            v5 = v8;
            v7 = v9;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v7 = v1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, w1, v5, v7, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $progress;
                final long $trackColor;

                {
                    this.$progress = f;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-eaDK9VM(this.$progress, this.$modifier, this.$color, this.$trackColor, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LinearProgressIndicator-rIrjwxo(w w0, long v, long v1, int v2, float f, o o0, int v3, int v4) {
        w w1;
        w w2;
        float f1;
        int v10;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x21D4B971);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            if((v4 & 2) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x20 : 16;
            }
            else {
                v6 = v;
                v7 = 16;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x100 : 0x80;
            }
            else {
                v8 = v1;
                v9 = 0x80;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
            v10 = v2;
        }
        else if((v3 & 0xC00) == 0) {
            v10 = v2;
            v5 |= (((s)o1).changed(v10) ? 0x800 : 0x400);
        }
        else {
            v10 = v2;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
            f1 = f;
        }
        else if((v3 & 0x6000) == 0) {
            f1 = f;
            v5 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        else {
            f1 = f;
        }
        if((v5 & 9363) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 2) != 0) {
                    v6 = F1.INSTANCE.getLinearColor(s0, 6);
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v8 = F1.INSTANCE.getLinearTrackColor(s0, 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v10 = F1.INSTANCE.getLinearStrokeCap-KaPHkGw();
                }
                if((v4 & 16) != 0) {
                    f1 = F1.INSTANCE.getLinearIndicatorTrackGapSize-D9Ej5fM();
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v4 & 2) != 0) {
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                w2 = w0;
            }
            s0.endDefaults();
            InfiniteTransition infiniteTransition0 = InfiniteTransitionKt.rememberInfiniteTransition(null, s0, 0, 1);
            a2 a20 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 1.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.keyframes(androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineHead.1.INSTANCE), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            a2 a21 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 1.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.keyframes(androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineTail.1.INSTANCE), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            a2 a22 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 1.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.keyframes(androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineHead.1.INSTANCE), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            a2 a23 = InfiniteTransitionKt.animateFloat(infiniteTransition0, 0.0f, 1.0f, androidx.compose.animation.core.f.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.f.keyframes(androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineTail.1.INSTANCE), null, 0L, 6, null), null, s0, InfiniteTransition.$stable | 0x1B0 | N.$stable << 9, 8);
            w w3 = SizeKt.size-VpY3zN4(ProgressSemanticsKt.progressSemantics(w2.then(ProgressIndicatorKt.b)), ProgressIndicatorKt.c, ProgressIndicatorKt.d);
            boolean z = s0.changed(a20);
            int v11 = ((v5 & 0x380 ^ 0x180) <= 0x100 || !s0.changed(v8)) && (v5 & 0x180) != 0x100 ? 0 : 1;
            boolean z1 = s0.changed(a21);
            int v12 = ((v5 & 0x70 ^ 0x30) <= 0x20 || !s0.changed(v6)) && (v5 & 0x30) != 0x20 ? 0 : 1;
            boolean z2 = s0.changed(a22);
            boolean z3 = s0.changed(a23);
            Object object0 = s0.rememberedValue();
            if((((0xE000 & v5) == 0x4000 ? 1 : 0) | ((v5 & 0x1C00) == 0x800 ? 1 : 0) | z | v11 | z1 | v12 | z2 | z3) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new l(v10, f1, a20, v8, a21, v6, a22, a23) {
                    final long $color;
                    final a2 $firstLineHead;
                    final a2 $firstLineTail;
                    final float $gapSize;
                    final a2 $secondLineHead;
                    final a2 $secondLineTail;
                    final int $strokeCap;
                    final long $trackColor;

                    {
                        this.$strokeCap = v;
                        this.$gapSize = f;
                        this.$firstLineHead = a20;
                        this.$trackColor = v1;
                        this.$firstLineTail = a21;
                        this.$color = v2;
                        this.$secondLineHead = a22;
                        this.$secondLineTail = a23;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = r.getHeight-impl(drawScope0.getSize-NH-jbRc());
                        int v = B1.Companion.getButt-KaPHkGw();
                        float f1 = (B1.equals-impl0(this.$strokeCap, v) || r.getHeight-impl(drawScope0.getSize-NH-jbRc()) > r.getWidth-impl(drawScope0.getSize-NH-jbRc()) ? this.$gapSize : j.constructor-impl(drawScope0.toDp-u2uoSUM(f) + this.$gapSize)) / drawScope0.toDp-u2uoSUM(r.getWidth-impl(drawScope0.getSize-NH-jbRc()));
                        if(Float.compare(((Number)this.$firstLineHead.getValue()).floatValue(), 1.0f - f1) < 0) {
                            ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, (((Number)this.$firstLineHead.getValue()).floatValue() > 0.0f ? ((Number)this.$firstLineHead.getValue()).floatValue() + f1 : 0.0f), 1.0f, this.$trackColor, f, this.$strokeCap);
                        }
                        if(((Number)this.$firstLineHead.getValue()).floatValue() - ((Number)this.$firstLineTail.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, ((Number)this.$firstLineHead.getValue()).floatValue(), ((Number)this.$firstLineTail.getValue()).floatValue(), this.$color, f, this.$strokeCap);
                        }
                        if(((Number)this.$firstLineTail.getValue()).floatValue() > f1) {
                            ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, (((Number)this.$secondLineHead.getValue()).floatValue() > 0.0f ? ((Number)this.$secondLineHead.getValue()).floatValue() + f1 : 0.0f), (((Number)this.$firstLineTail.getValue()).floatValue() < 1.0f ? ((Number)this.$firstLineTail.getValue()).floatValue() - f1 : 1.0f), this.$trackColor, f, this.$strokeCap);
                        }
                        if(((Number)this.$secondLineHead.getValue()).floatValue() - ((Number)this.$secondLineTail.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, ((Number)this.$secondLineHead.getValue()).floatValue(), ((Number)this.$secondLineTail.getValue()).floatValue(), this.$color, f, this.$strokeCap);
                        }
                        if(((Number)this.$secondLineTail.getValue()).floatValue() > f1) {
                            ProgressIndicatorKt.access$drawLinearIndicator-qYKTg0g(drawScope0, 0.0f, (((Number)this.$secondLineTail.getValue()).floatValue() < 1.0f ? ((Number)this.$secondLineTail.getValue()).floatValue() - f1 : 1.0f), this.$trackColor, f, this.$strokeCap);
                        }
                    }
                };
                s0.updateRememberedValue(object0);
            }
            CanvasKt.Canvas(w3, ((l)object0), s0, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v6, v8, v10, f1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $color;
                final float $gapSize;
                final w $modifier;
                final int $strokeCap;
                final long $trackColor;

                {
                    this.$modifier = w0;
                    this.$color = v;
                    this.$trackColor = v1;
                    this.$strokeCap = v2;
                    this.$gapSize = f;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(this.$modifier, this.$color, this.$trackColor, this.$strokeCap, this.$gapSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineHead.1 extends Lambda implements l {
            public static final androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineHead.1 INSTANCE;

            static {
                androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineHead.1.INSTANCE = new androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineHead.1();
            }

            public androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineHead.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U)object0));
                return L.INSTANCE;
            }

            public final void invoke(U u0) {
                u0.setDurationMillis(1800);
                u0.using(u0.at(0.0f, 0), ProgressIndicatorKt.access$getFirstLineHeadEasing$p());
                u0.at(1.0f, 750);
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineTail.1 extends Lambda implements l {
            public static final androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineTail.1 INSTANCE;

            static {
                androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineTail.1.INSTANCE = new androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineTail.1();
            }

            public androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.firstLineTail.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U)object0));
                return L.INSTANCE;
            }

            public final void invoke(U u0) {
                u0.setDurationMillis(1800);
                u0.using(u0.at(0.0f, 333), ProgressIndicatorKt.access$getFirstLineTailEasing$p());
                u0.at(1.0f, 0x49F);
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineHead.1 extends Lambda implements l {
            public static final androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineHead.1 INSTANCE;

            static {
                androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineHead.1.INSTANCE = new androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineHead.1();
            }

            public androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineHead.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U)object0));
                return L.INSTANCE;
            }

            public final void invoke(U u0) {
                u0.setDurationMillis(1800);
                u0.using(u0.at(0.0f, 1000), ProgressIndicatorKt.access$getSecondLineHeadEasing$p());
                u0.at(1.0f, 0x61F);
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineTail.1 extends Lambda implements l {
            public static final androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineTail.1 INSTANCE;

            static {
                androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineTail.1.INSTANCE = new androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineTail.1();
            }

            public androidx.compose.material3.ProgressIndicatorKt.LinearProgressIndicator.secondLineTail.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U)object0));
                return L.INSTANCE;
            }

            public final void invoke(U u0) {
                u0.setDurationMillis(1800);
                u0.using(u0.at(0.0f, 0x4F3), ProgressIndicatorKt.access$getSecondLineTailEasing$p());
                u0.at(1.0f, 1800);
            }
        }

    }

    public static final void a(DrawScope drawScope0, float f, float f1, long v, androidx.compose.ui.graphics.drawscope.o o0) {
        float f2 = o0.getWidth() / 2.0f;
        float f3 = r.getWidth-impl(drawScope0.getSize-NH-jbRc()) - 2.0f * f2;
        DrawScope.drawArc-yD3GUKo$default(drawScope0, v, f, f1, false, O.j.Offset(f2, f2), O.s.Size(f3, f3), 0.0f, o0, null, 0, 0x340, null);
    }

    public static final void access$drawCircularIndicator-42QJj7c(DrawScope drawScope0, float f, float f1, long v, androidx.compose.ui.graphics.drawscope.o o0) {
        ProgressIndicatorKt.a(drawScope0, f, f1, v, o0);
    }

    public static final void access$drawCircularIndicatorTrack-bw27NRU(DrawScope drawScope0, long v, androidx.compose.ui.graphics.drawscope.o o0) {
        ProgressIndicatorKt.a(drawScope0, 0.0f, 360.0f, v, o0);
    }

    public static final void access$drawDeterminateCircularIndicator-42QJj7c(DrawScope drawScope0, float f, float f1, long v, androidx.compose.ui.graphics.drawscope.o o0) {
        ProgressIndicatorKt.a(drawScope0, f, f1, v, o0);
    }

    public static final void access$drawIndeterminateCircularIndicator-hrjfTZI(DrawScope drawScope0, float f, float f1, float f2, long v, androidx.compose.ui.graphics.drawscope.o o0) {
        ProgressIndicatorKt.a(drawScope0, f + (B1.equals-impl0(o0.getCap-KaPHkGw(), B1.Companion.getButt-KaPHkGw()) ? 0.0f : f1 / (ProgressIndicatorKt.e / 2.0f) * 57.29578f / 2.0f), Math.max(f2, 0.1f), v, o0);
    }

    public static final void access$drawLinearIndicator-qYKTg0g(DrawScope drawScope0, float f, float f1, long v, float f2, int v1) {
        float f3 = r.getWidth-impl(drawScope0.getSize-NH-jbRc());
        float f4 = r.getHeight-impl(drawScope0.getSize-NH-jbRc());
        boolean z = drawScope0.getLayoutDirection() == LayoutDirection.Ltr;
        float f5 = (z ? f : 1.0f - f1) * f3;
        float f6 = (z ? f1 : 1.0f - f) * f3;
        if(B1.equals-impl0(v1, B1.Companion.getButt-KaPHkGw()) || f4 > f3) {
            DrawScope.drawLine-NGM6Ib0$default(drawScope0, v, O.j.Offset(f5, f4 / 2.0f), O.j.Offset(f6, f4 / 2.0f), f2, 0, null, 0.0f, null, 0, 0x1F0, null);
        }
        else {
            h h0 = A.rangeTo(f2 / 2.0f, f3 - f2 / 2.0f);
            float f7 = ((Number)B.coerceIn(f5, h0)).floatValue();
            float f8 = ((Number)B.coerceIn(f6, h0)).floatValue();
            if(Math.abs(f1 - f) > 0.0f) {
                DrawScope.drawLine-NGM6Ib0$default(drawScope0, v, O.j.Offset(f7, f4 / 2.0f), O.j.Offset(f8, f4 / 2.0f), f2, v1, null, 0.0f, null, 0, 480, null);
            }
        }
    }

    public static final x access$getCircularEasing$p() {
        return ProgressIndicatorKt.j;
    }

    public static final x access$getFirstLineHeadEasing$p() {
        return ProgressIndicatorKt.f;
    }

    public static final x access$getFirstLineTailEasing$p() {
        return ProgressIndicatorKt.g;
    }

    public static final x access$getSecondLineHeadEasing$p() {
        return ProgressIndicatorKt.h;
    }

    public static final x access$getSecondLineTailEasing$p() {
        return ProgressIndicatorKt.i;
    }

    public static final float access$getSemanticsBoundsPadding$p() {
        return ProgressIndicatorKt.a;
    }

    public static final float getCircularIndicatorDiameter() {
        return ProgressIndicatorKt.e;
    }

    public static final float getLinearIndicatorHeight() {
        return ProgressIndicatorKt.d;
    }

    public static final float getLinearIndicatorWidth() {
        return ProgressIndicatorKt.c;
    }
}

