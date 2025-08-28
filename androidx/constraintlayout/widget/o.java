package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public final class o {
    public float alpha;
    public boolean mApply;
    public float mProgress;
    public int mVisibilityMode;
    public int visibility;

    public o() {
        super();
        this.mApply = false;
        this.visibility = 0;
        this.mVisibilityMode = 0;
        this.alpha = 1.0f;
        this.mProgress = NaNf;
    }

    public final void a(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.PropertySet);
        this.mApply = true;
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            if(v2 == x.PropertySet_android_alpha) {
                this.alpha = typedArray0.getFloat(v2, this.alpha);
            }
            else if(v2 == x.PropertySet_android_visibility) {
                int v3 = typedArray0.getInt(v2, this.visibility);
                this.visibility = v3;
                this.visibility = r.f[v3];
            }
            else if(v2 == x.PropertySet_visibilityMode) {
                this.mVisibilityMode = typedArray0.getInt(v2, this.mVisibilityMode);
            }
            else if(v2 == x.PropertySet_motionProgress) {
                this.mProgress = typedArray0.getFloat(v2, this.mProgress);
            }
        }
        typedArray0.recycle();
    }

    public void copyFrom(o o0) {
        this.mApply = o0.mApply;
        this.visibility = o0.visibility;
        this.alpha = o0.alpha;
        this.mProgress = o0.mProgress;
        this.mVisibilityMode = o0.mVisibilityMode;
    }
}

