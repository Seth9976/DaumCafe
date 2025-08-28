package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import kotlin.jvm.internal.s;

public final class q {
    public q(s s0) {
        super();
    }

    public final RecentNoticeListAdapter.ItemType getType(int v) {
        RecentNoticeListAdapter.ItemType[] arr_recentNoticeListAdapter$ItemType = RecentNoticeListAdapter.ItemType.values();
        for(int v1 = 0; v1 < arr_recentNoticeListAdapter$ItemType.length; ++v1) {
            RecentNoticeListAdapter.ItemType recentNoticeListAdapter$ItemType0 = arr_recentNoticeListAdapter$ItemType[v1];
            if(recentNoticeListAdapter$ItemType0.ordinal() == v) {
                return recentNoticeListAdapter$ItemType0;
            }
        }
        return RecentNoticeListAdapter.ItemType.PlaceHolder;
    }
}

