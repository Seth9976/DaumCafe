package com.kakao.adfit.c;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a extends FrameLayout {
    private final ImageView a;
    private final ImageView b;
    private final ProgressBar c;
    private final ProgressBar d;

    public a(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(layout.adfit_video_panel_view, this, true);
        View view0 = this.findViewById(id.videoPlayButton);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.videoPlayButton)");
        this.a = (ImageView)view0;
        ((ImageView)view0).setAccessibilityDelegate(com.kakao.adfit.n.a.a.a());
        View view1 = this.findViewById(id.videoSoundButton);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.videoSoundButton)");
        this.b = (ImageView)view1;
        ((ImageView)view1).setAccessibilityDelegate(com.kakao.adfit.n.a.a.a());
        View view2 = this.findViewById(id.videoProgressBar);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.videoProgressBar)");
        this.c = (ProgressBar)view2;
        View view3 = this.findViewById(id.videoLoadingProgressBar);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.videoLoadingProgressBar)");
        this.d = (ProgressBar)view3;
    }

    public a(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final ProgressBar getLoadingProgressBar() {
        return this.d;
    }

    public final ImageView getPlayButton() {
        return this.a;
    }

    public final ProgressBar getProgressBar() {
        return this.c;
    }

    public final ImageView getSoundButton() {
        return this.b;
    }
}

