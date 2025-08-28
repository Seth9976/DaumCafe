package net.daum.android.cafe.activity.cafe.home;

import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import kotlin.jvm.internal.A;

public final class t extends D0 {
    public static final int $stable = 8;
    public final X e;

    public t(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.e = r00.getLiveData("CAFEINFOMODEL");
    }

    public final X getCafeDataModel() {
        return this.e;
    }
}

