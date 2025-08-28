package net.daum.android.cafe.activity.cafe.home.edit;

import net.daum.android.cafe.activity.photo.GetPhotoDialog.Item;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[GetPhotoDialog.Item.values().length];
        try {
            arr_v[GetPhotoDialog.Item.PICK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[GetPhotoDialog.Item.DELETE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

