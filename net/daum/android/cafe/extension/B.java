package net.daum.android.cafe.extension;

import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final boolean isExpanded(AppBarLayout appBarLayout0) {
        A.checkNotNullParameter(appBarLayout0, "<this>");
        return appBarLayout0.getHeight() - appBarLayout0.getBottom() == 0;
    }
}

