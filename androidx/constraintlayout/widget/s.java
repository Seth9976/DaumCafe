package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public final class s extends e {
    public float alpha;
    public boolean applyElevation;
    public float elevation;
    public float rotation;
    public float rotationX;
    public float rotationY;
    public float scaleX;
    public float scaleY;
    public float transformPivotX;
    public float transformPivotY;
    public float translationX;
    public float translationY;
    public float translationZ;

    public s(int v, int v1) {
        super(v, v1);
        this.alpha = 1.0f;
        this.applyElevation = false;
        this.elevation = 0.0f;
        this.rotation = 0.0f;
        this.rotationX = 0.0f;
        this.rotationY = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.transformPivotX = 0.0f;
        this.transformPivotY = 0.0f;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        this.translationZ = 0.0f;
    }

    public s(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.alpha = 1.0f;
        this.applyElevation = false;
        this.elevation = 0.0f;
        this.rotation = 0.0f;
        this.rotationX = 0.0f;
        this.rotationY = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.transformPivotX = 0.0f;
        this.transformPivotY = 0.0f;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        this.translationZ = 0.0f;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.ConstraintSet);
        int v1 = typedArray0.getIndexCount();
        for(int v = 0; v < v1; ++v) {
            int v2 = typedArray0.getIndex(v);
            if(v2 == x.ConstraintSet_android_alpha) {
                this.alpha = typedArray0.getFloat(v2, this.alpha);
            }
            else if(v2 == x.ConstraintSet_android_elevation) {
                this.elevation = typedArray0.getFloat(v2, this.elevation);
                this.applyElevation = true;
            }
            else if(v2 == x.ConstraintSet_android_rotationX) {
                this.rotationX = typedArray0.getFloat(v2, this.rotationX);
            }
            else if(v2 == x.ConstraintSet_android_rotationY) {
                this.rotationY = typedArray0.getFloat(v2, this.rotationY);
            }
            else if(v2 == x.ConstraintSet_android_rotation) {
                this.rotation = typedArray0.getFloat(v2, this.rotation);
            }
            else if(v2 == x.ConstraintSet_android_scaleX) {
                this.scaleX = typedArray0.getFloat(v2, this.scaleX);
            }
            else if(v2 == x.ConstraintSet_android_scaleY) {
                this.scaleY = typedArray0.getFloat(v2, this.scaleY);
            }
            else if(v2 == x.ConstraintSet_android_transformPivotX) {
                this.transformPivotX = typedArray0.getFloat(v2, this.transformPivotX);
            }
            else if(v2 == x.ConstraintSet_android_transformPivotY) {
                this.transformPivotY = typedArray0.getFloat(v2, this.transformPivotY);
            }
            else if(v2 == x.ConstraintSet_android_translationX) {
                this.translationX = typedArray0.getFloat(v2, this.translationX);
            }
            else if(v2 == x.ConstraintSet_android_translationY) {
                this.translationY = typedArray0.getFloat(v2, this.translationY);
            }
            else if(v2 == x.ConstraintSet_android_translationZ) {
                this.translationZ = typedArray0.getFloat(v2, this.translationZ);
            }
        }
        typedArray0.recycle();
    }

    public s(s s0) {
        super(s0);
        this.alpha = 1.0f;
        this.applyElevation = false;
        this.elevation = 0.0f;
        this.rotation = 0.0f;
        this.rotationX = 0.0f;
        this.rotationY = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.transformPivotX = 0.0f;
        this.transformPivotY = 0.0f;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        this.translationZ = 0.0f;
    }
}

