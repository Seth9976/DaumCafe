package r;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class l2 {
    public static boolean a;
    public static Method b;

    public static void computeFitSystemWindows(View view0, Rect rect0, Rect rect1) {
        Class class0 = Rect.class;
        if(Build.VERSION.SDK_INT >= 29) {
            k2.a(view0, rect0, rect1);
            return;
        }
        if(!l2.a) {
            try {
                l2.a = true;
                Method method0 = View.class.getDeclaredMethod("computeFitSystemWindows", class0, class0);
                l2.b = method0;
                if(!method0.isAccessible()) {
                    l2.b.setAccessible(true);
                }
            }
            catch(NoSuchMethodException unused_ex) {
                Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
            }
        }
        Method method1 = l2.b;
        if(method1 != null) {
            try {
                method1.invoke(view0, rect0, rect1);
            }
            catch(Exception exception0) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", exception0);
            }
        }
    }

    public static boolean isLayoutRtl(View view0) {
        return view0.getLayoutDirection() == 1;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void makeOptionalFitsSystemWindows(View view0) {
        try {
            Method method0 = view0.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if(!method0.isAccessible()) {
                method0.setAccessible(true);
            }
            method0.invoke(view0, null);
            return;
        }
        catch(NoSuchMethodException unused_ex) {
        }
        catch(InvocationTargetException invocationTargetException0) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", invocationTargetException0);
            return;
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", illegalAccessException0);
            return;
        }
        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
    }
}

