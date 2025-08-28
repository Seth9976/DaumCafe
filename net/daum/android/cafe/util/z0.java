package net.daum.android.cafe.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import bc.a;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Optional;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.R0;
import q0.f;
import u0.h;

public final class z0 {
    public static final String DEFAULT_IMAGE_PATH = "/cafeimg/";

    public z0() {
        super();
    }

    public static void changeProgressColor(ProgressBar progressBar0, int v) {
        progressBar0.getIndeterminateDrawable().setColorFilter(h.getColor(progressBar0.getContext(), v), PorterDuff.Mode.SRC_IN);
    }

    @Deprecated
    public static int convertDipToPx(Context context0, float f) {
        return (int)(f * context0.getResources().getDisplayMetrics().density + 0.5f);
    }

    @Deprecated
    public static int convertDipToPx(Context context0, int v) {
        return (int)(((float)v) * context0.getResources().getDisplayMetrics().density + 0.5f);
    }

    public static int dp2px(float f) {
        return (int)TypedValue.applyDimension(1, f, MainApplication.getInstance().getResources().getDisplayMetrics());
    }

    public static int dp2px(int v) {
        return (int)TypedValue.applyDimension(1, ((float)v), MainApplication.getInstance().getResources().getDisplayMetrics());
    }

    public static int getContentsHeight() {
        Context context0 = MainApplication.getInstance().getApplicationContext();
        float f = context0.getResources().getDimension(R0.navigation_bar_height);
        float f1 = context0.getResources().getDimension(R0.tab_bar_height_default);
        return (int)(((float)z0.getDeviceHeightWithoutStatusBar()) - f - f1);
    }

    public static float getDensity(Context context0) {
        return context0.getResources().getDisplayMetrics().density;
    }

    public static int getDeviceDpi(Context context0) {
        Display display0 = ((WindowManager)context0.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics0 = new DisplayMetrics();
        display0.getMetrics(displayMetrics0);
        return displayMetrics0.densityDpi;
    }

    public static int getDeviceHeightWithoutStatusBar() {
        return z0.getDeviceSize(MainApplication.getInstance().getApplicationContext()).getHeight() - z0.getStatusBarHeight(MainApplication.getInstance().getApplicationContext());
    }

    public static M getDeviceSize(Context context0) {
        return new M(z0.getSize(((WindowManager)context0.getSystemService("window")).getDefaultDisplay()));
    }

    public static int getPx(float f) {
        return z0.convertDipToPx(MainApplication.getInstance().getApplicationContext(), f);
    }

    public static int getPx(int v) {
        return z0.convertDipToPx(MainApplication.getInstance().getApplicationContext(), v);
    }

    public static int getPxFromRes(int v) {
        return MainApplication.getInstance().getResources().getDimensionPixelOffset(v);
    }

    public static int getScreenHeight() {
        Context context0 = MainApplication.getInstance().getApplicationContext();
        return context0 == null ? 0 : context0.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getScreenShort() {
        if(MainApplication.getInstance().getApplicationContext() != null) {
            int v = z0.getScreenHeight();
            return Math.min(z0.getScreenWidth(), v);
        }
        return 0;
    }

    public static int getScreenWidth() {
        Context context0 = MainApplication.getInstance().getApplicationContext();
        return context0 == null ? 0 : context0.getResources().getDisplayMetrics().widthPixels;
    }

    public static Point getSize(Display display0) {
        Point point0 = new Point();
        try {
            display0.getClass().getMethod("getSize", point0.getClass()).invoke(display0, point0);
        }
        catch(Exception unused_ex) {
            point0.set(display0.getWidth(), display0.getHeight());
        }
        return point0;
    }

    public static int getStatusBarHeight() {
        return z0.getStatusBarHeight(MainApplication.getInstance());
    }

    public static int getStatusBarHeight(Context context0) {
        int v = context0.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return v <= 0 ? 0 : context0.getResources().getDimensionPixelSize(v);
    }

    public static boolean hasDisplayCutout(Activity activity0) {
        return Optional.of(activity0).map(new y0(0)).map(new y0(1)).map(new y0(2)).map(new y0(3)).isPresent();
    }

    public static boolean isDarkColor(int v) {
        return Color.red(v) <= 40 && Color.green(v) <= 40 && Color.blue(v) <= 40;
    }

    public static boolean isKeyboardOpen(Context context0) {
        if(!(context0 instanceof Activity)) {
            a.i("fail detect keyboard. (cannot be cast to android.app.Activity)", new Object[0]);
            return false;
        }
        Rect rect0 = new Rect();
        ((Activity)context0).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect0);
        int v = context0.getResources().getDisplayMetrics().heightPixels;
        int v1 = rect0.top;
        int v2 = rect0.bottom - v1;
        if(v1 <= 0) {
            v1 = v - v2;
            if(v1 >= 0x60) {
                v1 = 0;
            }
        }
        return (v2 == 0 ? 0 : v - v1 - v2) > vc.a.getSoftInputMinHeight(context0.getResources());
    }

    public static boolean isTablet() {
        return (MainApplication.getInstance().getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static boolean isTabletAndLandscape() {
        Context context0 = MainApplication.getInstance().getApplicationContext();
        return z0.isTablet() && context0.getResources().getConfiguration().orientation == 2;
    }

    public static boolean isUIThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void onPressedMask(ImageView imageView0, TextView textView0, View view0, MotionEvent motionEvent0) {
        if(imageView0 == null) {
            return;
        }
        int v = motionEvent0.getAction();
        switch(v) {
            case 0: {
                if(view0 != textView0) {
                    textView0.setPressed(true);
                }
                imageView0.getDrawable().setColorFilter(0x80000000, PorterDuff.Mode.SRC_ATOP);
                imageView0.invalidate();
                break;
            }
            case 1: {
            label_5:
                if(view0 != textView0) {
                    textView0.setPressed(false);
                }
                imageView0.getDrawable().clearColorFilter();
                imageView0.invalidate();
                return;
            }
            default: {
                if(v == 3) {
                    goto label_5;
                }
            }
        }
    }

    public static void setPeekHeight(View view0) {
        BottomSheetBehavior bottomSheetBehavior0;
        int v = 0;
        if(view0 == null) {
            a.i("Taget Object is null", new Object[0]);
            bottomSheetBehavior0 = null;
        }
        else if(view0.getParent() == null) {
            bottomSheetBehavior0 = null;
        }
        else {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = ((ViewGroup)view0.getParent()).getLayoutParams();
            bottomSheetBehavior0 = viewGroup$LayoutParams0 instanceof f ? ((BottomSheetBehavior)((f)viewGroup$LayoutParams0).getBehavior()) : null;
        }
        if(bottomSheetBehavior0 == null) {
            return;
        }
        if(view0 != null) {
            int v1 = view0.getHeight();
            if(v1 == 0) {
                view0.measure(0, 0);
                v1 = view0.getMeasuredHeight();
            }
            int v2 = z0.getScreenShort();
            v = view0.getResources().getConfiguration().orientation == 2 ? Math.min(v1, v2) : v1;
        }
        bottomSheetBehavior0.setPeekHeight(v);
    }

    public static int sp2px(float f) {
        return (int)TypedValue.applyDimension(2, f, MainApplication.getInstance().getResources().getDisplayMetrics());
    }
}

