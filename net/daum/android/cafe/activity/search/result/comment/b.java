package net.daum.android.cafe.activity.search.result.comment;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafeCommentSearchFilter.SortOrder.values().length];
        try {
            arr_v[OcafeCommentSearchFilter.SortOrder.Accuracy.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeCommentSearchFilter.SortOrder.Recency.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

