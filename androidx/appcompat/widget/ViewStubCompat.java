package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import k.j;
import r.j2;

public final class ViewStubCompat extends View {
    public int b;
    public int c;
    public WeakReference d;
    public LayoutInflater e;

    public ViewStubCompat(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ViewStubCompat(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, j.ViewStubCompat, v, 0);
        this.c = typedArray0.getResourceId(j.ViewStubCompat_android_inflatedId, -1);
        this.b = typedArray0.getResourceId(j.ViewStubCompat_android_layout, 0);
        this.setId(typedArray0.getResourceId(j.ViewStubCompat_android_id, -1));
        typedArray0.recycle();
        this.setVisibility(8);
        this.setWillNotDraw(true);
    }

    @Override  // android.view.View
    public final void dispatchDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas0) {
    }

    public int getInflatedId() {
        return this.c;
    }

    public LayoutInflater getLayoutInflater() {
        return this.e;
    }

    public int getLayoutResource() {
        return this.b;
    }

    public View inflate() {
        ViewParent viewParent0 = this.getParent();
        if(!(viewParent0 instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if(this.b == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        View view0 = (this.e == null ? LayoutInflater.from(this.getContext()) : this.e).inflate(this.b, ((ViewGroup)viewParent0), false);
        int v = this.c;
        if(v != -1) {
            view0.setId(v);
        }
        int v1 = ((ViewGroup)viewParent0).indexOfChild(this);
        ((ViewGroup)viewParent0).removeViewInLayout(this);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            ((ViewGroup)viewParent0).addView(view0, v1);
        }
        else {
            ((ViewGroup)viewParent0).addView(view0, v1, viewGroup$LayoutParams0);
        }
        this.d = new WeakReference(view0);
        return view0;
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        this.setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int v) {
        this.c = v;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater0) {
        this.e = layoutInflater0;
    }

    public void setLayoutResource(int v) {
        this.b = v;
    }

    public void setOnInflateListener(j2 j20) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        WeakReference weakReference0 = this.d;
        if(weakReference0 != null) {
            View view0 = (View)weakReference0.get();
            if(view0 == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view0.setVisibility(v);
            return;
        }
        super.setVisibility(v);
        if(v == 0 || v == 4) {
            this.inflate();
        }
    }
}

