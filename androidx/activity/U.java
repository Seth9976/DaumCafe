package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.A;

public abstract class u {
    public static final int a;
    public static final int b;

    static {
        u.a = Color.argb(230, 0xFF, 0xFF, 0xFF);
        u.b = Color.argb(0x80, 27, 27, 27);
    }

    public static final void enable(ComponentActivity componentActivity0) {
        A.checkNotNullParameter(componentActivity0, "<this>");
        u.enable$default(componentActivity0, null, null, 3, null);
    }

    public static final void enable(ComponentActivity componentActivity0, W w0) {
        A.checkNotNullParameter(componentActivity0, "<this>");
        A.checkNotNullParameter(w0, "statusBarStyle");
        u.enable$default(componentActivity0, w0, null, 2, null);
    }

    public static final void enable(ComponentActivity componentActivity0, W w0, W w1) {
        w w2;
        A.checkNotNullParameter(componentActivity0, "<this>");
        A.checkNotNullParameter(w0, "statusBarStyle");
        A.checkNotNullParameter(w1, "navigationBarStyle");
        View view0 = componentActivity0.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view0, "window.decorView");
        Resources resources0 = view0.getResources();
        A.checkNotNullExpressionValue(resources0, "view.resources");
        boolean z = ((Boolean)w0.getDetectDarkMode$activity_release().invoke(resources0)).booleanValue();
        Resources resources1 = view0.getResources();
        A.checkNotNullExpressionValue(resources1, "view.resources");
        boolean z1 = ((Boolean)w1.getDetectDarkMode$activity_release().invoke(resources1)).booleanValue();
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            w2 = new y();
        }
        else if(v >= 29) {
            w2 = new x();
        }
        else {
            w2 = new w();
        }
        Window window0 = componentActivity0.getWindow();
        A.checkNotNullExpressionValue(window0, "window");
        w2.setUp(w0, w1, window0, view0, z, z1);
        Window window1 = componentActivity0.getWindow();
        A.checkNotNullExpressionValue(window1, "window");
        w2.adjustLayoutInDisplayCutoutMode(window1);
    }

    public static void enable$default(ComponentActivity componentActivity0, W w0, W w1, int v, Object object0) {
        if((v & 1) != 0) {
            w0 = SystemBarStyle.Companion.auto$default(W.Companion, 0, 0, null, 4, null);
        }
        if((v & 2) != 0) {
            w1 = SystemBarStyle.Companion.auto$default(W.Companion, u.a, u.b, null, 4, null);
        }
        u.enable(componentActivity0, w0, w1);
    }

    public static final int getDefaultDarkScrim() {
        return u.b;
    }

    public static void getDefaultDarkScrim$annotations() {
    }

    public static final int getDefaultLightScrim() {
        return u.a;
    }

    public static void getDefaultLightScrim$annotations() {
    }
}

