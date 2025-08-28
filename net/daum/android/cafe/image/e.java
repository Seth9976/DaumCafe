package net.daum.android.cafe.image;

import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class e {
    public e(s s0) {
        super();
    }

    public final TenthPhase get(String s) {
        if(s == null) {
            return TenthPhase.Production;
        }
        TenthPhase[] arr_tenthPhase = TenthPhase.values();
        for(int v = 0; v < arr_tenthPhase.length; ++v) {
            TenthPhase tenthPhase0 = arr_tenthPhase[v];
            if(N.endsWith$default(tenthPhase0.getKey(), s, false, 2, null)) {
                return tenthPhase0 == null ? TenthPhase.Production : tenthPhase0;
            }
        }
        return TenthPhase.Production;
    }
}

