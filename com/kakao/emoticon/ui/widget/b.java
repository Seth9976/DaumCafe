package com.kakao.emoticon.ui.widget;

import B6.e;
import Q6.d;
import android.view.View;
import androidx.recyclerview.widget.z1;
import com.kakao.emoticon.model.EmoticonViewParam;
import kotlin.jvm.internal.A;

public final class b extends z1 {
    public final EmoticonView b;
    public final c c;

    public b(c c0, View view0) {
        A.checkNotNullParameter(view0, "itemView");
        this.c = c0;
        super(view0);
        View view1 = view0.findViewById(e.emoticon_icon);
        A.checkNotNullExpressionValue(view1, "itemView.findViewById(R.id.emoticon_icon)");
        this.b = (EmoticonView)view1;
    }

    public final void bind(d d0) {
        A.checkNotNullParameter(d0, "itemResource");
        EmoticonViewParam emoticonViewParam0 = d.convertToEmoticonParam(d0, c.access$getEmoticon$p(this.c).getVersion(), c.access$getEmoticon$p(this.c).getItemSubType());
        this.b.loadThumbnail(emoticonViewParam0, null);
        a a0 = new a(this, emoticonViewParam0);
        this.itemView.setOnClickListener(a0);
    }
}

