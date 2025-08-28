package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.PostStatus;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[PostStatus.values().length];
        try {
            arr_v[PostStatus.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostStatus.TEMPORARY_RESTRICTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostStatus.ADMIN_DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostStatus.DELETED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

