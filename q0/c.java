package q0;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.BaseSavedState;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.K1;

public abstract class c {
    public c() {
        super();
    }

    public c(Context context0, AttributeSet attributeSet0) {
        super();
    }

    public boolean blocksInteractionBelow(CoordinatorLayout coordinatorLayout0, View view0) {
        return false;
    }

    public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0) {
        return false;
    }

    public int getScrimColor(CoordinatorLayout coordinatorLayout0, View view0) [...] // Inlined contents

    public float getScrimOpacity(CoordinatorLayout coordinatorLayout0, View view0) [...] // Inlined contents

    public static Object getTag(View view0) {
        return ((f)view0.getLayoutParams()).m;
    }

    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        return false;
    }

    public K1 onApplyWindowInsets(CoordinatorLayout coordinatorLayout0, View view0, K1 k10) [...] // Inlined contents

    public void onAttachedToLayoutParams(f f0) {
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        return false;
    }

    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
    }

    public void onDetachedFromLayoutParams() {
    }

    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        return false;
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        return false;
    }

    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        return false;
    }

    public boolean onNestedFling(CoordinatorLayout coordinatorLayout0, View view0, View view1, float f, float f1, boolean z) [...] // Inlined contents

    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout0, View view0, View view1, float f, float f1) {
        return false;
    }

    @Deprecated
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v) {
    }

    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
    }

    @Deprecated
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3) {
    }

    @Deprecated
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4) {
    }

    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        arr_v[0] += v2;
        arr_v[1] += v3;
    }

    @Deprecated
    public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v) {
    }

    public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
    }

    public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0, boolean z) {
        return false;
    }

    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
    }

    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
        return View.BaseSavedState.EMPTY_STATE;
    }

    @Deprecated
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v) [...] // Inlined contents

    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        return false;
    }

    @Deprecated
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
    }

    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
    }

    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        return false;
    }

    public static void setTag(View view0, Object object0) {
        ((f)view0.getLayoutParams()).m = object0;
    }
}

