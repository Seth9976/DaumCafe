package net.daum.android.cafe.v5.presentation.screen.otable.post;

public abstract class z0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CommentInputStatus.values().length];
        try {
            arr_v[CommentInputStatus.OPEN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentInputStatus.CLOSED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        z0.$EnumSwitchMapping$0 = arr_v;
    }
}

