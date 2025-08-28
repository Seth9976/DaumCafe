package s0;

import android.app.Activity;
import android.app.ActivityOptions;
import android.util.Pair;
import android.view.View;

public abstract class n {
    public static ActivityOptions a(Activity activity0, View view0, String s) {
        return ActivityOptions.makeSceneTransitionAnimation(activity0, view0, s);
    }

    @SafeVarargs
    public static ActivityOptions b(Activity activity0, Pair[] arr_pair) {
        return ActivityOptions.makeSceneTransitionAnimation(activity0, arr_pair);
    }

    public static ActivityOptions c() {
        return ActivityOptions.makeTaskLaunchBehind();
    }
}

