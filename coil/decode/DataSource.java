package coil.decode;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcoil/decode/DataSource;", "", "(Ljava/lang/String;I)V", "MEMORY_CACHE", "MEMORY", "DISK", "NETWORK", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DataSource extends Enum {
    private static final a $ENTRIES;
    private static final DataSource[] $VALUES;
    public static final enum DataSource DISK;
    public static final enum DataSource MEMORY;
    public static final enum DataSource MEMORY_CACHE;
    public static final enum DataSource NETWORK;

    private static final DataSource[] $values() [...] // Inlined contents

    static {
        DataSource.MEMORY_CACHE = new DataSource("MEMORY_CACHE", 0);
        DataSource.MEMORY = new DataSource("MEMORY", 1);
        DataSource.DISK = new DataSource("DISK", 2);
        DataSource.NETWORK = new DataSource("NETWORK", 3);
        DataSource[] arr_dataSource = {DataSource.MEMORY_CACHE, DataSource.MEMORY, DataSource.DISK, DataSource.NETWORK};
        DataSource.$VALUES = arr_dataSource;
        A.checkNotNullParameter(arr_dataSource, "entries");
        DataSource.$ENTRIES = new EnumEntriesList(arr_dataSource);
    }

    private DataSource(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DataSource.$ENTRIES;
    }

    public static DataSource valueOf(String s) {
        return (DataSource)Enum.valueOf(DataSource.class, s);
    }

    public static DataSource[] values() {
        return (DataSource[])DataSource.$VALUES.clone();
    }
}

