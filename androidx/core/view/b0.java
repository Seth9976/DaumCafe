package androidx.core.view;

import J0.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

public abstract class B0 {
    public static View.AccessibilityDelegate a(View view0) {
        return view0.getAccessibilityDelegate();
    }

    public static ContentCaptureSession b(View view0) {
        return view0.getContentCaptureSession();
    }

    public static List c(View view0) {
        return view0.getSystemGestureExclusionRects();
    }

    public static void d(View view0, Context context0, int[] arr_v, AttributeSet attributeSet0, TypedArray typedArray0, int v, int v1) {
        view0.saveAttributeDataForStyleable(context0, arr_v, attributeSet0, typedArray0, v, v1);
    }

    public static void e(View view0, d d0) {
        view0.setContentCaptureSession((d0 == null ? null : d0.toContentCaptureSession()));
    }

    public static void f(View view0, List list0) {
        view0.setSystemGestureExclusionRects(list0);
    }
}

