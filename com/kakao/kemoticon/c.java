package com.kakao.kemoticon;

import android.view.View;

public final class c implements Runnable {
    public final View b;

    public c(View view0) {
        super();
        this.b = view0;
    }

    @Override
    public final void run() {
        TabsAdapter.onViewAttachedToWindow$lambda$1$lambda$0(this.b);
    }
}

