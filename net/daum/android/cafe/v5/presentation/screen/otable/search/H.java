package net.daum.android.cafe.v5.presentation.screen.otable.search;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafePostSearchFilter.SortOrder.values().length];
        try {
            arr_v[OcafePostSearchFilter.SortOrder.Accuracy.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafePostSearchFilter.SortOrder.Latest.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafePostSearchFilter.SortOrder.CommentCount.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafePostSearchFilter.SortOrder.RecommendCount.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

