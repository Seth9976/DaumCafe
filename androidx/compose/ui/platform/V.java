package androidx.compose.ui.platform;

import java.lang.reflect.Method;
import kotlin.jvm.internal.s;

public final class v {
    public v(s s0) {
        super();
    }

    public static final boolean access$getIsShowingLayoutBounds(v v0) {
        Boolean boolean0 = null;
        v0.getClass();
        try {
            if(AndroidComposeView.A0 == null) {
                AndroidComposeView.A0 = Class.forName("android.os.SystemProperties");
                Class class0 = AndroidComposeView.A0;
                AndroidComposeView.B0 = class0 == null ? null : class0.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method0 = AndroidComposeView.B0;
            Object object0 = method0 == null ? null : method0.invoke(null, "debug.layout", Boolean.FALSE);
            if(object0 instanceof Boolean) {
                boolean0 = (Boolean)object0;
            }
            return boolean0 == null ? false : boolean0.booleanValue();
        }
        catch(Exception unused_ex) {
        }
        return false;
    }
}

