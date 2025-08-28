package com.kakao.emoticon.activity.fragment;

public final class e implements Runnable {
    public final f b;

    public e(f f0) {
        super();
        this.b = f0;
    }

    @Override
    public final void run() {
        f f0 = this.b;
        if(f0.b.e) {
            return;
        }
        f0.b.d = true;
        f0.b.onRefresh(1);
    }
}

