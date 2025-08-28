package net.daum.android.cafe.image;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final TenthHost get(String s) {
        TenthHost[] arr_tenthHost = TenthHost.values();
        for(int v = 0; v < arr_tenthHost.length; ++v) {
            TenthHost tenthHost0 = arr_tenthHost[v];
            if(A.areEqual(tenthHost0.getKey(), s)) {
                return tenthHost0 == null ? TenthHost.DaumCDN : tenthHost0;
            }
        }
        return TenthHost.DaumCDN;
    }
}

