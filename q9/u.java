package Q9;

import net.daum.android.cafe.activity.comment.adapter.CommentsAdapter.ItemType;

public abstract class u {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CommentsAdapter.ItemType.values().length];
        try {
            arr_v[CommentsAdapter.ItemType.BLOCK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentsAdapter.ItemType.COMMENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CommentsAdapter.ItemType.READ_UP_TO_HERE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        u.$EnumSwitchMapping$0 = arr_v;
    }
}

