package androidx.compose.ui.platform;

import W.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.HashMap;

public final class o0 extends ViewGroup {
    public static final int $stable = 8;
    public final HashMap b;
    public final HashMap c;

    public o0(Context context0) {
        super(context0);
        this.setClipChildren(false);
        this.b = new HashMap();
        this.c = new HashMap();
    }

    @Override  // android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        return true;
    }

    public final void drawView(AndroidViewHolder androidViewHolder0, Canvas canvas0) {
        androidViewHolder0.draw(canvas0);
    }

    public final HashMap getHolderToLayoutNode() {
        return this.b;
    }

    public final HashMap getLayoutNodeToHolder() {
        return this.c;
    }

    @Override  // android.view.ViewGroup
    public ViewParent invalidateChildInParent(int[] arr_v, Rect rect0) {
        return null;
    }

    public Void invalidateChildInParent(int[] arr_v, Rect rect0) [...] // Inlined contents

    @Override  // android.view.ViewGroup
    @SuppressLint({"MissingSuperCall"})
    public void onDescendantInvalidated(View view0, View view1) {
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        for(Object object0: this.b.keySet()) {
            ((AndroidViewHolder)object0).layout(((AndroidViewHolder)object0).getLeft(), ((AndroidViewHolder)object0).getTop(), ((AndroidViewHolder)object0).getRight(), ((AndroidViewHolder)object0).getBottom());
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        if(View.MeasureSpec.getMode(v) != 0x40000000) {
            a.throwIllegalArgumentException("widthMeasureSpec should be EXACTLY");
        }
        if(View.MeasureSpec.getMode(v1) != 0x40000000) {
            a.throwIllegalArgumentException("heightMeasureSpec should be EXACTLY");
        }
        this.setMeasuredDimension(View.MeasureSpec.getSize(v), View.MeasureSpec.getSize(v1));
        for(Object object0: this.b.keySet()) {
            ((AndroidViewHolder)object0).remeasure();
        }
    }

    @Override  // android.view.View, android.view.ViewParent
    @SuppressLint({"MissingSuperCall"})
    public void requestLayout() {
        this.cleanupLayoutState(this);
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            LayoutNode layoutNode0 = (LayoutNode)this.b.get(view0);
            if(view0.isLayoutRequested() && layoutNode0 != null) {
                LayoutNode.requestRemeasure$ui_release$default(layoutNode0, false, false, false, 7, null);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}

