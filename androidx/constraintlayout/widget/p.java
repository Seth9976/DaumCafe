package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

public final class p {
    public static final SparseIntArray a;
    public boolean applyElevation;
    public float elevation;
    public boolean mApply;
    public float rotation;
    public float rotationX;
    public float rotationY;
    public float scaleX;
    public float scaleY;
    public int transformPivotTarget;
    public float transformPivotX;
    public float transformPivotY;
    public float translationX;
    public float translationY;
    public float translationZ;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        p.a = sparseIntArray0;
        sparseIntArray0.append(x.Transform_android_rotation, 1);
        sparseIntArray0.append(x.Transform_android_rotationX, 2);
        sparseIntArray0.append(x.Transform_android_rotationY, 3);
        sparseIntArray0.append(x.Transform_android_scaleX, 4);
        sparseIntArray0.append(x.Transform_android_scaleY, 5);
        sparseIntArray0.append(x.Transform_android_transformPivotX, 6);
        sparseIntArray0.append(x.Transform_android_transformPivotY, 7);
        sparseIntArray0.append(x.Transform_android_translationX, 8);
        sparseIntArray0.append(x.Transform_android_translationY, 9);
        sparseIntArray0.append(x.Transform_android_translationZ, 10);
        sparseIntArray0.append(x.Transform_android_elevation, 11);
        sparseIntArray0.append(x.Transform_transformPivotTarget, 12);
    }

    public p() {
        super();
        this.mApply = false;
        this.rotation = 0.0f;
        this.rotationX = 0.0f;
        this.rotationY = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.transformPivotX = NaNf;
        this.transformPivotY = NaNf;
        this.transformPivotTarget = -1;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        this.translationZ = 0.0f;
        this.applyElevation = false;
        this.elevation = 0.0f;
    }

    public final void a(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.Transform);
        this.mApply = true;
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            switch(p.a.get(v2)) {
                case 1: {
                    this.rotation = typedArray0.getFloat(v2, this.rotation);
                    break;
                }
                case 2: {
                    this.rotationX = typedArray0.getFloat(v2, this.rotationX);
                    break;
                }
                case 3: {
                    this.rotationY = typedArray0.getFloat(v2, this.rotationY);
                    break;
                }
                case 4: {
                    this.scaleX = typedArray0.getFloat(v2, this.scaleX);
                    break;
                }
                case 5: {
                    this.scaleY = typedArray0.getFloat(v2, this.scaleY);
                    break;
                }
                case 6: {
                    this.transformPivotX = typedArray0.getDimension(v2, this.transformPivotX);
                    break;
                }
                case 7: {
                    this.transformPivotY = typedArray0.getDimension(v2, this.transformPivotY);
                    break;
                }
                case 8: {
                    this.translationX = typedArray0.getDimension(v2, this.translationX);
                    break;
                }
                case 9: {
                    this.translationY = typedArray0.getDimension(v2, this.translationY);
                    break;
                }
                case 10: {
                    this.translationZ = typedArray0.getDimension(v2, this.translationZ);
                    break;
                }
                case 11: {
                    this.applyElevation = true;
                    this.elevation = typedArray0.getDimension(v2, this.elevation);
                    break;
                }
                case 12: {
                    this.transformPivotTarget = r.g(typedArray0, v2, this.transformPivotTarget);
                }
            }
        }
        typedArray0.recycle();
    }

    public void copyFrom(p p0) {
        this.mApply = p0.mApply;
        this.rotation = p0.rotation;
        this.rotationX = p0.rotationX;
        this.rotationY = p0.rotationY;
        this.scaleX = p0.scaleX;
        this.scaleY = p0.scaleY;
        this.transformPivotX = p0.transformPivotX;
        this.transformPivotY = p0.transformPivotY;
        this.transformPivotTarget = p0.transformPivotTarget;
        this.translationX = p0.translationX;
        this.translationY = p0.translationY;
        this.translationZ = p0.translationZ;
        this.applyElevation = p0.applyElevation;
        this.elevation = p0.elevation;
    }
}

