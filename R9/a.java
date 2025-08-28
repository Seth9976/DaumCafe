package r9;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.adpater.ImageGridArticleListAdapter.ItemType;

public final class a {
    public a(s s0) {
        super();
    }

    public final ImageGridArticleListAdapter.ItemType getType(int v) {
        ImageGridArticleListAdapter.ItemType[] arr_imageGridArticleListAdapter$ItemType = ImageGridArticleListAdapter.ItemType.values();
        for(int v1 = 0; v1 < arr_imageGridArticleListAdapter$ItemType.length; ++v1) {
            ImageGridArticleListAdapter.ItemType imageGridArticleListAdapter$ItemType0 = arr_imageGridArticleListAdapter$ItemType[v1];
            if(imageGridArticleListAdapter$ItemType0.ordinal() == v) {
                return imageGridArticleListAdapter$ItemType0;
            }
        }
        return ImageGridArticleListAdapter.ItemType.Article;
    }
}

