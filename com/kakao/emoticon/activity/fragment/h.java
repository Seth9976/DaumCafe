package com.kakao.emoticon.activity.fragment;

import android.view.View.OnClickListener;
import android.view.View;

public final class h implements View.OnClickListener {
    public final EmoticonEditFragment b;

    public h(EmoticonEditFragment emoticonEditFragment0) {
        super();
        this.b = emoticonEditFragment0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        EmoticonEditFragment.access$hiddenItems(this.b);
    }
}

