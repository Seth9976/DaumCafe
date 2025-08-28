package s0;

import android.app.ActivityOptions;
import android.graphics.Rect;

public abstract class p {
    public static Rect a(ActivityOptions activityOptions0) {
        return activityOptions0.getLaunchBounds();
    }

    public static ActivityOptions b(ActivityOptions activityOptions0, Rect rect0) {
        return activityOptions0.setLaunchBounds(rect0);
    }
}

