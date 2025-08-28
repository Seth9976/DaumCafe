package com.kakao.emoticon.ui.widget;

import O6.d;
import com.kakao.emoticon.model.EmoticonViewParam;

public final class g implements Runnable {
    public final h b;

    public g(h h0) {
        super();
        this.b = h0;
    }

    @Override
    public final void run() {
        try {
            d d0 = j.access$getBinding$p(this.b.a);
            EmoticonViewParam emoticonViewParam0 = (EmoticonViewParam)j.access$getEmoticonPlayList$p(this.b.a).get(j.access$getCurrentPlayIdx$p(this.b.a));
            d0.emoticonView.loadEmoticon(emoticonViewParam0, null);
        }
        catch(Exception unused_ex) {
        }
    }
}

