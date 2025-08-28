package androidx.compose.ui.text.platform.style;

import O.r;
import U7.a;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.text.platform.i;

public final class ShaderBrushSpan extends CharacterStyle implements UpdateAppearance {
    public static final int $stable;
    public final r1 b;
    public final float c;
    public final D0 d;
    public final a2 e;

    public ShaderBrushSpan(r1 r10, float f) {
        super();
        this.b = r10;
        this.c = f;
        this.d = S1.mutableStateOf$default(r.box-impl(r.Companion.getUnspecified-NH-jbRc()), null, 2, null);
        this.e = N1.derivedStateOf(new a() {
            {
                ShaderBrushSpan.this = shaderBrushSpan0;
                super(0);
            }

            // 去混淆评级： 低(20)
            public final Shader invoke() {
                return ShaderBrushSpan.this.getSize-NH-jbRc() != 0x7FC000007FC00000L && !r.isEmpty-impl(ShaderBrushSpan.this.getSize-NH-jbRc()) ? ShaderBrushSpan.this.getShaderBrush().createShader-uvyYCjk(ShaderBrushSpan.this.getSize-NH-jbRc()) : null;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final float getAlpha() {
        return this.c;
    }

    public final r1 getShaderBrush() {
        return this.b;
    }

    public final long getSize-NH-jbRc() {
        return ((r)this.d.getValue()).unbox-impl();
    }

    public final void setSize-uvyYCjk(long v) {
        r r0 = r.box-impl(v);
        this.d.setValue(r0);
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        i.setAlpha(textPaint0, this.c);
        textPaint0.setShader(((Shader)this.e.getValue()));
    }
}

