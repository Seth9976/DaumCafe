package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import androidx.window.core.k;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class y {
    public y(s s0) {
        super();
    }

    public final IBinder getActivityWindowToken$window_release(Activity activity0) {
        if(activity0 != null) {
            Window window0 = activity0.getWindow();
            if(window0 != null) {
                WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
                return windowManager$LayoutParams0 == null ? null : windowManager$LayoutParams0.token;
            }
        }
        return null;
    }

    public final SidecarInterface getSidecarCompat$window_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return SidecarProvider.getSidecarImpl(context0.getApplicationContext());
    }

    public final k getSidecarVersion() {
        try {
            String s = SidecarProvider.getApiVersion();
            return TextUtils.isEmpty(s) ? null : k.Companion.parse(s);
        }
        catch(NoClassDefFoundError | UnsupportedOperationException unused_ex) {
        }
        return null;
    }
}

