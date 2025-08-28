package net.daum.android.cafe.activity.cafe.home.tabs.recent;

public abstract class u {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[RecentNoticeListAdapter.ItemType.values().length];
        try {
            arr_v[RecentNoticeListAdapter.ItemType.NoticeHeader.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[RecentNoticeListAdapter.ItemType.Notice.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        u.$EnumSwitchMapping$0 = arr_v;
    }
}

