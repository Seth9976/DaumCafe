package androidx.compose.ui.graphics;

import O.l;
import O.r;
import g0.e;
import g0.o;

public interface x0 extends e {
    static long access$getAmbientShadowColor-0d7_KjU$jd(x0 x00) {
        return x00.super.getAmbientShadowColor-0d7_KjU();
    }

    static int access$getCompositingStrategy--NrFUSI$jd(x0 x00) {
        return x00.super.getCompositingStrategy--NrFUSI();
    }

    static n1 access$getRenderEffect$jd(x0 x00) {
        return x00.super.getRenderEffect();
    }

    static long access$getSize-NH-jbRc$jd(x0 x00) {
        return x00.super.getSize-NH-jbRc();
    }

    static long access$getSpotShadowColor-0d7_KjU$jd(x0 x00) {
        return x00.super.getSpotShadowColor-0d7_KjU();
    }

    static int access$roundToPx--R2X_6o$jd(x0 x00, long v) {
        return x00.super.roundToPx--R2X_6o(v);
    }

    static int access$roundToPx-0680j_4$jd(x0 x00, float f) {
        return x00.super.roundToPx-0680j_4(f);
    }

    static void access$setAmbientShadowColor-8_81llA$jd(x0 x00, long v) {
        x00.super.setAmbientShadowColor-8_81llA(v);
    }

    static void access$setCompositingStrategy-aDBOjCE$jd(x0 x00, int v) {
        x00.super.setCompositingStrategy-aDBOjCE(v);
    }

    static void access$setRenderEffect$jd(x0 x00, n1 n10) {
        x00.super.setRenderEffect(n10);
    }

    static void access$setSpotShadowColor-8_81llA$jd(x0 x00, long v) {
        x00.super.setSpotShadowColor-8_81llA(v);
    }

    static float access$toDp-GaN1DYA$jd(x0 x00, long v) {
        return x00.super.toDp-GaN1DYA(v);
    }

    static float access$toDp-u2uoSUM$jd(x0 x00, float f) {
        return x00.super.toDp-u2uoSUM(f);
    }

    static float access$toDp-u2uoSUM$jd(x0 x00, int v) {
        return x00.super.toDp-u2uoSUM(v);
    }

    static long access$toDpSize-k-rfVVM$jd(x0 x00, long v) {
        return x00.super.toDpSize-k-rfVVM(v);
    }

    static float access$toPx--R2X_6o$jd(x0 x00, long v) {
        return x00.super.toPx--R2X_6o(v);
    }

    static float access$toPx-0680j_4$jd(x0 x00, float f) {
        return x00.super.toPx-0680j_4(f);
    }

    static l access$toRect$jd(x0 x00, o o0) {
        return x00.super.toRect(o0);
    }

    static long access$toSize-XkaWNTQ$jd(x0 x00, long v) {
        return x00.super.toSize-XkaWNTQ(v);
    }

    static long access$toSp-0xMU5do$jd(x0 x00, float f) {
        return x00.super.toSp-0xMU5do(f);
    }

    static long access$toSp-kPz2Gy4$jd(x0 x00, float f) {
        return x00.super.toSp-kPz2Gy4(f);
    }

    static long access$toSp-kPz2Gy4$jd(x0 x00, int v) {
        return x00.super.toSp-kPz2Gy4(v);
    }

    float getAlpha();

    default long getAmbientShadowColor-0d7_KjU() {
        return y0.getDefaultShadowColor();
    }

    float getCameraDistance();

    boolean getClip();

    default int getCompositingStrategy--NrFUSI() {
        return n0.Companion.getAuto--NrFUSI();
    }

    @Override  // g0.e
    float getDensity();

    @Override  // g0.e
    float getFontScale();

    default n1 getRenderEffect() {
        return null;
    }

    float getRotationX();

    float getRotationY();

    float getRotationZ();

    float getScaleX();

    float getScaleY();

    float getShadowElevation();

    w1 getShape();

    default long getSize-NH-jbRc() {
        return r.Companion.getUnspecified-NH-jbRc();
    }

    default long getSpotShadowColor-0d7_KjU() {
        return y0.getDefaultShadowColor();
    }

    long getTransformOrigin-SzJe1aQ();

    float getTranslationX();

    float getTranslationY();

    @Override  // g0.e
    default int roundToPx--R2X_6o(long v) {
        return e.super.roundToPx--R2X_6o(v);
    }

    @Override  // g0.e
    default int roundToPx-0680j_4(float f) {
        return e.super.roundToPx-0680j_4(f);
    }

    void setAlpha(float arg1);

    default void setAmbientShadowColor-8_81llA(long v) {
    }

    void setCameraDistance(float arg1);

    void setClip(boolean arg1);

    default void setCompositingStrategy-aDBOjCE(int v) {
    }

    default void setRenderEffect(n1 n10) {
    }

    void setRotationX(float arg1);

    void setRotationY(float arg1);

    void setRotationZ(float arg1);

    void setScaleX(float arg1);

    void setScaleY(float arg1);

    void setShadowElevation(float arg1);

    void setShape(w1 arg1);

    default void setSpotShadowColor-8_81llA(long v) {
    }

    void setTransformOrigin-__ExYCQ(long arg1);

    void setTranslationX(float arg1);

    void setTranslationY(float arg1);

    @Override  // g0.e
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // g0.e
    default float toDp-u2uoSUM(float f) {
        return e.super.toDp-u2uoSUM(f);
    }

    @Override  // g0.e
    default float toDp-u2uoSUM(int v) {
        return e.super.toDp-u2uoSUM(v);
    }

    @Override  // g0.e
    default long toDpSize-k-rfVVM(long v) {
        return e.super.toDpSize-k-rfVVM(v);
    }

    @Override  // g0.e
    default float toPx--R2X_6o(long v) {
        return e.super.toPx--R2X_6o(v);
    }

    @Override  // g0.e
    default float toPx-0680j_4(float f) {
        return e.super.toPx-0680j_4(f);
    }

    @Override  // g0.e
    default l toRect(o o0) {
        return e.super.toRect(o0);
    }

    @Override  // g0.e
    default long toSize-XkaWNTQ(long v) {
        return e.super.toSize-XkaWNTQ(v);
    }

    @Override  // g0.e
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // g0.e
    default long toSp-kPz2Gy4(float f) {
        return e.super.toSp-kPz2Gy4(f);
    }

    @Override  // g0.e
    default long toSp-kPz2Gy4(int v) {
        return e.super.toSp-kPz2Gy4(v);
    }
}

