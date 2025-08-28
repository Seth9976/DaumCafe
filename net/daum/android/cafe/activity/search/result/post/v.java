package net.daum.android.cafe.activity.search.result.post;

import net.daum.android.cafe.v5.domain.model.SearchResultTypeModel;

public abstract class v {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SearchResultTypeModel.values().length];
        try {
            arr_v[SearchResultTypeModel.CAFE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchResultTypeModel.TABLE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchResultTypeModel.ALL.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        v.$EnumSwitchMapping$0 = arr_v;
    }
}

