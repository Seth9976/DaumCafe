package com.daimajia.swipe;

import O0.l;
import android.graphics.Rect;
import android.view.View;
import java.util.Iterator;

public final class a extends l {
    public boolean a;
    public final SwipeLayout b;

    public a(SwipeLayout swipeLayout0) {
        this.b = swipeLayout0;
        super();
        this.a = true;
    }

    @Override  // O0.l
    public int clampViewPositionHorizontal(View view0, int v, int v1) {
        SwipeLayout swipeLayout0 = this.b;
        if(view0 == swipeLayout0.getSurfaceView()) {
            switch(b.a[swipeLayout0.c.ordinal()]) {
                case 1: 
                case 2: {
                    return swipeLayout0.getPaddingLeft();
                }
                case 3: {
                    if(v < swipeLayout0.getPaddingLeft()) {
                        return swipeLayout0.getPaddingLeft();
                    }
                    return v <= swipeLayout0.getPaddingLeft() + swipeLayout0.e ? v : swipeLayout0.getPaddingLeft() + swipeLayout0.e;
                }
                case 4: {
                    if(v > swipeLayout0.getPaddingLeft()) {
                        return swipeLayout0.getPaddingLeft();
                    }
                    return v >= swipeLayout0.getPaddingLeft() - swipeLayout0.e ? v : swipeLayout0.getPaddingLeft() - swipeLayout0.e;
                }
                default: {
                    return v;
                }
            }
        }
        if(swipeLayout0.getCurrentBottomView() == view0) {
            switch(b.a[swipeLayout0.c.ordinal()]) {
                case 1: 
                case 2: {
                    return swipeLayout0.getPaddingLeft();
                }
                case 3: {
                    return swipeLayout0.g != ShowMode.PullOut || v <= swipeLayout0.getPaddingLeft() ? v : swipeLayout0.getPaddingLeft();
                }
                case 4: {
                    return swipeLayout0.g != ShowMode.PullOut || v >= swipeLayout0.getMeasuredWidth() - swipeLayout0.e ? v : swipeLayout0.getMeasuredWidth() - swipeLayout0.e;
                }
                default: {
                    return v;
                }
            }
        }
        return v;
    }

    @Override  // O0.l
    public int clampViewPositionVertical(View view0, int v, int v1) {
        SwipeLayout swipeLayout0 = this.b;
        if(view0 == swipeLayout0.getSurfaceView()) {
            switch(b.a[swipeLayout0.c.ordinal()]) {
                case 1: {
                    if(v < swipeLayout0.getPaddingTop()) {
                        return swipeLayout0.getPaddingTop();
                    }
                    return v <= swipeLayout0.getPaddingTop() + swipeLayout0.e ? v : swipeLayout0.getPaddingTop() + swipeLayout0.e;
                }
                case 2: {
                    if(v < swipeLayout0.getPaddingTop() - swipeLayout0.e) {
                        return swipeLayout0.getPaddingTop() - swipeLayout0.e;
                    }
                    return v <= swipeLayout0.getPaddingTop() ? v : swipeLayout0.getPaddingTop();
                }
                case 3: 
                case 4: {
                    return swipeLayout0.getPaddingTop();
                }
                default: {
                    return v;
                }
            }
        }
        View view1 = swipeLayout0.getSurfaceView();
        int v2 = view1 == null ? 0 : view1.getTop();
        switch(b.a[swipeLayout0.c.ordinal()]) {
            case 1: {
                if(swipeLayout0.g == ShowMode.PullOut) {
                    return v <= swipeLayout0.getPaddingTop() ? v : swipeLayout0.getPaddingTop();
                }
                int v3 = v2 + v1;
                if(v3 < swipeLayout0.getPaddingTop()) {
                    return swipeLayout0.getPaddingTop();
                }
                return v3 <= swipeLayout0.getPaddingTop() + swipeLayout0.e ? v : swipeLayout0.getPaddingTop() + swipeLayout0.e;
            }
            case 2: {
                if(swipeLayout0.g == ShowMode.PullOut) {
                    return v >= swipeLayout0.getMeasuredHeight() - swipeLayout0.e ? v : swipeLayout0.getMeasuredHeight() - swipeLayout0.e;
                }
                int v4 = v2 + v1;
                if(v4 >= swipeLayout0.getPaddingTop()) {
                    return swipeLayout0.getPaddingTop();
                }
                return v4 > swipeLayout0.getPaddingTop() - swipeLayout0.e ? v : swipeLayout0.getPaddingTop() - swipeLayout0.e;
            }
            case 3: 
            case 4: {
                return swipeLayout0.getPaddingTop();
            }
            default: {
                return v;
            }
        }
    }

