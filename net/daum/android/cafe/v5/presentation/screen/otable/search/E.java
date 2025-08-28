package net.daum.android.cafe.v5.presentation.screen.otable.search;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafeCommentSearchFilter.SortOrder.values().length];
        try {
            arr_v[OcafeCommentSearchFilter.SortOrder.Accuracy.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeCommentSearchFilter.SortOrder.Latest.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeCommentSearchFilter.SortOrder.RecommendCount.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
    }
}

