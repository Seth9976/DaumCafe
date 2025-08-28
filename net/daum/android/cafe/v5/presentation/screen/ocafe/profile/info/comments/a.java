package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import net.daum.android.cafe.v5.domain.model.CommentStatusModel;

public abstract class a {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CommentStatusModel.values().length];
        try {
            arr_v[CommentStatusModel.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentStatusModel.TEMPORARY_RESTRICTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentStatusModel.ADMIN_DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentStatusModel.DELETED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$0 = arr_v;
    }
}

