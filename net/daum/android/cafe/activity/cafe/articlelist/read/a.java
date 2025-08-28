package net.daum.android.cafe.activity.cafe.articlelist.read;

import android.view.View;

public interface a {
    static View access$getReadStateComment$jd(a a0) {
        return a0.super.getReadStateComment();
    }

    static i access$getReadStateViewTarget$jd(a a0) {
        return a0.super.getReadStateViewTarget();
    }

    default View getReadStateComment() {
        return null;
    }

    default i getReadStateViewTarget() {
        return null;
    }
}

