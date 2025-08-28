package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import net.daum.android.cafe.v5.domain.model.PostStatusModel;

public abstract class r {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[PostStatusModel.values().length];
        try {
            arr_v[PostStatusModel.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostStatusModel.TEMPORARY_RESTRICTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostStatusModel.ADMIN_DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostStatusModel.DELETED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        r.$EnumSwitchMapping$0 = arr_v;
    }
}

