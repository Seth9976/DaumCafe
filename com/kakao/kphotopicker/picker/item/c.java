package com.kakao.kphotopicker.picker.item;

import android.view.View.OnClickListener;
import android.view.View;

public final class c implements View.OnClickListener {
    public final int b;
    public final VideoItemView c;

    public c(VideoItemView videoItemView0, int v) {
        this.b = v;
        this.c = videoItemView0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            VideoItemView.bind$lambda$1(this.c, view0);
            return;
        }
        VideoItemView.bind$lambda$0(this.c, view0);
    }
}

