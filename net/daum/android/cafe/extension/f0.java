package net.daum.android.cafe.extension;

import android.view.Window;
import androidx.core.view.G0;
import androidx.core.view.i1;
import kotlin.jvm.internal.A;

public abstract class f0 {
    public static final void setStatusBarFullScreen(Window window0, boolean z) {
        A.checkNotNullParameter(window0, "<this>");
        i1.setDecorFitsSystemWindows(window0, false);
        G0.setOnApplyWindowInsetsListener(window0.findViewById(0x1020002), new e0(z));
    }
}

