package net.daum.android.cafe.v5.presentation.screen.otable.post;

import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public abstract class u {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[WriterSuspendStatus.values().length];
        try {
            arr_v[WriterSuspendStatus.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WriterSuspendStatus.SUSPENDED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        u.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[CommentInputStatus.values().length];
        try {
            arr_v1[CommentInputStatus.CLOSED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[CommentInputStatus.OPEN.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        u.$EnumSwitchMapping$1 = arr_v1;
    }
}

