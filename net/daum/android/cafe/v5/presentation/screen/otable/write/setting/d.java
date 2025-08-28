package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import net.daum.android.cafe.v5.presentation.model.TableType;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[TableType.values().length];
        try {
            arr_v[TableType.Public.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TableType.Personal.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TableType.Certified.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

