package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;

public final class o implements Q0 {
    public final Paint a;
    public int b;
    public Shader c;
    public d0 d;
    public W0 e;

    public o() {
        this(q.makeNativePaint());
    }

    public o(Paint paint0) {
        super();
        this.a = paint0;
        this.b = K.Companion.getSrcOver-0nO6VwU();
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public Paint asFrameworkPaint() {
        return this.a;
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public float getAlpha() {
        return q.getNativeAlpha(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public int getBlendMode-0nO6VwU() {
        return this.b;
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public long getColor-0d7_KjU() {
        return q.getNativeColor(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public d0 getColorFilter() {
        return this.d;
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public int getFilterQuality-f-v9h1I() {
        return q.getNativeFilterQuality(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public W0 getPathEffect() {
        return this.e;
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public Shader getShader() {
        return this.c;
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public int getStrokeCap-KaPHkGw() {
        return q.getNativeStrokeCap(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public int getStrokeJoin-LxFBmk8() {
        return q.getNativeStrokeJoin(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public float getStrokeMiterLimit() {
        return q.getNativeStrokeMiterLimit(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public float getStrokeWidth() {
        return q.getNativeStrokeWidth(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public int getStyle-TiuSbCo() {
        return q.getNativeStyle(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public boolean isAntiAlias() {
        return q.getNativeAntiAlias(this.a);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setAlpha(float f) {
        q.setNativeAlpha(this.a, f);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setAntiAlias(boolean z) {
        q.setNativeAntiAlias(this.a, z);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setBlendMode-s9anfk8(int v) {
        if(!K.equals-impl0(this.b, v)) {
            this.b = v;
            q.setNativeBlendMode-GB0RdKg(this.a, v);
        }
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setColor-8_81llA(long v) {
        q.setNativeColor-4WTKRHQ(this.a, v);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setColorFilter(d0 d00) {
        this.d = d00;
        q.setNativeColorFilter(this.a, d00);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setFilterQuality-vDHp3xo(int v) {
        q.setNativeFilterQuality-50PEsBU(this.a, v);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setPathEffect(W0 w00) {
        q.setNativePathEffect(this.a, w00);
        this.e = w00;
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setShader(Shader shader0) {
        this.c = shader0;
        q.setNativeShader(this.a, shader0);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setStrokeCap-BeK7IIE(int v) {
        q.setNativeStrokeCap-CSYIeUk(this.a, v);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setStrokeJoin-Ww9F2mQ(int v) {
        q.setNativeStrokeJoin-kLtJ_vA(this.a, v);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setStrokeMiterLimit(float f) {
        q.setNativeStrokeMiterLimit(this.a, f);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setStrokeWidth(float f) {
        q.setNativeStrokeWidth(this.a, f);
    }

    @Override  // androidx.compose.ui.graphics.Q0
    public void setStyle-k9PVt8s(int v) {
        q.setNativeStyle--5YerkU(this.a, v);
    }
}

