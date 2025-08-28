package com.kakao.common.widget;

import android.widget.ImageView;
import com.kakao.keditor.plugin.itemspec.poll.PollItemSpec;

public final class a implements Runnable {
    public final int b;
    public final ImageView c;
    public final float d;

    public a(ImageView imageView0, float f, int v) {
        this.b = v;
        this.c = imageView0;
        this.d = f;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            PollItemSpec.a(this.c, this.d);
            return;
        }
        CommonViewUtilKt.convertRoundedDrawable$lambda$2(this.c, this.d);
    }
}

