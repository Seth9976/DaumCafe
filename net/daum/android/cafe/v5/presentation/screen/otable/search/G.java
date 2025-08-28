package net.daum.android.cafe.v5.presentation.screen.otable.search;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafePostSearchFilter.SearchRange.values().length];
        try {
            arr_v[OcafePostSearchFilter.SearchRange.TitleAndContent.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafePostSearchFilter.SearchRange.Title.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

