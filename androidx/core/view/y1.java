package androidx.core.view;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import x0.f;

public final class y1 extends B1 {
    public WindowInsets c;
    public f d;
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;
    public static boolean h = false;

    public y1() {
        super();
        this.c = y1.l();
    }

    public y1(K1 k10) {
        super(k10);
        this.c = k10.toWindowInsets();
    }

    @Override  // androidx.core.view.B1
    public K1 b() {
        this.a();
        K1 k10 = K1.toWindowInsetsCompat(this.c);
        k10.a.setOverriddenInsets(this.b);
        k10.a.setStableInsets(this.d);
        return k10;
    }

    @Override  // androidx.core.view.B1
    public void g(f f0) {
        this.d = f0;
    }

    @Override  // androidx.core.view.B1
    public void i(f f0) {
        WindowInsets windowInsets0 = this.c;
        if(windowInsets0 != null) {
            this.c = windowInsets0.replaceSystemWindowInsets(f0.left, f0.top, f0.right, f0.bottom);
        }
    }

    private static WindowInsets l() {
        Class class0 = WindowInsets.class;
        if(!y1.f) {
            try {
                y1.e = class0.getDeclaredField("CONSUMED");
            }
            catch(ReflectiveOperationException reflectiveOperationException0) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", reflectiveOperationException0);
            }
            y1.f = true;
        }
        Field field0 = y1.e;
        if(field0 != null) {
            try {
                WindowInsets windowInsets0 = (WindowInsets)field0.get(null);
                if(windowInsets0 != null) {
                    return new WindowInsets(windowInsets0);
                }
            }
            catch(ReflectiveOperationException reflectiveOperationException1) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", reflectiveOperationException1);
            }
        }
        if(!y1.h) {
            try {
                y1.g = class0.getConstructor(Rect.class);
            }
            catch(ReflectiveOperationException reflectiveOperationException2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", reflectiveOperationException2);
            }
            y1.h = true;
        }
        Constructor constructor0 = y1.g;
        if(constructor0 != null) {
            try {
                return (WindowInsets)constructor0.newInstance(new Rect());
            }
            catch(ReflectiveOperationException reflectiveOperationException3) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", reflectiveOperationException3);
            }
        }
        return null;
    }
}

