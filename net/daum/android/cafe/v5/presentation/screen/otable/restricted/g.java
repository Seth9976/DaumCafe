package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.PROFILE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[TableRestrictedType.values().length];
        try {
            arr_v1[TableRestrictedType.TEMPORARY_RESTRICTED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[TableRestrictedType.ADMIN_DELETED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[TableRestrictedType.DELETED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$1 = arr_v1;
    }
}

