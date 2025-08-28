package androidx.activity;

import android.view.View;
import android.view.Window;

public class z implements A {
    public z() {
        super();
    }

    @Override  // androidx.activity.A
    public void adjustLayoutInDisplayCutoutMode(Window window0) {
        kotlin.jvm.internal.A.checkNotNullParameter(window0, "window");
    }

    @Override  // androidx.activity.A
    public void setUp(W w0, W w1, Window window0, View view0, boolean z, boolean z1) {
        kotlin.jvm.internal.A.checkNotNullParameter(w0, "statusBarStyle");
        kotlin.jvm.internal.A.checkNotNullParameter(w1, "navigationBarStyle");
        kotlin.jvm.internal.A.checkNotNullParameter(window0, "window");
        kotlin.jvm.internal.A.checkNotNullParameter(view0, "view");
    }
}

