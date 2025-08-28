package androidx.core.view;

import android.content.ClipData;
import android.view.PointerIcon;
import android.view.View.DragShadowBuilder;
import android.view.View;

public abstract class x0 {
    public static void a(View view0) {
        view0.cancelDragAndDrop();
    }

    public static void b(View view0) {
        view0.dispatchFinishTemporaryDetach();
    }

    public static void c(View view0) {
        view0.dispatchStartTemporaryDetach();
    }

    public static void d(View view0, PointerIcon pointerIcon0) {
        view0.setPointerIcon(pointerIcon0);
    }

    public static boolean e(View view0, ClipData clipData0, View.DragShadowBuilder view$DragShadowBuilder0, Object object0, int v) {
        return view0.startDragAndDrop(clipData0, view$DragShadowBuilder0, object0, v);
    }

    public static void f(View view0, View.DragShadowBuilder view$DragShadowBuilder0) {
        view0.updateDragShadow(view$DragShadowBuilder0);
    }
}

