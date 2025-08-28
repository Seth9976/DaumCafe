package vb;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.A;

public abstract class c {
    public static final float dp2px(float f, Context context0) {
        A.checkNotNullParameter(context0, "context");
        return TypedValue.applyDimension(1, f, context0.getResources().getDisplayMetrics());
    }

    public static final int dp2pxRoundDown(float f, Context context0) {
        A.checkNotNullParameter(context0, "context");
        return (int)c.dp2px(f, context0);
    }

    public static final float px2dp(float f, Context context0) {
        A.checkNotNullParameter(context0, "context");
        return f / context0.getResources().getDisplayMetrics().density;
    }

    public static final int px2dpRoundDown(float f, Context context0) {
        A.checkNotNullParameter(context0, "context");
        return (int)c.px2dp(f, context0);
    }
}

