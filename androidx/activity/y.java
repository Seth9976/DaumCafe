package androidx.activity;

import android.view.Window;
import kotlin.jvm.internal.A;

public final class y extends x {
    public y() {
        super();
    }

    @Override  // androidx.activity.w
    public void adjustLayoutInDisplayCutoutMode(Window window0) {
        A.checkNotNullParameter(window0, "window");
        window0.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}

