package net.daum.android.cafe.activity.image;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Mode.values().length];
        try {
            arr_v[Mode.GALLERY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.TABLE_COMMENTS.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.COMMENTS.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

