package net.daum.android.cafe.activity.select.fragment.adapter.type;

public abstract class j {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CafeAndTableSelectAdapter.ItemType.values().length];
        try {
            arr_v[CafeAndTableSelectAdapter.ItemType.Label.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeAndTableSelectAdapter.ItemType.Cafe.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeAndTableSelectAdapter.ItemType.Otable.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

