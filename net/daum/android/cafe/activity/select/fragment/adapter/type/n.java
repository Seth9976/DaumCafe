package net.daum.android.cafe.activity.select.fragment.adapter.type;

import net.daum.android.cafe.activity.select.fragment.adapter.viewholder.HolderType;

public abstract class n {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[HolderType.values().length];
        try {
            arr_v[HolderType.Header.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[HolderType.HeaderEnd.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[HolderType.BoardGroup.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[HolderType.BoardSeperator.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        n.$EnumSwitchMapping$0 = arr_v;
    }
}

