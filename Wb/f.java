package wb;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final void getSoftInputWindowFrame(View view0, Rect rect0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(rect0, "outRect");
        if(view0.isAttachedToWindow()) {
            int[] arr_v = new int[2];
            view0.getRootView().getLocationOnScreen(arr_v);
            if(arr_v[0] == 0 && arr_v[1] == 0) {
                Point point0 = new Point();
                view0.getDisplay().getRealSize(point0);
                if(view0.getRootView().getWidth() == point0.x && view0.getRootView().getHeight() == point0.y) {
                    view0.getWindowVisibleDisplayFrame(rect0);
                    rect0.set(0, rect0.bottom, rect0.right, rect0.bottom);
                    return;
                }
            }
        }
        rect0.setEmpty();
    }
}

