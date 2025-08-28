package androidx.room;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[RoomDatabase.JournalMode.values().length];
        try {
            arr_v[RoomDatabase.JournalMode.TRUNCATE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

