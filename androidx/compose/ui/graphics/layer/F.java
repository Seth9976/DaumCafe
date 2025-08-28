package androidx.compose.ui.graphics.layer;

import U7.l;
import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.unit.LayoutDirection;

public interface f {
    public static final e Companion;

    static {
        f.Companion = e.a;
    }

    Matrix calculateMatrix();

    void discardDisplayList();

    void draw(T arg1);

    float getAlpha();

    long getAmbientShadowColor-0d7_KjU();

    int getBlendMode-0nO6VwU();

    float getCameraDistance();

    boolean getClip();

    d0 getColorFilter();

    int getCompositingStrategy-ke2Ky5w();

    default boolean getHasDisplayList() {
        return true;
    }

    long getLayerId();

    long getOwnerId();

    long getPivotOffset-F1C5BW0();

    n1 getRenderEffect();

    float getRotationX();

    float getRotationY();

    float getRotationZ();

    float getScaleX();

    float getScaleY();

    float getShadowElevation();

    long getSpotShadowColor-0d7_KjU();

    float getTranslationX();

    float getTranslationY();

    boolean isInvalidated();

    void record(g0.e arg1, LayoutDirection arg2, GraphicsLayer arg3, l arg4);

    void setAlpha(float arg1);

    void setAmbientShadowColor-8_81llA(long arg1);

    void setBlendMode-s9anfk8(int arg1);

    void setCameraDistance(float arg1);

    void setClip(boolean arg1);

    void setColorFilter(d0 arg1);

    void setCompositingStrategy-Wpw9cng(int arg1);

    void setInvalidated(boolean arg1);

    void setOutline-O0kMr_c(Outline arg1, long arg2);

    void setPivotOffset-k-4lQ0M(long arg1);

    void setPosition-H0pRuoY(int arg1, int arg2, long arg3);

    void setRenderEffect(n1 arg1);

    void setRotationX(float arg1);

    void setRotationY(float arg1);

    void setRotationZ(float arg1);

    void setScaleX(float arg1);

    void setScaleY(float arg1);

    void setShadowElevation(float arg1);

    void setSpotShadowColor-8_81llA(long arg1);

    void setTranslationX(float arg1);

    void setTranslationY(float arg1);
}

