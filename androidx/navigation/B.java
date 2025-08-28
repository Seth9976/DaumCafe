package androidx.navigation;

import android.app.Activity;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final void applyPopAnimationsToPendingTransition(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        Intent intent0 = activity0.getIntent();
        if(intent0 == null) {
            return;
        }
        int v = intent0.getIntExtra("android-support-navigation:ActivityNavigator:popEnterAnim", -1);
        int v1 = intent0.getIntExtra("android-support-navigation:ActivityNavigator:popExitAnim", -1);
        if(v != -1 || v1 != -1) {
            if(v == -1) {
                v = 0;
            }
            if(v1 == -1) {
                v1 = 0;
            }
            activity0.overridePendingTransition(v, v1);
        }
    }
}

