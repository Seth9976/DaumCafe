package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[TableRestrictedType.values().length];
        try {
            arr_v[TableRestrictedType.TEMPORARY_RESTRICTED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TableRestrictedType.ADMIN_DELETED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TableRestrictedType.DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

