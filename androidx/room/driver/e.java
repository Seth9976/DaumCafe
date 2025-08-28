package androidx.room.driver;

import androidx.room.Transactor.SQLiteTransactionType;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Transactor.SQLiteTransactionType.values().length];
        try {
            arr_v[Transactor.SQLiteTransactionType.DEFERRED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Transactor.SQLiteTransactionType.IMMEDIATE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Transactor.SQLiteTransactionType.EXCLUSIVE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
    }
}

