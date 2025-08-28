package com.kakao.emoticon.activity.fragment;

import O6.e;

public final class f implements Runnable {
    public final EmoticonDownloadFragment b;

    public f(EmoticonDownloadFragment emoticonDownloadFragment0) {
        super();
        this.b = emoticonDownloadFragment0;
    }

    @Override
    public final void run() {
        EmoticonDownloadFragment emoticonDownloadFragment0 = this.b;
        if(emoticonDownloadFragment0.e) {
            return;
        }
        EmoticonDownloadFragment.access$getBinding$p(emoticonDownloadFragment0).swipeLayout.startRefreshing(1);
        e e0 = EmoticonDownloadFragment.access$getBinding$p(emoticonDownloadFragment0);
        com.kakao.emoticon.activity.fragment.e e1 = new com.kakao.emoticon.activity.fragment.e(this);
        e0.swipeLayout.postDelayed(e1, 800L);
    }
}

