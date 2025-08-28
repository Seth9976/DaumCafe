package F9;

import net.daum.android.cafe.activity.cafe.search.content.list.SearchType;

public abstract class k {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SearchType.values().length];
        try {
            arr_v[SearchType.BOARD_ARTICLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchType.BOARD_COMMENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchType.MEMO_ARTICLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchType.MEMO_COMMENT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k.$EnumSwitchMapping$0 = arr_v;
    }
}

