package net.daum.android.cafe.activity.search.result.name;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IntegratedNameSearchFilter.SearchTarget.values().length];
        try {
            arr_v[IntegratedNameSearchFilter.SearchTarget.All.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedNameSearchFilter.SearchTarget.Cafe.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedNameSearchFilter.SearchTarget.Table.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

