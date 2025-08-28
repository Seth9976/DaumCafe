package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import androidx.recyclerview.widget.c0;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.adpater.ImageGridArticleListAdapter.ItemType;

public final class g extends c0 {
    public final ImageGridArticleFragment a;

    public g(ImageGridArticleFragment imageGridArticleFragment0) {
        this.a = imageGridArticleFragment0;
        super();
    }

    @Override  // androidx.recyclerview.widget.c0
    public int getSpanSize(int v) {
        int v1 = this.a.u.getItemViewType(v);
        int v2 = f.$EnumSwitchMapping$0[ImageGridArticleListAdapter.ItemType.Companion.getType(v1).ordinal()];
        return v2 == 1 || v2 == 2 || v2 == 3 ? 2 : 1;
    }
}

