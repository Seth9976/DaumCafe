package net.daum.android.cafe.widget.cafelayout.tabbar.sub;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final SubTabBarTemplate getTemplateByName(String s) {
        SubTabBarTemplate[] arr_subTabBarTemplate = SubTabBarTemplate.values();
        for(int v = 0; v < arr_subTabBarTemplate.length; ++v) {
            SubTabBarTemplate subTabBarTemplate0 = arr_subTabBarTemplate[v];
            if(A.areEqual(subTabBarTemplate0.name(), s)) {
                return subTabBarTemplate0 == null ? SubTabBarTemplate.NONE : subTabBarTemplate0;
            }
        }
        return SubTabBarTemplate.NONE;
    }
}

