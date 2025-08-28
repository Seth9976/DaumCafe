package net.daum.android.cafe.activity.cafe.home;

import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import net.daum.android.cafe.model.CafeBizInfo;

public final class c extends D0 {
    public static final int $stable = 8;
    public final X e;

    public c() {
        super();
        this.e = new X();
    }

    public final X getCafeBizInfo() {
        return this.e;
    }

    public final void setBizInfo(CafeBizInfo cafeBizInfo0) {
        this.e.setValue(cafeBizInfo0);
    }
}

