package net.daum.android.cafe.activity.photo;

import java.util.List;

public interface z {
    static void access$onFailed$jd(z z0, int v) {
        z0.super.onFailed(v);
    }

    default void onFailed(int v) {
    }

    void onSucceed(List arg1, List arg2);
}

