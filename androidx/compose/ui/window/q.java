package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;

public interface q {
    void getWindowVisibleDisplayFrame(View arg1, Rect arg2);

    void setGestureExclusionRects(View arg1, int arg2, int arg3);

    void updateViewLayout(WindowManager arg1, View arg2, ViewGroup.LayoutParams arg3);
}

