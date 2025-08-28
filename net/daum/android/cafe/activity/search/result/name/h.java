package net.daum.android.cafe.activity.search.result.name;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IntegratedNameSearchFilter.SortOrder.values().length];
        try {
            arr_v[IntegratedNameSearchFilter.SortOrder.Accuracy.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedNameSearchFilter.SortOrder.Ranking.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IntegratedNameSearchFilter.SortOrder.Members.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

