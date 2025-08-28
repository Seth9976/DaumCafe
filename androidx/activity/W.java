package androidx.activity;

import android.view.Window;
import kotlin.jvm.internal.A;

public class w extends v {
    public w() {
        super();
    }

    @Override  // androidx.activity.z
    public void adjustLayoutInDisplayCutoutMode(Window window0) {
        A.checkNotNullParameter(window0, "window");
        window0.getAttributes().layoutInDisplayCutoutMode = 1;
    }
}

