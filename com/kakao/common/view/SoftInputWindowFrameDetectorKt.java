package com.kakao.common.view;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u001A\u001B\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001A\u0013\u0010\u0007\u001A\u00020\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/view/View;", "Landroid/graphics/Rect;", "outRect", "Lkotlin/L;", "getSoftInputWindowFrame", "(Landroid/view/View;Landroid/graphics/Rect;)V", "", "windowMatchesDisplay", "(Landroid/view/View;)Z", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SoftInputWindowFrameDetectorKt {
    public static final void getSoftInputWindowFrame(View view0, Rect rect0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(rect0, "outRect");
        if(view0.isAttachedToWindow() && SoftInputWindowFrameDetectorKt.windowMatchesDisplay(view0)) {
            view0.getWindowVisibleDisplayFrame(rect0);
            rect0.set(0, rect0.bottom, rect0.right, rect0.bottom);
            return;
        }
        rect0.setEmpty();
    }

    private static final boolean windowMatchesDisplay(View view0) {
        int[] arr_v = new int[2];
        view0.getRootView().getLocationOnScreen(arr_v);
        if(arr_v[0] == 0 && arr_v[1] == 0) {
            Point point0 = new Point();
            view0.getDisplay().getRealSize(point0);
            return view0.getRootView().getWidth() == point0.x && view0.getRootView().getHeight() == point0.y;
        }
        return false;
    }
}

