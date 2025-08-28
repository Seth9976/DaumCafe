package net.daum.android.cafe.widget.cafelayout.navigationbar;

import android.view.View;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final View bookmarkButton(CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0) {
        A.checkNotNullParameter(cafeSimpleTopNavigationBar0, "<this>");
        return cafeSimpleTopNavigationBar0.findButtonByType(NavigationButtonType.BOOKMARK);
    }
}

