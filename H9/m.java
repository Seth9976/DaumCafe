package h9;

import net.daum.android.cafe.activity.cafe.articlelist.adapter.BoardNoticeListAdapter.ItemType;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[BoardNoticeListAdapter.ItemType.values().length];
        try {
            arr_v[BoardNoticeListAdapter.ItemType.NoticeHeaderArticle.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardNoticeListAdapter.ItemType.NoticeArticle.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardNoticeListAdapter.ItemType.NoticeMemo.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

