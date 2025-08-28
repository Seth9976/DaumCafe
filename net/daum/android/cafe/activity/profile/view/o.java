package net.daum.android.cafe.activity.profile.view;

import net.daum.android.cafe.activity.photo.GetPhotoDialog.Item;

public abstract class o {
    public static final int[] a;

    static {
        int[] arr_v = new int[GetPhotoDialog.Item.values().length];
        o.a = arr_v;
        try {
            arr_v[GetPhotoDialog.Item.PICK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            o.a[GetPhotoDialog.Item.DELETE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

