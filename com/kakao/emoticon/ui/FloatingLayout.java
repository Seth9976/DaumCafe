package com.kakao.emoticon.ui;

import B6.j;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout.LayoutParams;

public class FloatingLayout extends ViewGroup {
    public final int b;
    public int c;
    public int d;
    public boolean e;

    public FloatingLayout(Context context0) {
        super(context0);
        this.b = 0x800033;
    }

    public FloatingLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0x800033;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, j.FloatingLayout);
        this.b = typedArray0.getInt(j.FloatingLayout_android_gravity, 0x800033);
        typedArray0.recycle();
    }

    public FloatingLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = 0x800033;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, j.FloatingLayout, v, 0);
        this.b = typedArray0.getInt(j.FloatingLayout_android_gravity, 0x800033);
        typedArray0.recycle();
    }

    public final void a(int v, int v1, int v2) {
        int v14;
        int v9;
        int v3 = 0;
        int v4 = v;
        int v5 = 0;
        int v6 = 0;
        while(v4 < v1) {
            View view0 = this.getChildAt(v4);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            v5 += view0.getMeasuredWidth() + frameLayout$LayoutParams0.leftMargin + frameLayout$LayoutParams0.rightMargin;
            v6 = Math.max(view0.getMeasuredHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin, v6);
            ++v4;
        }
        int v7 = this.b;
        int v8 = 2;
        switch(v7 & 7) {
            case 1: {
                v9 = this.getPaddingLeft() + (this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight() - v5) / 2;
                break;
            }
            case 3: {
                v9 = this.getPaddingLeft();
                break;
            }
            default: {
                switch(v7 & 7) {
                    case 5: {
                        v9 = this.getMeasuredWidth() - this.getPaddingRight() - v5;
                        break;
                    }
                    case 7: {
                        v9 = this.getPaddingLeft();
                        break;
                    }
                    default: {
                        v9 = this.getPaddingLeft();
                    }
                }
            }
        }
        if((v7 & 7) == 7) {
            int v10 = v1 - v;
            if(v10 > 1) {
                int v11 = this.getMeasuredWidth();
                int v12 = this.getPaddingLeft();
                int v13 = this.getPaddingRight();
                if(!this.e) {
                    v8 = 0;
                }
                v14 = (v11 - v12 - v13 - v5) / (v10 - 1 + v8);
            }
            else {
                v14 = 0;
            }
        }
        else {
            v14 = 0;
        }
        if(this.e) {
            v3 = v14;
        }
        while(v < v1) {
            View view1 = this.getChildAt(v);
            FrameLayout.LayoutParams frameLayout$LayoutParams1 = (FrameLayout.LayoutParams)view1.getLayoutParams();
            int v15 = v9 + v3 + frameLayout$LayoutParams1.leftMargin;
            view1.layout(v15, v2, view1.getMeasuredWidth() + v15, view1.getMeasuredHeight() + v2);
            v3 += view1.getMeasuredWidth() + frameLayout$LayoutParams1.leftMargin + frameLayout$LayoutParams1.rightMargin + v14;
            ++v;
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof FrameLayout.LayoutParams;
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new FrameLayout.LayoutParams(viewGroup$LayoutParams0);
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new FrameLayout.LayoutParams(this.getContext(), attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v12;
        int v11;
        int v4 = this.getPaddingLeft();
        int v5 = this.getPaddingRight();
        int v6 = this.getPaddingTop();
        int v7 = this.getPaddingBottom();
        int v8 = this.getMeasuredWidth();
        int v9 = this.getMeasuredHeight() - v6 - v7;
        int v10 = this.b;
        switch(v10 & 0x70) {
            case 16: {
                v11 = (v9 - this.d) / 2;
                break;
            }
            case 80: {
                v11 = this.getMeasuredHeight() - v7 - this.d;
                break;
            }
            default: {
                v11 = 0;
            }
        }
        if((v10 & 0x70) == 0x70) {
            v11 = (v9 - this.d) / (this.c + 1);
            v12 = v11;
        }
        else {
            v12 = 0;
        }
        int v13 = this.getChildCount();
        int v15 = 0;
        int v16 = 0;
        for(int v14 = 0; v14 < v13; ++v14) {
            View view0 = this.getChildAt(v14);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v17 = view0.getMeasuredWidth() + frameLayout$LayoutParams0.leftMargin + frameLayout$LayoutParams0.rightMargin;
            if(v16 + v17 > v8 - v4 - v5) {
                this.a(v15, v14, v11);
                v11 = view0.getMeasuredHeight() + v12 + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin + v11;
                v16 = 0;
                v15 = v14;
            }
            v16 += v17;
        }
        this.a(v15, v13, v11);
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getSize(v) - this.getPaddingLeft() - this.getPaddingRight();
        int v3 = View.MeasureSpec.getSize(v1);
        int v4 = this.getPaddingTop();
        int v5 = this.getPaddingBottom();
        int v6 = 1;
        int v8 = 0;
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        for(int v7 = 0; v7 < this.getChildCount(); ++v7) {
            View view0 = this.getChildAt(v7);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            this.measureChildWithMargins(view0, View.MeasureSpec.makeMeasureSpec(v2, 0x80000000), 0, View.MeasureSpec.makeMeasureSpec(v3 - v4 - v5, 0x80000000), v8);
            int v12 = view0.getMeasuredWidth() + ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).leftMargin + ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).rightMargin;
            if(v11 + v12 > v2) {
                v8 += v9;
                ++v6;
                v9 = 0;
                v11 = 0;
            }
            v11 += v12;
            v10 = Math.max(v11, v10);
            v9 = Math.max(view0.getMeasuredHeight() + ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).topMargin + ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).bottomMargin, v9);
        }
        int v13 = v8 + v9;
        this.c = v6;
        this.d = v13;
        int v14 = this.getSuggestedMinimumWidth();
        int v15 = this.getPaddingLeft();
        int v16 = Math.max(v14, this.getPaddingRight() + (v15 + v10));
        int v17 = this.getSuggestedMinimumHeight();
        int v18 = this.getPaddingTop();
        int v19 = Math.max(v17, this.getPaddingBottom() + (v18 + v13));
        if(View.MeasureSpec.getMode(v) == 0x40000000) {
            v16 = View.MeasureSpec.getSize(v);
        }
        if(View.MeasureSpec.getMode(v1) == 0x40000000) {
            v19 = View.MeasureSpec.getSize(v1);
        }
        this.setMeasuredDimension(v16, v19);
    }

    public void setJustify(boolean z) {
        this.e = z;
    }
}

