package net.daum.android.cafe.activity.search.result.post;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IntegratedPostSearchFilter.SearchTarget.values().length];
        try {
            arr_v[IntegratedPostSearchFilter.SearchTarget.All.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedPostSearchFilter.SearchTarget.Cafe.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedPostSearchFilter.SearchTarget.Table.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

