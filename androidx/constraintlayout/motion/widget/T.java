package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import androidx.constraintlayout.widget.x;
import java.util.HashMap;

public final class t extends b implements u {
    public boolean j;
    public boolean k;
    public float l;
    public View[] m;

    public t(Context context0) {
        super(context0);
        this.j = false;
        this.k = false;
    }

    public t(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.j = false;
        this.k = false;
        this.i(attributeSet0);
    }

    public t(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.j = false;
        this.k = false;
        this.i(attributeSet0);
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public float getProgress() {
        return this.l;
    }

    @Override  // androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet0) {
        super.i(attributeSet0);
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, x.MotionHelper);
            int v = typedArray0.getIndexCount();
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = typedArray0.getIndex(v1);
                if(v2 == x.MotionHelper_onShow) {
                    this.j = typedArray0.getBoolean(v2, this.j);
                }
                else if(v2 == x.MotionHelper_onHide) {
                    this.k = typedArray0.getBoolean(v2, this.k);
                }
            }
            typedArray0.recycle();
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public boolean isDecorator() {
        return false;
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public boolean isUseOnHide() {
        return this.k;
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public boolean isUsedOnShow() {
        return this.j;
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onFinishedMotionScene(H h0) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onPostDraw(Canvas canvas0) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onPreDraw(Canvas canvas0) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onPreSetup(H h0, HashMap hashMap0) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onTransitionChange(H h0, int v, int v1, float f) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onTransitionCompleted(H h0, int v) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onTransitionStarted(H h0, int v, int v1) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void onTransitionTrigger(H h0, int v, boolean z, float f) {
    }

    @Override  // androidx.constraintlayout.motion.widget.u
    public void setProgress(float f) {
        this.l = f;
        int v = 0;
        if(this.c > 0) {
            ConstraintLayout constraintLayout0 = (ConstraintLayout)this.getParent();
            if(this.h == null || this.h.length != this.c) {
                this.h = new View[this.c];
            }
            for(int v1 = 0; v1 < this.c; ++v1) {
                View[] arr_view = this.h;
                arr_view[v1] = constraintLayout0.getViewById(this.b[v1]);
            }
            this.m = this.h;
            while(v < this.c) {
                this.setProgress(this.m[v], f);
                ++v;
            }
            return;
        }
        ViewGroup viewGroup0 = (ViewGroup)this.getParent();
        int v2 = viewGroup0.getChildCount();
        while(v < v2) {
            boolean z = viewGroup0.getChildAt(v) instanceof t;
            ++v;
        }
    }

    public void setProgress(View view0, float f) {
    }
}

