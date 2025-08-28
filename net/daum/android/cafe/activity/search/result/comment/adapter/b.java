package net.daum.android.cafe.activity.search.result.comment.adapter;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SearchCommentResultAdapter.Type.values().length];
        try {
            arr_v[SearchCommentResultAdapter.Type.Comment.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchCommentResultAdapter.Type.Loading.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchCommentResultAdapter.Type.MoreLoading.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

