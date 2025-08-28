package androidx.recyclerview.widget;

import android.view.MotionEvent;

public interface j1 {
    boolean onInterceptTouchEvent(RecyclerView arg1, MotionEvent arg2);

    void onRequestDisallowInterceptTouchEvent(boolean arg1);

    void onTouchEvent(RecyclerView arg1, MotionEvent arg2);
}

