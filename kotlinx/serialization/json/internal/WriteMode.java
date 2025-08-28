package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\f\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0010\u0010\u0002\u001A\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001A\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lkotlinx/serialization/json/internal/WriteMode;", "", "begin", "", "end", "(Ljava/lang/String;ICC)V", "OBJ", "LIST", "MAP", "POLY_OBJ", "kotlinx-serialization-json"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class WriteMode extends Enum {
    private static final a $ENTRIES;
    private static final WriteMode[] $VALUES;
    public static final enum WriteMode LIST;
    public static final enum WriteMode MAP;
    public static final enum WriteMode OBJ;
    public static final enum WriteMode POLY_OBJ;
    public final char begin;
    public final char end;

    private static final WriteMode[] $values() [...] // Inlined contents

    static {
        WriteMode.OBJ = new WriteMode("OBJ", 0, '{', '}');
        WriteMode.LIST = new WriteMode("LIST", 1, '[', ']');
        WriteMode.MAP = new WriteMode("MAP", 2, '{', '}');
        WriteMode.POLY_OBJ = new WriteMode("POLY_OBJ", 3, '[', ']');
        WriteMode[] arr_writeMode = {WriteMode.OBJ, WriteMode.LIST, WriteMode.MAP, WriteMode.POLY_OBJ};
        WriteMode.$VALUES = arr_writeMode;
        A.checkNotNullParameter(arr_writeMode, "entries");
        WriteMode.$ENTRIES = new EnumEntriesList(arr_writeMode);
    }

    private WriteMode(String s, int v, char c, char c1) {
        super(s, v);
        this.begin = c;
        this.end = c1;
    }

    public static a getEntries() {
        return WriteMode.$ENTRIES;
    }

    public static WriteMode valueOf(String s) {
        return (WriteMode)Enum.valueOf(WriteMode.class, s);
    }

    public static WriteMode[] values() {
        return (WriteMode[])WriteMode.$VALUES.clone();
    }
}

