package com.kakao.kandinsky.designsystem.util;

import B.e;
import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J;\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0018\u001A\u00020\u0019J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001R\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\n¨\u0006\u001E"}, d2 = {"Lcom/kakao/kandinsky/designsystem/util/Transform;", "", "transitionX", "", "transitionY", "rotateZ", "scaleX", "scaleY", "(FFFFF)V", "getRotateZ", "()F", "getScaleX", "getScaleY", "getTransitionX", "getTransitionY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "getMatrix", "Landroid/graphics/Matrix;", "hashCode", "", "toString", "", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Transform {
    public static final int $stable;
    private final float rotateZ;
    private final float scaleX;
    private final float scaleY;
    private final float transitionX;
    private final float transitionY;

    public Transform() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
    }

    public Transform(float f, float f1, float f2, float f3, float f4) {
        super();
        this.transitionX = f;
        this.transitionY = f1;
        this.rotateZ = f2;
        this.scaleX = f3;
        this.scaleY = f4;
    }

    public Transform(float f, float f1, float f2, float f3, float f4, int v, s s0) {
        this(((v & 1) == 0 ? f : 0.0f), ((v & 2) == 0 ? f1 : 0.0f), ((v & 4) == 0 ? f2 : 0.0f), ((v & 8) == 0 ? f3 : 1.0f), ((v & 16) == 0 ? f4 : 1.0f));
    }

    public final float component1() {
        return this.transitionX;
    }

    public final float component2() {
        return this.transitionY;
    }

    public final float component3() {
        return this.rotateZ;
    }

    public final float component4() {
        return this.scaleX;
    }

    public final float component5() {
        return this.scaleY;
    }

    public final Transform copy(float f, float f1, float f2, float f3, float f4) {
        return new Transform(f, f1, f2, f3, f4);
    }

    public static Transform copy$default(Transform transform0, float f, float f1, float f2, float f3, float f4, int v, Object object0) {
        if((v & 1) != 0) {
            f = transform0.transitionX;
        }
        if((v & 2) != 0) {
            f1 = transform0.transitionY;
        }
        if((v & 4) != 0) {
            f2 = transform0.rotateZ;
        }
        if((v & 8) != 0) {
            f3 = transform0.scaleX;
        }
        if((v & 16) != 0) {
            f4 = transform0.scaleY;
        }
        return transform0.copy(f, f1, f2, f3, f4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Transform)) {
            return false;
        }
        if(Float.compare(this.transitionX, ((Transform)object0).transitionX) != 0) {
            return false;
        }
        if(Float.compare(this.transitionY, ((Transform)object0).transitionY) != 0) {
            return false;
        }
        if(Float.compare(this.rotateZ, ((Transform)object0).rotateZ) != 0) {
            return false;
        }
        return Float.compare(this.scaleX, ((Transform)object0).scaleX) == 0 ? Float.compare(this.scaleY, ((Transform)object0).scaleY) == 0 : false;
    }

    public final Matrix getMatrix() {
        Matrix matrix0 = new Matrix();
        matrix0.postScale(this.scaleX, this.scaleY);
        matrix0.postRotate(this.rotateZ);
        matrix0.postTranslate(this.transitionX, this.transitionY);
        return matrix0;
    }

    public final float getRotateZ() {
        return this.rotateZ;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final float getTransitionX() {
        return this.transitionX;
    }

    public final float getTransitionY() {
        return this.transitionY;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.scaleY) + e.a(this.scaleX, e.a(this.rotateZ, e.a(this.transitionY, Float.hashCode(this.transitionX) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Transform(transitionX=");
        stringBuilder0.append(this.transitionX);
        stringBuilder0.append(", transitionY=");
        stringBuilder0.append(this.transitionY);
        stringBuilder0.append(", rotateZ=");
        stringBuilder0.append(this.rotateZ);
        stringBuilder0.append(", scaleX=");
        stringBuilder0.append(this.scaleX);
        stringBuilder0.append(", scaleY=");
        return e.h(this.scaleY, ")", stringBuilder0);
    }
}

