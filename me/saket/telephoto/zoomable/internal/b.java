package me.saket.telephoto.zoomable.internal;

import android.content.Context;
import android.graphics.Point;
import android.os.Build.VERSION;
import android.os.Build;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.N1;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final String deviceInfo(o o0, int v) {
        ((s)o0).startReplaceableGroup(0xA8D7EEA5);
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        ((s)o0).startReplaceableGroup(0xE2A708A4);
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Device = " + Build.MODEL);
            A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
            stringBuilder0.append('\n');
            A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
            int v1 = Build.VERSION.SDK_INT;
            stringBuilder0.append("Android version = " + v1);
            A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
            stringBuilder0.append('\n');
            A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
            Object object1 = context0.getSystemService("window");
            A.checkNotNull(object1, "null cannot be cast to non-null type android.view.WindowManager");
            Point point0 = new Point();
            ((WindowManager)object1).getDefaultDisplay().getRealSize(point0);
            stringBuilder0.append("Display resolution = " + point0);
            A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
            stringBuilder0.append('\n');
            A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
            if(v1 >= 30) {
                WindowMetrics windowMetrics0 = ((WindowManager)object1).getCurrentWindowMetrics();
                A.checkNotNullExpressionValue(windowMetrics0, "getCurrentWindowMetrics(...)");
                stringBuilder0.append("Current window bounds = " + windowMetrics0.getBounds() + ", insets = " + windowMetrics0.getWindowInsets().getInsets(N1.x()));
                A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
                stringBuilder0.append('\n');
                A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
                if(v1 >= 34) {
                    stringBuilder0.append("Current window density = " + windowMetrics0.getDensity());
                    A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
                    stringBuilder0.append('\n');
                    A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
                }
            }
            object0 = stringBuilder0.toString();
            A.checkNotNullExpressionValue(object0, "StringBuilder().apply(builderAction).toString()");
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return (String)object0;
    }
}

