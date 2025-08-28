package h9;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.cafe.articlelist.adapter.BoardArticleListAdapter.ItemType;

public final class e {
    public e(s s0) {
        super();
    }

    public final BoardArticleListAdapter.ItemType getType(int v) {
        BoardArticleListAdapter.ItemType[] arr_boardArticleListAdapter$ItemType = BoardArticleListAdapter.ItemType.values();
        for(int v1 = 0; v1 < arr_boardArticleListAdapter$ItemType.length; ++v1) {
            BoardArticleListAdapter.ItemType boardArticleListAdapter$ItemType0 = arr_boardArticleListAdapter$ItemType[v1];
            if(boardArticleListAdapter$ItemType0.ordinal() == v) {
                return boardArticleListAdapter$ItemType0;
            }
        }
        return BoardArticleListAdapter.ItemType.Article;
    }
}

