package I1;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

public abstract class j {
    public static Interpolator loadInterpolator(Context context0, int v) {
        return AnimationUtils.loadInterpolator(context0, v);
    }
}

