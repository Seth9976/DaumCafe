package com.kakao.tv.player.utils;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import com.kakao.tv.player.R.bool;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\u001A\u0014\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001A\u00020\u0001\u001A\n\u0010\u0004\u001A\u00020\u0001*\u00020\u0002\u001A\u0014\u0010\u0005\u001A\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0006\u001A\u00020\u0001\u001A\u0012\u0010\u0007\u001A\u00020\b*\u00020\u00022\u0006\u0010\t\u001A\u00020\b\u001A\u0014\u0010\n\u001A\u00020\u000B*\u00020\u00022\b\b\u0001\u0010\u0003\u001A\u00020\u0001\u001A-\u0010\n\u001A\u00020\u000B*\u00020\u00022\b\b\u0001\u0010\u0003\u001A\u00020\u00012\u0012\u0010\f\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u000E0\r\"\u00020\u000E¢\u0006\u0002\u0010\u000F\u001A\n\u0010\u0010\u001A\u00020\u0001*\u00020\u0002\u001A\n\u0010\u0011\u001A\u00020\u0001*\u00020\u0002\u001A\n\u0010\u0012\u001A\u00020\u0013*\u00020\u0002¨\u0006\u0014"}, d2 = {"getColorCompat", "", "Landroid/content/Context;", "resId", "getDensityDpi", "getDimenToPixel", "dimenRes", "getDp", "", "dp", "getResString", "", "formatArgs", "", "", "(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/String;", "getScreenHeight", "getScreenWidth", "isTablet", "", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class AndroidUtils {
    public static final int getColorCompat(Context context0, int v) {
        A.checkNotNullParameter(context0, "$this$getColorCompat");
        return h.getColor(context0, v);
    }

    public static final int getDensityDpi(Context context0) {
        A.checkNotNullParameter(context0, "$this$getDensityDpi");
        Object object0 = context0.getSystemService("window");
        if(!(object0 instanceof WindowManager)) {
            object0 = null;
        }
        DisplayMetrics displayMetrics0 = new DisplayMetrics();
        if(((WindowManager)object0) != null) {
            Display display0 = ((WindowManager)object0).getDefaultDisplay();
            if(display0 != null) {
                display0.getMetrics(displayMetrics0);
            }
        }
        return displayMetrics0.densityDpi;
    }

    public static final int getDimenToPixel(Context context0, int v) {
        A.checkNotNullParameter(context0, "$this$getDimenToPixel");
        return context0.getResources().getDimensionPixelSize(v);
    }

    public static final float getDp(Context context0, float f) {
        A.checkNotNullParameter(context0, "$this$getDp");
        Resources resources0 = context0.getResources();
        A.checkNotNullExpressionValue(resources0, "resources");
        return TypedValue.applyDimension(1, f, resources0.getDisplayMetrics());
    }

    public static final String getResString(Context context0, int v) {
        A.checkNotNullParameter(context0, "$this$getResString");
        String s = context0.getResources().getString(v);
        A.checkNotNullExpressionValue(s, "resources.getString(resId)");
        return s;
    }

    public static final String getResString(Context context0, int v, Object[] arr_object) {
        A.checkNotNullParameter(context0, "$this$getResString");
        A.checkNotNullParameter(arr_object, "formatArgs");
        String s = context0.getResources().getString(v, Arrays.copyOf(arr_object, arr_object.length));
        A.checkNotNullExpressionValue(s, "resources.getString(resId, *formatArgs)");
        return s;
    }

    public static final int getScreenHeight(Context context0) {
        A.checkNotNullParameter(context0, "$this$getScreenHeight");
        Object object0 = context0.getSystemService("window");
        if(!(object0 instanceof WindowManager)) {
            object0 = null;
        }
        DisplayMetrics displayMetrics0 = new DisplayMetrics();
        if(((WindowManager)object0) != null) {
            Display display0 = ((WindowManager)object0).getDefaultDisplay();
            if(display0 != null) {
                display0.getMetrics(displayMetrics0);
            }
        }
        return displayMetrics0.heightPixels;
    }

    public static final int getScreenWidth(Context context0) {
        A.checkNotNullParameter(context0, "$this$getScreenWidth");
        Object object0 = context0.getSystemService("window");
        if(!(object0 instanceof WindowManager)) {
            object0 = null;
        }
        DisplayMetrics displayMetrics0 = new DisplayMetrics();
        if(((WindowManager)object0) != null) {
            Display display0 = ((WindowManager)object0).getDefaultDisplay();
            if(display0 != null) {
                display0.getMetrics(displayMetrics0);
            }
        }
        return displayMetrics0.widthPixels;
    }

    public static final boolean isTablet(Context context0) {
        A.checkNotNullParameter(context0, "$this$isTablet");
        return context0.getResources().getBoolean(bool.is_tablet_screen);
    }
}

