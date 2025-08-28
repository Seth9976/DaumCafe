package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/room/Index$Order", "", "Landroidx/room/Index$Order;", "<init>", "(Ljava/lang/String;I)V", "ASC", "DESC", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class Index.Order extends Enum {
    private static final a $ENTRIES;
    private static final Index.Order[] $VALUES;
    public static final enum Index.Order ASC;
    public static final enum Index.Order DESC;

    private static final Index.Order[] $values() [...] // Inlined contents

    static {
        Index.Order.ASC = new Index.Order("ASC", 0);
        Index.Order.DESC = new Index.Order("DESC", 1);
        Index.Order[] arr_index$Order = {Index.Order.ASC, Index.Order.DESC};
        Index.Order.$VALUES = arr_index$Order;
        A.checkNotNullParameter(arr_index$Order, "entries");
        Index.Order.$ENTRIES = new EnumEntriesList(arr_index$Order);
    }

    private Index.Order(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Index.Order.$ENTRIES;
    }

    public static Index.Order valueOf(String s) {
        return (Index.Order)Enum.valueOf(Index.Order.class, s);
    }

    public static Index.Order[] values() {
        return (Index.Order[])Index.Order.$VALUES.clone();
    }
}

