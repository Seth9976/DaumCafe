package net.daum.android.cafe.activity.search.result.post;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IntegratedPostSearchFilter.SortOrder.values().length];
        try {
            arr_v[IntegratedPostSearchFilter.SortOrder.Accuracy.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedPostSearchFilter.SortOrder.Recommend.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedPostSearchFilter.SortOrder.Comment.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedPostSearchFilter.SortOrder.Timely.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
    }
}

