package net.daum.android.cafe.extension;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.Spanned;
import androidx.activity.ComponentActivity;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.z;

public abstract class k {
    public static final Spanned getTemplateMessage(Context context0, int v, String[] arr_s) {
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(arr_s, "params");
        Spanned spanned0 = z.getTemplateMessage(context0.getString(v), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
        A.checkNotNullExpressionValue(spanned0, "getTemplateMessage(...)");
        return spanned0;
    }

    public static final boolean isWindowSoftInputAdjustResize(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        ComponentActivity componentActivity0 = k.scanForActivity(context0);
        if(componentActivity0 == null) {
            componentActivity0 = null;
        }
        return componentActivity0 == null ? false : (componentActivity0.getWindow().getAttributes().softInputMode & 16) == 16;
    }

    public static final ComponentActivity scanForActivity(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        if(context0 instanceof ComponentActivity) {
            return (ComponentActivity)context0;
        }
        if(context0 instanceof ContextWrapper) {
            Context context1 = ((ContextWrapper)context0).getBaseContext();
            A.checkNotNullExpressionValue(context1, "getBaseContext(...)");
            return k.scanForActivity(context1);
        }
        return null;
    }
}

