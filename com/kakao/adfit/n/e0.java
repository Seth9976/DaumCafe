package com.kakao.adfit.n;

import android.os.Build.VERSION;
import android.view.ViewGroup;
import java.lang.reflect.Method;

abstract class e0 {
    private static Method a;
    private static boolean b;
    private static Method c;
    private static boolean d;

    public static int a(ViewGroup viewGroup0, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            return viewGroup0.getChildDrawingOrder(v);
        }
        if(!e0.d) {
            try {
                Method method0 = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", Integer.TYPE, Integer.TYPE);
                e0.c = method0;
                method0.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            e0.d = true;
        }
        Method method1 = e0.c;
        if(method1 != null) {
            try {
                return (int)(((Integer)method1.invoke(viewGroup0, viewGroup0.getChildCount(), v)));
            }
            catch(ReflectiveOperationException unused_ex) {
            }
        }
        return v;
    }

    public static boolean a(ViewGroup viewGroup0) {
        if(!e0.b) {
            try {
                Method method0 = ViewGroup.class.getDeclaredMethod("isChildrenDrawingOrderEnabled", null);
                e0.a = method0;
                method0.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            e0.b = true;
        }
        Method method1 = e0.a;
        if(method1 != null) {
            try {
                return ((Boolean)method1.invoke(viewGroup0, null)).booleanValue();
            }
            catch(ReflectiveOperationException unused_ex) {
            }
        }
        return false;
    }
}

