package com.kakao.emoticon.ui.widget;

import android.widget.TextView;
import com.kakao.digitalitem.image.lib.C;
import com.kakao.digitalitem.image.lib.b;
import com.kakao.digitalitem.image.lib.s;

public final class p implements C, s {
    public final TextView a;

    public p(TextView textView0) {
        this.a = textView0;
        super();
    }

    @Override  // com.kakao.digitalitem.image.lib.s
    public void onIndexChange(b b0, int v) {
        TextView textView0 = this.a;
        if(textView0 != null && textView0.isShown()) {
            textView0.postInvalidate();
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.C
    public void onPrepared() {
        TextView textView0 = this.a;
        if(textView0 != null) {
            if(textView0.getLayerType() != 1) {
                textView0.setTextKeepState(textView0.getText());
            }
            textView0.postInvalidate();
        }
    }
}

