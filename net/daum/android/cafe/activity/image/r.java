package net.daum.android.cafe.activity.image;

import Jd.g;

public final class r implements g {
    public final s a;

    public r(s s0) {
        super();
        this.a = s0;
    }

    @Override  // Jd.g
    public void onClickDownloadAll() {
        s.access$getActivity$p(this.a).downloadAll();
    }

    @Override  // Jd.g
    public void onClickDownloadSingle() {
        s.access$setDownloadButtonInProgress(this.a);
        s.access$getActivity$p(this.a).download();
    }
}

