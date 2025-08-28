package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/room/Transactor$SQLiteTransactionType", "", "Landroidx/room/Transactor$SQLiteTransactionType;", "<init>", "(Ljava/lang/String;I)V", "DEFERRED", "IMMEDIATE", "EXCLUSIVE", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class Transactor.SQLiteTransactionType extends Enum {
    private static final a $ENTRIES;
    private static final Transactor.SQLiteTransactionType[] $VALUES;
    public static final enum Transactor.SQLiteTransactionType DEFERRED;
    public static final enum Transactor.SQLiteTransactionType EXCLUSIVE;
    public static final enum Transactor.SQLiteTransactionType IMMEDIATE;

    private static final Transactor.SQLiteTransactionType[] $values() [...] // Inlined contents

    static {
        Transactor.SQLiteTransactionType.DEFERRED = new Transactor.SQLiteTransactionType("DEFERRED", 0);
        Transactor.SQLiteTransactionType.IMMEDIATE = new Transactor.SQLiteTransactionType("IMMEDIATE", 1);
        Transactor.SQLiteTransactionType.EXCLUSIVE = new Transactor.SQLiteTransactionType("EXCLUSIVE", 2);
        Transactor.SQLiteTransactionType[] arr_transactor$SQLiteTransactionType = {Transactor.SQLiteTransactionType.DEFERRED, Transactor.SQLiteTransactionType.IMMEDIATE, Transactor.SQLiteTransactionType.EXCLUSIVE};
        Transactor.SQLiteTransactionType.$VALUES = arr_transactor$SQLiteTransactionType;
        A.checkNotNullParameter(arr_transactor$SQLiteTransactionType, "entries");
        Transactor.SQLiteTransactionType.$ENTRIES = new EnumEntriesList(arr_transactor$SQLiteTransactionType);
    }

    private Transactor.SQLiteTransactionType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Transactor.SQLiteTransactionType.$ENTRIES;
    }

    public static Transactor.SQLiteTransactionType valueOf(String s) {
        return (Transactor.SQLiteTransactionType)Enum.valueOf(Transactor.SQLiteTransactionType.class, s);
    }

    public static Transactor.SQLiteTransactionType[] values() {
        return (Transactor.SQLiteTransactionType[])Transactor.SQLiteTransactionType.$VALUES.clone();
    }
}

