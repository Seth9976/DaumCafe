package com.kakao.emoticon.ui.widget;

import O6.d;
import com.kakao.digitalitem.image.lib.a;
import com.kakao.digitalitem.image.lib.b;
import com.kakao.digitalitem.image.lib.s;
import com.kakao.digitalitem.image.lib.y;
import kotlin.jvm.internal.A;

public final class h implements s {
    public final j a;

    public h(j j0) {
        super();
        this.a = j0;
    }

    @Override  // com.kakao.digitalitem.image.lib.s
    public final void onIndexChange(b b0, int v) {
        A.checkNotNullParameter(b0, "container");
        j j0 = this.a;
        if(v == 0 && j.access$isFirstLoop$p(j0)) {
            j.access$setCountedLoop$p(j0, 0);
            j.access$setTotalDurationTime$p(j0, 0);
            j.access$setFirstLoop$p(j0, false);
        }
        a a0 = b0.getAnimatedImage();
        A.checkNotNullExpressionValue(a0, "container.animatedImage");
        if(v + 1 < a0.getFrameCount()) {
            try {
                y y0 = b0.getAnimatedImage().getFrame(v);
                A.checkNotNullExpressionValue(y0, "container.animatedImage.getFrame(index)");
                j.access$setTotalDurationTime$p(j0, j.access$getTotalDurationTime$p(j0) + y0.getDuration());
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
            return;
        }
        j.access$setCountedLoop$p(j0, j.access$getCountedLoop$p(j0) + 1);
        if(j.access$getTotalDurationTime$p(j0) < 1000) {
            a a1 = b0.getAnimatedImage();
            A.checkNotNullExpressionValue(a1, "container.animatedImage");
            if(j.access$getCountedLoop$p(j0) >= a1.getLoopCount()) {
                goto label_21;
            }
        }
        else {
        label_21:
            j.access$setCurrentPlayIdx$p(j0, j.access$getCurrentPlayIdx$p(j0) + 1);
            if(j.access$getCurrentPlayIdx$p(j0) == 1 && !j.access$isMoreBtnOn$p(j0)) {
                j.access$onMoreBtn(j0);
            }
            if(j.access$getCurrentPlayIdx$p(j0) == 5) {
                j.access$stopEmoticon(j0);
                return;
            }
            j.access$setCountedLoop$p(j0, 0);
            j.access$setTotalDurationTime$p(j0, 0);
            j.access$setFirstLoop$p(j0, true);
            d d0 = j.access$getBinding$p(j0);
            g g0 = new g(this);
            d0.emoticonView.postDelayed(g0, 0L);
        }
    }
}

