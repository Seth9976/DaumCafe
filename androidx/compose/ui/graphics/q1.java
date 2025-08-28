package androidx.compose.ui.graphics;

import O.l;
import O.r;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import g0.g;
import g0.o;
import kotlin.jvm.internal.A;

public final class q1 implements x0 {
    public static final int $stable;
    public int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public long i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long o;
    public w1 p;
    public boolean q;
    public int r;
    public long s;
    public e t;
    public LayoutDirection u;
    public n1 v;
    public O0 w;

    public q1() {
        super();
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.i = y0.getDefaultShadowColor();
        this.j = y0.getDefaultShadowColor();
        this.n = 8.0f;
        this.o = J1.Companion.getCenter-SzJe1aQ();
        this.p = m1.getRectangleShape();
        this.r = n0.Companion.getAuto--NrFUSI();
        this.s = r.Companion.getUnspecified-NH-jbRc();
        this.t = g.Density$default(1.0f, 0.0f, 2, null);
        this.u = LayoutDirection.Ltr;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getAlpha() {
        return this.e;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long getAmbientShadowColor-0d7_KjU() {
        return this.i;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getCameraDistance() {
        return this.n;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public boolean getClip() {
        return this.q;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public int getCompositingStrategy--NrFUSI() {
        return this.r;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getDensity() {
        return this.t.getDensity();
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getFontScale() {
        return this.t.getFontScale();
    }

    public final e getGraphicsDensity$ui_release() {
        return this.t;
    }

    public final LayoutDirection getLayoutDirection$ui_release() {
        return this.u;
    }

    public final int getMutatedFields$ui_release() {
        return this.b;
    }

    public final O0 getOutline$ui_release() {
        return this.w;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public n1 getRenderEffect() {
        return this.v;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getRotationX() {
        return this.k;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getRotationY() {
        return this.l;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getRotationZ() {
        return this.m;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getScaleX() {
        return this.c;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getScaleY() {
        return this.d;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getShadowElevation() {
        return this.h;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public w1 getShape() {
        return this.p;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long getSize-NH-jbRc() {
        return this.s;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long getSpotShadowColor-0d7_KjU() {
        return this.j;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long getTransformOrigin-SzJe1aQ() {
        return this.o;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getTranslationX() {
        return this.f;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float getTranslationY() {
        return this.g;
    }

    public final void reset() {
        this.setScaleX(1.0f);
        this.setScaleY(1.0f);
        this.setAlpha(1.0f);
        this.setTranslationX(0.0f);
        this.setTranslationY(0.0f);
        this.setShadowElevation(0.0f);
        this.setAmbientShadowColor-8_81llA(y0.getDefaultShadowColor());
        this.setSpotShadowColor-8_81llA(y0.getDefaultShadowColor());
        this.setRotationX(0.0f);
        this.setRotationY(0.0f);
        this.setRotationZ(0.0f);
        this.setCameraDistance(8.0f);
        this.setTransformOrigin-__ExYCQ(J1.Companion.getCenter-SzJe1aQ());
        this.setShape(m1.getRectangleShape());
        this.setClip(false);
        this.setRenderEffect(null);
        this.setCompositingStrategy-aDBOjCE(n0.Companion.getAuto--NrFUSI());
        this.setSize-uvyYCjk(r.Companion.getUnspecified-NH-jbRc());
        this.w = null;
        this.b = 0;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setAlpha(float f) {
        if(this.e != f) {
            this.b |= 4;
            this.e = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setAmbientShadowColor-8_81llA(long v) {
        if(!b0.equals-impl0(this.i, v)) {
            this.b |= 0x40;
            this.i = v;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setCameraDistance(float f) {
        if(this.n != f) {
            this.b |= 0x800;
            this.n = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setClip(boolean z) {
        if(this.q != z) {
            this.b |= 0x4000;
            this.q = z;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setCompositingStrategy-aDBOjCE(int v) {
        if(!n0.equals-impl0(this.r, v)) {
            this.b |= 0x8000;
            this.r = v;
        }
    }

    public final void setGraphicsDensity$ui_release(e e0) {
        this.t = e0;
    }

    public final void setLayoutDirection$ui_release(LayoutDirection layoutDirection0) {
        this.u = layoutDirection0;
    }

    public final void setMutatedFields$ui_release(int v) {
        this.b = v;
    }

    public final void setOutline$ui_release(O0 o00) {
        this.w = o00;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setRenderEffect(n1 n10) {
        if(!A.areEqual(this.v, n10)) {
            this.b |= 0x20000;
            this.v = n10;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setRotationX(float f) {
        if(this.k != f) {
            this.b |= 0x100;
            this.k = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setRotationY(float f) {
        if(this.l != f) {
            this.b |= 0x200;
            this.l = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setRotationZ(float f) {
        if(this.m != f) {
            this.b |= 0x400;
            this.m = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setScaleX(float f) {
        if(this.c != f) {
            this.b |= 1;
            this.c = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setScaleY(float f) {
        if(this.d != f) {
            this.b |= 2;
            this.d = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setShadowElevation(float f) {
        if(this.h != f) {
            this.b |= 0x20;
            this.h = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setShape(w1 w10) {
        if(!A.areEqual(this.p, w10)) {
            this.b |= 0x2000;
            this.p = w10;
        }
    }

    public void setSize-uvyYCjk(long v) {
        this.s = v;
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setSpotShadowColor-8_81llA(long v) {
        if(!b0.equals-impl0(this.j, v)) {
            this.b |= 0x80;
            this.j = v;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setTransformOrigin-__ExYCQ(long v) {
        if(!J1.equals-impl0(this.o, v)) {
            this.b |= 0x1000;
            this.o = v;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setTranslationX(float f) {
        if(this.f != f) {
            this.b |= 8;
            this.f = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public void setTranslationY(float f) {
        if(this.g != f) {
            this.b |= 16;
            this.g = f;
        }
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.graphics.x0
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }

    public final void updateOutline$ui_release() {
        this.w = this.getShape().createOutline-Pq9zytI(this.getSize-NH-jbRc(), this.u, this.t);
    }
}

