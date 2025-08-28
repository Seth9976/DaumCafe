package androidx.core.view;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import x0.f;

public abstract class w1 {
    public static final Field a;
    public static final Field b;
    public static final Field c;
    public static final boolean d;

    static {
        try {
            Field field0 = View.class.getDeclaredField("mAttachInfo");
            w1.a = field0;
            field0.setAccessible(true);
            Class class0 = Class.forName("android.view.View$AttachInfo");
            Field field1 = class0.getDeclaredField("mStableInsets");
            w1.b = field1;
            field1.setAccessible(true);
            Field field2 = class0.getDeclaredField("mContentInsets");
            w1.c = field2;
            field2.setAccessible(true);
            w1.d = true;
        }
        catch(ReflectiveOperationException reflectiveOperationException0) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + reflectiveOperationException0.getMessage(), reflectiveOperationException0);
        }
    }

    public static K1 getRootWindowInsets(View view0) {
        if(w1.d && view0.isAttachedToWindow()) {
            View view1 = view0.getRootView();
            try {
                Object object0 = w1.a.get(view1);
                if(object0 != null) {
                    Rect rect0 = (Rect)w1.b.get(object0);
                    Rect rect1 = (Rect)w1.c.get(object0);
                    if(rect0 != null && rect1 != null) {
                        K1 k10 = new x1().setStableInsets(f.of(rect0)).setSystemWindowInsets(f.of(rect1)).build();
                        k10.a.p(k10);
                        View view2 = view0.getRootView();
                        k10.a.d(view2);
                        return k10;
                    }
                }
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + illegalAccessException0.getMessage(), illegalAccessException0);
            }
        }
        return null;
    }
}

