package s0;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.core.util.g;

public abstract class r {
    public static final String EXTRA_USAGE_TIME_REPORT = "android.activity.usage_time";
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES = "android.usage_time_packages";

    public Rect getLaunchBounds() {
        return null;
    }

    public static r makeBasic() {
        return new m(o.a());
    }

    public static r makeClipRevealAnimation(View view0, int v, int v1, int v2, int v3) {
        return new m(o.b(view0, v, v1, v2, v3));
    }

    public static r makeCustomAnimation(Context context0, int v, int v1) {
        return new m(ActivityOptions.makeCustomAnimation(context0, v, v1));
    }

    public static r makeScaleUpAnimation(View view0, int v, int v1, int v2, int v3) {
        return new m(ActivityOptions.makeScaleUpAnimation(view0, v, v1, v2, v3));
    }

    public static r makeSceneTransitionAnimation(Activity activity0, View view0, String s) {
        return new m(n.a(activity0, view0, s));
    }

    public static r makeSceneTransitionAnimation(Activity activity0, g[] arr_g) {
        if(arr_g != null) {
            Pair[] arr_pair = new Pair[arr_g.length];
            for(int v = 0; v < arr_g.length; ++v) {
                g g0 = arr_g[v];
                arr_pair[v] = Pair.create(((View)g0.first), ((String)g0.second));
            }
            return new m(n.b(activity0, arr_pair));
        }
        return new m(n.b(activity0, null));
    }

    public static r makeTaskLaunchBehind() {
        return new m(n.c());
    }

    public static r makeThumbnailScaleUpAnimation(View view0, Bitmap bitmap0, int v, int v1) {
        return new m(ActivityOptions.makeThumbnailScaleUpAnimation(view0, bitmap0, v, v1));
    }

    public void requestUsageTimeReport(PendingIntent pendingIntent0) {
    }

    public r setLaunchBounds(Rect rect0) {
        return this;
    }

    public r setShareIdentityEnabled(boolean z) {
        return this;
    }

    public Bundle toBundle() {
        return null;
    }

    public void update(r r0) {
    }
}

