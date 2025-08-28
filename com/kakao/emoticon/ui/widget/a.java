package com.kakao.emoticon.ui.widget;

import android.view.View;
import com.kakao.emoticon.model.EmoticonViewParam;
import kotlin.jvm.internal.A;

public final class a extends U6.a {
    public final b c;
    public final EmoticonViewParam d;

    public a(b b0, EmoticonViewParam emoticonViewParam0) {
        this.c = b0;
        this.d = emoticonViewParam0;
        super();
    }

    @Override  // U6.a
    public void onDoubleClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        c.access$getEmoticonClickListener$p(this.c.c).onEmoticonDoubleClick(this.d);
    }

    @Override  // U6.a
    public void onSingleClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        c.access$getEmoticonClickListener$p(this.c.c).onEmoticonClick(this.d);
    }
}

