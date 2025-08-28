package androidx.compose.ui.graphics;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.k;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class SimpleGraphicsLayerModifier extends v implements K {
    public boolean A;
    public n1 B;
    public long C;
    public long D;
    public int E;
    public final l F;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public long y;
    public w1 z;

    public SimpleGraphicsLayerModifier(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3, int v4, s s0) {
        this(f, f1, f2, f3, f4, f5, f6, f7, f8, f9, v, w10, z, n10, v1, v2, ((v4 & 0x10000) == 0 ? v3 : n0.Companion.getAuto--NrFUSI()), null);
    }

    public SimpleGraphicsLayerModifier(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3, s s0) {
        super();
        this.o = f;
        this.p = f1;
        this.q = f2;
        this.r = f3;
        this.s = f4;
        this.t = f5;
        this.u = f6;
        this.v = f7;
        this.w = f8;
        this.x = f9;
        this.y = v;
        this.z = w10;
        this.A = z;
        this.B = n10;
        this.C = v1;
        this.D = v2;
        this.E = v3;
        this.F = new SimpleGraphicsLayerModifier.layerBlock.1(this);
    }

    public final float getAlpha() {
        return this.q;
    }

    public final long getAmbientShadowColor-0d7_KjU() {
        return this.C;
    }

    public final float getCameraDistance() {
        return this.x;
    }

    public final boolean getClip() {
        return this.A;
    }

    public final int getCompositingStrategy--NrFUSI() {
        return this.E;
    }

    public final n1 getRenderEffect() {
        return this.B;
    }

    public final float getRotationX() {
        return this.u;
    }

    public final float getRotationY() {
        return this.v;
    }

    public final float getRotationZ() {
        return this.w;
    }

    public final float getScaleX() {
        return this.o;
    }

    public final float getScaleY() {
        return this.p;
    }

    public final float getShadowElevation() {
        return this.t;
    }

    public final w1 getShape() {
        return this.z;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final long getSpotShadowColor-0d7_KjU() {
        return this.D;
    }

    public final long getTransformOrigin-SzJe1aQ() {
        return this.y;
    }

    public final float getTranslationX() {
        return this.r;
    }

    public final float getTranslationY() {
        return this.s;
    }

    public final void invalidateLayerBlock() {
        NodeCoordinator nodeCoordinator0 = k.requireCoordinator-64DMado(this, 2).getWrapped$ui_release();
        if(nodeCoordinator0 != null) {
            nodeCoordinator0.updateLayerBlock(this.F, true);
        }
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(this) {
            final N0 $placeable;

            {
                this.$placeable = n00;
                SimpleGraphicsLayerModifier.this = simpleGraphicsLayerModifier0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                l l0 = SimpleGraphicsLayerModifier.this.F;
                M0.placeWithLayer$default(m00, this.$placeable, 0, 0, 0.0f, l0, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setAlpha(float f) {
        this.q = f;
    }

    public final void setAmbientShadowColor-8_81llA(long v) {
        this.C = v;
    }

    public final void setCameraDistance(float f) {
        this.x = f;
    }

    public final void setClip(boolean z) {
        this.A = z;
    }

    public final void setCompositingStrategy-aDBOjCE(int v) {
        this.E = v;
    }

    public final void setRenderEffect(n1 n10) {
        this.B = n10;
    }

    public final void setRotationX(float f) {
        this.u = f;
    }

    public final void setRotationY(float f) {
        this.v = f;
    }

    public final void setRotationZ(float f) {
        this.w = f;
    }

    public final void setScaleX(float f) {
        this.o = f;
    }

    public final void setScaleY(float f) {
        this.p = f;
    }

    public final void setShadowElevation(float f) {
        this.t = f;
    }

    public final void setShape(w1 w10) {
        this.z = w10;
    }

    public final void setSpotShadowColor-8_81llA(long v) {
        this.D = v;
    }

    public final void setTransformOrigin-__ExYCQ(long v) {
        this.y = v;
    }

    public final void setTranslationX(float f) {
        this.r = f;
    }

    public final void setTranslationY(float f) {
        this.s = f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        stringBuilder0.append(this.o);
        stringBuilder0.append(", scaleY=");
        stringBuilder0.append(this.p);
        stringBuilder0.append(", alpha = ");
        stringBuilder0.append(this.q);
        stringBuilder0.append(", translationX=");
        stringBuilder0.append(this.r);
        stringBuilder0.append(", translationY=");
        stringBuilder0.append(this.s);
        stringBuilder0.append(", shadowElevation=");
        stringBuilder0.append(this.t);
        stringBuilder0.append(", rotationX=");
        stringBuilder0.append(this.u);
        stringBuilder0.append(", rotationY=");
        stringBuilder0.append(this.v);
        stringBuilder0.append(", rotationZ=");
        stringBuilder0.append(this.w);
        stringBuilder0.append(", cameraDistance=");
        stringBuilder0.append(this.x);
        stringBuilder0.append(", transformOrigin=");
        stringBuilder0.append(J1.toString-impl(this.y));
        stringBuilder0.append(", shape=");
        stringBuilder0.append(this.z);
        stringBuilder0.append(", clip=");
        stringBuilder0.append(this.A);
        stringBuilder0.append(", renderEffect=");
        stringBuilder0.append(this.B);
        stringBuilder0.append(", ambientShadowColor=");
        j0.z(this.C, ", spotShadowColor=", stringBuilder0);
        j0.z(this.D, ", compositingStrategy=", stringBuilder0);
        stringBuilder0.append(n0.toString-impl(this.E));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

