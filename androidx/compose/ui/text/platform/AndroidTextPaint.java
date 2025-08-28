package androidx.compose.ui.text.platform;

import O.r;
import U7.a;
import android.graphics.Paint.Style;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.S0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.drawscope.m;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.platform.extensions.d;
import androidx.compose.ui.text.style.C;
import androidx.compose.ui.text.style.z;
import kotlin.jvm.internal.A;

public final class AndroidTextPaint extends TextPaint {
    public static final int $stable = 8;
    public Q0 a;
    public z b;
    public int c;
    public u1 d;
    public P e;
    public a2 f;
    public r g;
    public j h;

    public AndroidTextPaint(int v, float f) {
        super(v);
        this.density = f;
        this.b = z.Companion.getNone();
        this.c = DrawScope.Companion.getDefaultBlendMode-0nO6VwU();
        this.d = u1.Companion.getNone();
    }

    public final Q0 a() {
        Q0 q00 = this.a;
        if(q00 != null) {
            return q00;
        }
        Q0 q01 = q.asComposePaint(this);
        this.a = q01;
        return q01;
    }

    public final int getBlendMode-0nO6VwU() {
        return this.c;
    }

    public final P getBrush$ui_text_release() {
        return this.e;
    }

    public static void getBrush$ui_text_release$annotations() {
    }

    public final r getBrushSize-VsRJwc0$ui_text_release() {
        return this.g;
    }

    public static void getBrushSize-VsRJwc0$ui_text_release$annotations() {
    }

    public final a2 getShaderState$ui_text_release() {
        return this.f;
    }

    public final u1 getShadow$ui_text_release() {
        return this.d;
    }

    public static void getShadow$ui_text_release$annotations() {
    }

    public final void setBlendMode-s9anfk8(int v) {
        if(K.equals-impl0(v, this.c)) {
            return;
        }
        ((o)this.a()).setBlendMode-s9anfk8(v);
        this.c = v;
    }

    public final void setBrush$ui_text_release(P p0) {
        this.e = p0;
    }

    public final void setBrush-12SF9DM(P p0, long v, float f) {
        Shader shader0 = null;
        if(p0 == null) {
            this.f = null;
            this.e = null;
            this.g = null;
            this.setShader(null);
            return;
        }
        if(p0 instanceof x1) {
            this.setColor-8_81llA(C.modulate-DxMtmZc(((x1)p0).getValue-0d7_KjU(), f));
            return;
        }
        if(p0 instanceof r1) {
            if((!A.areEqual(this.e, p0) || !(this.g == null ? false : r.equals-impl0(this.g.unbox-impl(), v))) && v != 0x7FC000007FC00000L) {
                this.e = p0;
                this.g = r.box-impl(v);
                this.f = N1.derivedStateOf(new a(v) {
                    final P $brush;
                    final long $size;

                    {
                        this.$brush = p0;
                        this.$size = v;
                        super(0);
                    }

                    public final Shader invoke() {
                        return ((r1)this.$brush).createShader-uvyYCjk(this.$size);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
            }
            Q0 q00 = this.a();
            a2 a20 = this.f;
            if(a20 != null) {
                shader0 = (Shader)a20.getValue();
            }
            ((o)q00).setShader(shader0);
            i.setAlpha(this, f);
        }
    }

    public static void setBrush-12SF9DM$default(AndroidTextPaint androidTextPaint0, P p0, long v, float f, int v1, Object object0) {
        if((v1 & 4) != 0) {
            f = NaNf;
        }
        androidTextPaint0.setBrush-12SF9DM(p0, v, f);
    }

    public final void setBrushSize-iaC8Vc4$ui_text_release(r r0) {
        this.g = r0;
    }

    public final void setColor-8_81llA(long v) {
        if(v != 16L) {
            this.setColor(e0.toArgb-8_81llA(v));
            this.f = null;
            this.e = null;
            this.g = null;
            this.setShader(null);
        }
    }

    public final void setDrawStyle(j j0) {
        if(j0 == null) {
            return;
        }
        if(!A.areEqual(this.h, j0)) {
            this.h = j0;
            if(A.areEqual(j0, m.INSTANCE)) {
                this.setStyle(Paint.Style.FILL);
                return;
            }
            if(j0 instanceof androidx.compose.ui.graphics.drawscope.o) {
                ((o)this.a()).setStyle-k9PVt8s(S0.Companion.getStroke-TiuSbCo());
                ((o)this.a()).setStrokeWidth(((androidx.compose.ui.graphics.drawscope.o)j0).getWidth());
                ((o)this.a()).setStrokeMiterLimit(((androidx.compose.ui.graphics.drawscope.o)j0).getMiter());
                ((o)this.a()).setStrokeJoin-Ww9F2mQ(((androidx.compose.ui.graphics.drawscope.o)j0).getJoin-LxFBmk8());
                ((o)this.a()).setStrokeCap-BeK7IIE(((androidx.compose.ui.graphics.drawscope.o)j0).getCap-KaPHkGw());
                ((o)this.a()).setPathEffect(((androidx.compose.ui.graphics.drawscope.o)j0).getPathEffect());
            }
        }
    }

    public final void setShaderState$ui_text_release(a2 a20) {
        this.f = a20;
    }

    public final void setShadow(u1 u10) {
        if(u10 == null) {
            return;
        }
        if(!A.areEqual(this.d, u10)) {
            this.d = u10;
            if(A.areEqual(u10, u1.Companion.getNone())) {
                this.clearShadowLayer();
                return;
            }
            this.setShadowLayer(d.correctBlurRadius(this.d.getBlurRadius()), O.i.getX-impl(this.d.getOffset-F1C5BW0()), O.i.getY-impl(this.d.getOffset-F1C5BW0()), e0.toArgb-8_81llA(this.d.getColor-0d7_KjU()));
        }
    }

    public final void setShadow$ui_text_release(u1 u10) {
        this.d = u10;
    }

    public final void setTextDecoration(z z0) {
        if(z0 == null) {
            return;
        }
        if(!A.areEqual(this.b, z0)) {
            this.b = z0;
            this.setUnderlineText(z0.contains(z.Companion.getUnderline()));
            this.setStrikeThruText(this.b.contains(z.Companion.getLineThrough()));
        }
    }
}

