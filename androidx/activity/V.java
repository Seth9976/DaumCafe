package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.core.view.S1;
import androidx.core.view.i1;
import kotlin.jvm.internal.A;

public class v extends z {
    public v() {
        super();
    }

    @Override  // androidx.activity.z
    public void setUp(W w0, W w1, Window window0, View view0, boolean z, boolean z1) {
        A.checkNotNullParameter(w0, "statusBarStyle");
        A.checkNotNullParameter(w1, "navigationBarStyle");
        A.checkNotNullParameter(window0, "window");
        A.checkNotNullParameter(view0, "view");
        i1.setDecorFitsSystemWindows(window0, false);
        window0.setStatusBarColor(w0.getScrim$activity_release(z));
        window0.setNavigationBarColor(w1.getScrim$activity_release(z1));
        S1 s10 = new S1(window0, view0);
        s10.setAppearanceLightStatusBars(!z);
        s10.setAppearanceLightNavigationBars(!z1);
    }
}

