package com.kakao.emoticon.activity.fragment;

import O6.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;

public final class d extends k1 {
    public final EmoticonDownloadFragment a;

    public d(EmoticonDownloadFragment emoticonDownloadFragment0) {
        this.a = emoticonDownloadFragment0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        super.onScrolled(recyclerView0, v, v1);
        int v2 = recyclerView0.computeVerticalScrollOffset();
        EmoticonDownloadFragment emoticonDownloadFragment0 = this.a;
        if(v2 <= 0) {
            e e0 = EmoticonDownloadFragment.access$getBinding$p(emoticonDownloadFragment0);
            A.checkNotNullExpressionValue(e0.swipeLayout, "binding.swipeLayout");
            e0.swipeLayout.setEnabled(true);
            EmoticonDownloadFragment.access$getBinding$p(emoticonDownloadFragment0).swipeLayout.setDragRefresh(true);
            return;
        }
        e e1 = EmoticonDownloadFragment.access$getBinding$p(emoticonDownloadFragment0);
        A.checkNotNullExpressionValue(e1.swipeLayout, "binding.swipeLayout");
        e1.swipeLayout.setEnabled(false);
        EmoticonDownloadFragment.access$getBinding$p(emoticonDownloadFragment0).swipeLayout.setDragRefresh(false);
    }
}