    @Override  // O0.l
    public int getViewHorizontalDragRange(View view0) {
        return this.b.e;
    }

    @Override  // O0.l
    public int getViewVerticalDragRange(View view0) {
        return this.b.e;
    }

    @Override  // O0.l
    public void onViewPositionChanged(View view0, int v, int v1, int v2, int v3) {
        int v11;
        int v10;
        SwipeLayout swipeLayout0 = this.b;
        View view1 = swipeLayout0.getSurfaceView();
        if(view1 == null) {
            return;
        }
        View view2 = swipeLayout0.getCurrentBottomView();
        int v4 = view1.getLeft();
        int v5 = view1.getRight();
        int v6 = view1.getTop();
        int v7 = view1.getBottom();
        if(view0 != view1) {
            if(swipeLayout0.getBottomViews().contains(view0)) {
                if(swipeLayout0.g == ShowMode.PullOut) {
                    view1.offsetLeftAndRight(v2);
                    view1.offsetTopAndBottom(v3);
                }
                else {
                    DragEdge swipeLayout$DragEdge0 = swipeLayout0.c;
                    int v8 = swipeLayout0.getPaddingLeft();
                    int v9 = swipeLayout0.getPaddingTop();
                    DragEdge swipeLayout$DragEdge1 = DragEdge.Right;
                    if(swipeLayout$DragEdge0 == swipeLayout$DragEdge1) {
                        v8 = swipeLayout0.getMeasuredWidth() - swipeLayout0.e;
                    }
                    else if(swipeLayout$DragEdge0 == DragEdge.Bottom) {
                        v9 = swipeLayout0.getMeasuredHeight() - swipeLayout0.e;
                    }
                    DragEdge swipeLayout$DragEdge2 = DragEdge.Left;
                    if(swipeLayout$DragEdge0 == swipeLayout$DragEdge2 || swipeLayout$DragEdge0 == swipeLayout$DragEdge1) {
                        v10 = swipeLayout0.e + v8;
                        v11 = swipeLayout0.getMeasuredHeight() + v9;
                    }
                    else {
                        v10 = swipeLayout0.getMeasuredWidth() + v8;
                        v11 = swipeLayout0.e + v9;
                    }
                    Rect rect0 = new Rect(v8, v9, v10, v11);
                    if(view2 != null) {
                        view2.layout(rect0.left, rect0.top, rect0.right, rect0.bottom);
                    }
                    int v12 = view1.getLeft() + v2;
                    int v13 = view1.getTop() + v3;
                    if(swipeLayout0.c == swipeLayout$DragEdge2 && v12 < swipeLayout0.getPaddingLeft()) {
                        v12 = swipeLayout0.getPaddingLeft();
                    }
                    else if(swipeLayout0.c == swipeLayout$DragEdge1 && v12 > swipeLayout0.getPaddingLeft()) {
                        v12 = swipeLayout0.getPaddingLeft();
                    }
                    else if(swipeLayout0.c == DragEdge.Top && v13 < swipeLayout0.getPaddingTop()) {
                        v13 = swipeLayout0.getPaddingTop();
                    }
                    else if(swipeLayout0.c == DragEdge.Bottom && v13 > swipeLayout0.getPaddingTop()) {
                        v13 = swipeLayout0.getPaddingTop();
                    }
                    view1.layout(v12, v13, swipeLayout0.getMeasuredWidth() + v12, swipeLayout0.getMeasuredHeight() + v13);
                }
            }
        }
        else if(swipeLayout0.g == ShowMode.PullOut && view2 != null) {
            if(swipeLayout0.c == DragEdge.Left || swipeLayout0.c == DragEdge.Right) {
                view2.offsetLeftAndRight(v2);
            }
            else {
                view2.offsetTopAndBottom(v3);
            }
        }
        swipeLayout0.d(v4, v6, v5, v7);
        swipeLayout0.e(v2, v3);
        swipeLayout0.invalidate();
    }

