package androidx.sqlite.db.framework;

public abstract class i {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.values().length];
        try {
            arr_v[FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CONFIGURE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CREATE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_UPGRADE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_DOWNGRADE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_OPEN.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
    }
}

