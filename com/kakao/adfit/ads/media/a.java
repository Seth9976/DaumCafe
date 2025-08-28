package com.kakao.adfit.ads.media;

import android.view.View.OnClickListener;
import android.view.View;

public final class a implements View.OnClickListener {
    public final int b;
    public final MediaAdView c;

    public a(MediaAdView mediaAdView0, int v) {
        this.b = v;
        this.c = mediaAdView0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                MediaAdView.e(this.c, view0);
                return;
            }
            case 1: {
                MediaAdView.a(this.c, view0);
                return;
            }
            case 2: {
                MediaAdView.b(this.c, view0);
                return;
            }
            case 3: {
                MediaAdView.d(this.c, view0);
                return;
            }
            case 4: {
                MediaAdView.c(this.c, view0);
                return;
            }
            case 5: {
                MediaAdView.g(this.c, view0);
                return;
            }
            default: {
                MediaAdView.f(this.c, view0);
            }
        }
    }
}