    @Override  // O0.l
    public void onViewReleased(View view0, float f, float f1) {
        super.onViewReleased(view0, f, f1);
        SwipeLayout swipeLayout0 = this.b;
        Iterator iterator0 = swipeLayout0.i.iterator();
        if(!iterator0.hasNext()) {
            boolean z = this.a;
            float f2 = swipeLayout0.d.getMinVelocity();
            View view1 = swipeLayout0.getSurfaceView();
            DragEdge swipeLayout$DragEdge0 = swipeLayout0.c;
            if(swipeLayout$DragEdge0 != null && view1 != null) {
                if(swipeLayout$DragEdge0 != DragEdge.Left) {
                    if(swipeLayout$DragEdge0 != DragEdge.Right) {
                        if(swipeLayout$DragEdge0 != DragEdge.Top) {
                            if(swipeLayout$DragEdge0 == DragEdge.Bottom) {
                                if(f1 > f2) {
                                    swipeLayout0.close();
                                }
                                else if(f1 < -f2) {
                                    swipeLayout0.open();
                                }
                                else if(((float)(-swipeLayout0.getSurfaceView().getTop())) * 1.0f / ((float)swipeLayout0.e) > (z ? 0.25f : 0.75f)) {
                                    swipeLayout0.open();
                                }
                                else {
                                    swipeLayout0.close();
                                }
                            }
                        }
                        else if(f1 > f2) {
                            swipeLayout0.open();
                        }
                        else if(f1 < -f2) {
                            swipeLayout0.close();
                        }
                        else if(((float)swipeLayout0.getSurfaceView().getTop()) * 1.0f / ((float)swipeLayout0.e) > (z ? 0.25f : 0.75f)) {
                            swipeLayout0.open();
                        }
                        else {
                            swipeLayout0.close();
                        }
                    }
                    else if(f > f2) {
                        swipeLayout0.close();
                    }
                    else if(f < -f2) {
                        swipeLayout0.open();
                    }
                    else if(((float)(-swipeLayout0.getSurfaceView().getLeft())) * 1.0f / ((float)swipeLayout0.e) > (z ? 0.25f : 0.75f)) {
                        swipeLayout0.open();
                    }
                    else {
                        swipeLayout0.close();
                    }
                }
                else if(f > f2) {
                    swipeLayout0.open();
                }
                else if(f < -f2) {
                    swipeLayout0.close();
                }
                else if(((float)swipeLayout0.getSurfaceView().getLeft()) * 1.0f / ((float)swipeLayout0.e) > (z ? 0.25f : 0.75f)) {
                    swipeLayout0.open();
                }
                else {
                    swipeLayout0.close();
                }
            }
            swipeLayout0.invalidate();
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // O0.l
    public boolean tryCaptureView(View view0, int v) {
        SwipeLayout swipeLayout0 = this.b;
        boolean z = true;
        boolean z1 = view0 == swipeLayout0.getSurfaceView() || swipeLayout0.getBottomViews().contains(view0);
        if(z1) {
            if(swipeLayout0.getOpenStatus() != Status.Close) {
                z = false;
            }
            this.a = z;
        }
        return z1;
    }
}

