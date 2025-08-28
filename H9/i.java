package h9;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.cafe.articlelist.adapter.BoardNoticeListAdapter.ItemType;

public final class i {
    public i(s s0) {
        super();
    }

    public final BoardNoticeListAdapter.ItemType getType(int v) {
        for(Object object0: BoardNoticeListAdapter.ItemType.getEntries()) {
            BoardNoticeListAdapter.ItemType boardNoticeListAdapter$ItemType0 = (BoardNoticeListAdapter.ItemType)object0;
            if(boardNoticeListAdapter$ItemType0.ordinal() == v) {
                return boardNoticeListAdapter$ItemType0;
            }
            if(false) {
                break;
            }
        }
        return BoardNoticeListAdapter.ItemType.NoticeArticle;
    }
}

