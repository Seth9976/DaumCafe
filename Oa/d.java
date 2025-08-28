package oa;

import net.daum.android.cafe.activity.myfeed.subscribe.adapter.SubscribeAdapter.ViewType;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SubscribeAdapter.ViewType.values().length];
        try {
            arr_v[SubscribeAdapter.ViewType.CONTENT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeAdapter.ViewType.AD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeAdapter.ViewType.AD_PLACEHOLDER.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeAdapter.ViewType.POPULAR.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeAdapter.ViewType.POPULAR_PLACEHOLDER.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

