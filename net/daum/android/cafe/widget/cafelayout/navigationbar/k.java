package net.daum.android.cafe.widget.cafelayout.navigationbar;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final NavigationBarTemplate getTemplateByName(String s) {
        NavigationBarTemplate[] arr_navigationBarTemplate = NavigationBarTemplate.values();
        for(int v = 0; v < arr_navigationBarTemplate.length; ++v) {
            NavigationBarTemplate navigationBarTemplate0 = arr_navigationBarTemplate[v];
            if(A.areEqual(navigationBarTemplate0.name(), s)) {
                return navigationBarTemplate0 == null ? NavigationBarTemplate.NONE : navigationBarTemplate0;
            }
        }
        return NavigationBarTemplate.NONE;
    }
}

