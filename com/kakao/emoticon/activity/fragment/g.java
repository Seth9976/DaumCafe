package com.kakao.emoticon.activity.fragment;

import E6.f;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.z1;

public final class g implements f {
    public final EmoticonEditFragment a;

    public g(EmoticonEditFragment emoticonEditFragment0) {
        super();
        this.a = emoticonEditFragment0;
    }

    @Override  // E6.f
    public void onStartDrag(z1 z10) {
        if(z10 != null) {
            o0 o00 = this.a.c;
            if(o00 != null) {
                o00.startDrag(z10);
            }
        }
    }
}

