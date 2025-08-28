package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

public class Guideline extends View {
    public boolean b;

    public Guideline(Context context0) {
        super(context0);
        this.b = true;
        super.setVisibility(8);
    }

    public Guideline(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = true;
        super.setVisibility(8);
    }

    public Guideline(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = true;
        super.setVisibility(8);
    }

    public Guideline(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v);
        this.b = true;
        super.setVisibility(8);
    }

    @Override  // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        this.setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.b = z;
    }

    public void setGuidelineBegin(int v) {
        e e0 = (e)this.getLayoutParams();
        if(this.b && e0.guideBegin == v) {
            return;
        }
        e0.guideBegin = v;
        this.setLayoutParams(e0);
    }

    public void setGuidelineEnd(int v) {
        e e0 = (e)this.getLayoutParams();
        if(this.b && e0.guideEnd == v) {
            return;
        }
        e0.guideEnd = v;
        this.setLayoutParams(e0);
    }

    public void setGuidelinePercent(float f) {
        e e0 = (e)this.getLayoutParams();
        if(this.b && e0.guidePercent == f) {
            return;
        }
        e0.guidePercent = f;
        this.setLayoutParams(e0);
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

