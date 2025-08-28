package net.daum.android.cafe.util.setting;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final DevMode default() {
        return DevMode.PRODUCTION;
    }

    public final DevMode get(int v) {
        return DevMode.values()[v];
    }

    public final DevMode valueOfOrDefault(String s, DevMode devMode0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(devMode0, "default");
        try {
            return DevMode.valueOf(s);
        }
        catch(Exception unused_ex) {
            return devMode0;
        }
    }
}

