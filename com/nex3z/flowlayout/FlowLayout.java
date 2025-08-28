package com.nex3z.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import d7.a;
import java.util.ArrayList;

public class FlowLayout extends ViewGroup {
    public static final int SPACING_ALIGN = 0xFFFEFFFF;
    public static final int SPACING_AUTO = 0xFFFF0000;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;

    public FlowLayout(Context context0) {
        this(context0, null);
    }

    public FlowLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = true;
        this.c = 0;
        this.d = 0;
        this.e = 0xFFFEFFFE;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = false;
        this.i = 0x7FFFFFFF;
        this.j = -1;
        this.k = 0xFFFF0000;
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, a.FlowLayout, 0, 0);
        try {
            this.b = typedArray0.getBoolean(a.FlowLayout_flFlow, true);
            try {
                this.c = typedArray0.getInt(a.FlowLayout_flChildSpacing, 0);
            }
            catch(NumberFormatException unused_ex) {
                this.c = typedArray0.getDimensionPixelSize(a.FlowLayout_flChildSpacing, ((int)TypedValue.applyDimension(1, 0.0f, this.getResources().getDisplayMetrics())));
            }
            try {
                this.d = typedArray0.getInt(a.FlowLayout_flMinChildSpacing, 0);
            }
            catch(NumberFormatException unused_ex) {
                this.d = typedArray0.getDimensionPixelSize(a.FlowLayout_flMinChildSpacing, ((int)TypedValue.applyDimension(1, 0.0f, this.getResources().getDisplayMetrics())));
            }
            try {
                this.e = typedArray0.getInt(a.FlowLayout_flChildSpacingForLastRow, 0xFFFEFFFE);
            }
            catch(NumberFormatException unused_ex) {
                this.e = typedArray0.getDimensionPixelSize(a.FlowLayout_flChildSpacingForLastRow, ((int)TypedValue.applyDimension(1, 0.0f, this.getResources().getDisplayMetrics())));
            }
            try {
                this.f = (float)typedArray0.getInt(a.FlowLayout_flRowSpacing, 0);
            }
            catch(NumberFormatException unused_ex) {
                this.f = typedArray0.getDimension(a.FlowLayout_flRowSpacing, TypedValue.applyDimension(1, 0.0f, this.getResources().getDisplayMetrics()));
            }
            this.i = typedArray0.getInt(a.FlowLayout_flMaxRows, 0x7FFFFFFF);
            this.h = typedArray0.getBoolean(a.FlowLayout_flRtl, false);
            this.j = typedArray0.getInt(a.FlowLayout_android_gravity, -1);
            this.k = typedArray0.getInt(a.FlowLayout_flRowVerticalGravity, 0xFFFF0000);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
    }

    public final int a(int v, int v1, int v2, int v3) {
        if(this.c != 0xFFFF0000) {
            ArrayList arrayList0 = this.o;
            if(v3 < arrayList0.size() && (v3 < this.p.size() && ((int)(((Integer)this.p.get(v3)))) > 0)) {
                switch(v) {
                    case 1: {
                        return (v1 - v2 - ((int)(((Integer)arrayList0.get(v3))))) / 2;
                    }
                    case 5: {
                        return v1 - v2 - ((int)(((Integer)arrayList0.get(v3))));
                    }
                    default: {
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    public static float b(int v, int v1, int v2, int v3) {
        if(v == 0xFFFF0000) {
            return v3 <= 1 ? 0.0f : ((float)((v1 - v2) / (v3 - 1)));
        }
        return (float)v;
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new ViewGroup.MarginLayoutParams(this.getContext(), attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new ViewGroup.MarginLayoutParams(viewGroup$LayoutParams0);
    }

    public int getChildSpacing() {
        return this.c;
    }

    public int getChildSpacingForLastRow() {
        return this.e;
    }

    public int getMaxRows() {
        return this.i;
    }

    public int getMinChildSpacing() {
        return this.d;
    }

    public float getRowSpacing() {
        return this.f;
    }

    public int getRowsCount() {
        return this.p.size();
    }

    public boolean isFlow() {
        return this.b;
    }

    public boolean isRtl() {
        return this.h;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v35;
        int v34;
        int v32;
        int v28;
        int v27;
        int v26;
        int v25;
        int v24;
        int v23;
        int v21;
        int v4 = this.getPaddingLeft();
        int v5 = this.getPaddingRight();
        int v6 = this.getPaddingTop();
        int v7 = this.getPaddingBottom();
        int v8 = this.h ? this.getWidth() - v5 : v4;
        int v9 = this.j & 7;
        switch(this.j & 0x70) {
            case 16: {
                v6 += (v3 - v1 - v6 - v7 - this.l) / 2;
                break;
            }
            case 80: {
                v6 += v3 - v1 - v6 - v7 - this.l;
            }
        }
        int v10 = v4 + v5;
        int v11 = v2 - v;
        int v12 = this.a(v9, v11, v10, 0) + v8;
        int v13 = this.k & 0x70;
        ArrayList arrayList0 = this.p;
        int v14 = arrayList0.size();
        int v15 = 0;
        int v16 = 0;
        while(v15 < Math.min(v14, this.i)) {
            int v17 = (int)(((Integer)arrayList0.get(v15)));
            int v18 = (int)(((Integer)this.n.get(v15)));
            float f = (float)(((Float)this.m.get(v15)));
            int v19 = 0;
            while(v19 < v17 && v16 < this.getChildCount()) {
                View view0 = this.getChildAt(v16);
                if(view0.getVisibility() == 8) {
                    ++v16;
                }
                else {
                    ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                    if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
                        int v20 = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin;
                        v21 = v19 + 1;
                        int v22 = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin;
                        v23 = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin;
                        v24 = v10;
                        v25 = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin;
                        v26 = v22;
                        v27 = v14;
                        v28 = v20;
                    }
                    else {
                        v21 = v19 + 1;
                        v24 = v10;
                        v27 = v14;
                        v23 = 0;
                        v26 = 0;
                        v25 = 0;
                        v28 = 0;
                    }
                    int v29 = view0.getMeasuredWidth();
                    int v30 = view0.getMeasuredHeight();
                    int v31 = v6 + v23;
                    if(v13 == 80) {
                        v32 = v6 + v18 - v25 - v30;
                    }
                    else {
                        if(v13 == 16) {
                            v31 = (v18 - v23 - v25 - v30) / 2 + v31;
                        }
                        v32 = v31;
                    }
                    int v33 = v32 + v30;
                    if(this.h) {
                        v34 = v13;
                        view0.layout(v12 - v26 - v29, v32, v12 - v26, v33);
                        v35 = (int)(((float)v12) - (((float)v29) + f + ((float)v28) + ((float)v26)));
                    }
                    else {
                        v34 = v13;
                        view0.layout(v12 + v28, v32, v12 + v28 + v29, v33);
                        v35 = (int)(((float)v29) + f + ((float)v28) + ((float)v26) + ((float)v12));
                    }
                    v12 = v35;
                    ++v16;
                    v19 = v21;
                    v14 = v27;
                    v10 = v24;
                    v13 = v34;
                }
            }
            int v36 = this.h ? this.getWidth() - v5 : v4;
            ++v15;
            v12 = this.a(v9, v11, v10, v15) + v36;
            v6 = (int)(((float)v18) + this.g + ((float)v6));
        }
        while(v16 < this.getChildCount()) {
            View view1 = this.getChildAt(v16);
            if(view1.getVisibility() != 8) {
                view1.layout(0, 0, 0, 0);
            }
            ++v16;
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v34;
        int v28;
        int v27;
        int v24;
        int v23;
        int v22;
        int v21;
        int v18;
        int v17;
        View view1;
        int v16;
        super.onMeasure(v, v1);
        int v2 = View.MeasureSpec.getSize(v);
        int v3 = View.MeasureSpec.getMode(v);
        int v4 = View.MeasureSpec.getSize(v1);
        int v5 = View.MeasureSpec.getMode(v1);
        ArrayList arrayList0 = this.m;
        arrayList0.clear();
        ArrayList arrayList1 = this.n;
        arrayList1.clear();
        ArrayList arrayList2 = this.o;
        arrayList2.clear();
        ArrayList arrayList3 = this.p;
        arrayList3.clear();
        int v6 = this.getChildCount();
        int v7 = v2 - this.getPaddingLeft() - this.getPaddingRight();
        boolean z = v3 != 0 && this.b;
        int v8 = this.c != 0xFFFF0000 || v3 != 0 ? this.c : 0;
        float f = v8 == 0xFFFF0000 ? ((float)this.d) : ((float)v8);
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        int v12 = 0;
        int v13 = 0;
        int v14 = 0;
        int v15 = 0;
        while(v9 < v6) {
            View view0 = this.getChildAt(v9);
            if(view0.getVisibility() == 8) {
                v16 = v2;
            }
            else {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
                    view1 = view0;
                    v16 = v2;
                    this.measureChildWithMargins(view0, v, 0, v1, v12);
                    v17 = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin;
                    v18 = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin;
                }
                else {
                    v16 = v2;
                    view1 = view0;
                    this.measureChild(view1, v, v1);
                    v17 = 0;
                    v18 = 0;
                }
                int v19 = view1.getMeasuredWidth() + v17;
                int v20 = view1.getMeasuredHeight() + v18;
                if(z) {
                    v21 = v14;
                    if(v21 + v19 > v7) {
                        arrayList0.add(FlowLayout.b(v8, v7, v10, v11));
                        arrayList3.add(v11);
                        arrayList1.add(v13);
                        arrayList2.add(((int)(v21 - ((int)f))));
                        if(arrayList0.size() <= this.i) {
                            v12 += v13;
                        }
                        v15 = Math.max(v15, v21);
                        v14 = v19 + ((int)f);
                        v13 = v20;
                        v10 = v19;
                        v11 = 1;
                        goto label_72;
                    }
                    else {
                        v22 = v10;
                        v23 = v11;
                        v24 = v13;
                        goto label_68;
                    }
                    goto label_64;
                }
                else {
                label_64:
                    v22 = v10;
                    v23 = v11;
                    v24 = v13;
                    v21 = v14;
                }
            label_68:
                v13 = Math.max(v24, v20);
                v14 = (int)(((float)v19) + f + ((float)v21));
                v11 = v23 + 1;
                v10 = v19 + v22;
            }
        label_72:
            ++v9;
            v2 = v16;
        }
        int v25 = this.e;
        if(v25 != 0xFFFEFFFF) {
            if(v25 == 0xFFFEFFFE) {
                arrayList0.add(FlowLayout.b(v8, v7, v10, v11));
            }
            else {
                arrayList0.add(FlowLayout.b(v25, v7, v10, v11));
            }
        }
        else if(arrayList0.size() >= 1) {
            arrayList0.add(arrayList0.get(arrayList0.size() - 1));
        }
        else {
            arrayList0.add(FlowLayout.b(v8, v7, v10, v11));
        }
        arrayList3.add(v11);
        arrayList1.add(v13);
        arrayList2.add(((int)(v14 - ((int)f))));
        if(arrayList0.size() <= this.i) {
            v12 += v13;
        }
        int v26 = Math.max(v15, v14);
        if(v8 == 0xFFFF0000) {
            v27 = v2;
            v28 = v27;
        }
        else if(v3 == 0) {
            int v29 = this.getPaddingLeft();
            v27 = this.getPaddingRight() + (v29 + v26);
            v28 = v2;
        }
        else {
            int v30 = this.getPaddingLeft();
            v28 = v2;
            v27 = Math.min(this.getPaddingRight() + (v30 + v26), v28);
        }
        int v31 = this.getPaddingTop();
        int v32 = this.getPaddingBottom() + v31 + v12;
        int v33 = Math.min(arrayList0.size(), this.i);
        float f1 = Float.compare(this.f, -65536.0f) != 0 || v5 != 0 ? this.f : 0.0f;
        if(f1 == -65536.0f) {
            this.g = v33 > 1 ? ((float)((v4 - v32) / (v33 - 1))) : 0.0f;
            v32 = v4;
            v34 = v32;
        }
        else {
            this.g = f1;
            if(v33 > 1) {
                int v35 = (int)(f1 * ((float)(v33 - 1)) + ((float)v32));
                if(v5 == 0) {
                    v32 = v35;
                    v34 = v4;
                }
                else {
                    v34 = v4;
                    v32 = Math.min(v35, v34);
                }
            }
            else {
                v34 = v4;
            }
        }
        this.l = v32;
        this.setMeasuredDimension((v3 == 0x40000000 ? v28 : v27), (v5 == 0x40000000 ? v34 : v32));
    }

    public void setChildSpacing(int v) {
        this.c = v;
        this.requestLayout();
    }

    public void setChildSpacingForLastRow(int v) {
        this.e = v;
        this.requestLayout();
    }

    public void setFlow(boolean z) {
        this.b = z;
        this.requestLayout();
    }

    public void setGravity(int v) {
        if(this.j != v) {
            this.j = v;
            this.requestLayout();
        }
    }

    public void setMaxRows(int v) {
        this.i = v;
        this.requestLayout();
    }

    public void setMinChildSpacing(int v) {
        this.d = v;
        this.requestLayout();
    }

    public void setRowSpacing(float f) {
        this.f = f;
        this.requestLayout();
    }

    public void setRowVerticalGravity(int v) {
        if(this.k != v) {
            this.k = v;
            this.requestLayout();
        }
    }

    public void setRtl(boolean z) {
        this.h = z;
        this.requestLayout();
    }
}

