package com.kakao.kphotopicker;

import android.view.View.OnClickListener;
import android.view.View;

public final class h implements View.OnClickListener {
    public final int b;
    public final PreviewFragment c;

    public h(PreviewFragment previewFragment0, int v) {
        this.b = v;
        this.c = previewFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                PreviewFragment.onActivityCreated$lambda$0(this.c, view0);
                return;
            }
            case 1: {
                PreviewFragment.onActivityCreated$lambda$1(this.c, view0);
                return;
            }
            case 2: {
                PreviewFragment.onActivityCreated$lambda$3$lambda$2(this.c, view0);
                return;
            }
            default: {
                PreviewFragment.onActivityCreated$lambda$5(this.c, view0);
            }
        }
    }
}

