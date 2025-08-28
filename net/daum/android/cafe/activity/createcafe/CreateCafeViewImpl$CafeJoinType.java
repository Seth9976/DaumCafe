package net.daum.android.cafe.activity.createcafe;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001A\u00020\u0003H\u0016R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/createcafe/CreateCafeViewImpl$CafeJoinType;", "", "str", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "JOIN_DIRECT", "JOIN_CONFIRM", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreateCafeViewImpl.CafeJoinType extends Enum {
    private static final a $ENTRIES;
    private static final CreateCafeViewImpl.CafeJoinType[] $VALUES;
    public static final enum CreateCafeViewImpl.CafeJoinType JOIN_CONFIRM;
    public static final enum CreateCafeViewImpl.CafeJoinType JOIN_DIRECT;
    private final String str;

    private static final CreateCafeViewImpl.CafeJoinType[] $values() [...] // Inlined contents

    static {
        CreateCafeViewImpl.CafeJoinType.JOIN_DIRECT = new CreateCafeViewImpl.CafeJoinType("JOIN_DIRECT", 0, "D");
        CreateCafeViewImpl.CafeJoinType.JOIN_CONFIRM = new CreateCafeViewImpl.CafeJoinType("JOIN_CONFIRM", 1, "A");
        CreateCafeViewImpl.CafeJoinType[] arr_createCafeViewImpl$CafeJoinType = {CreateCafeViewImpl.CafeJoinType.JOIN_DIRECT, CreateCafeViewImpl.CafeJoinType.JOIN_CONFIRM};
        CreateCafeViewImpl.CafeJoinType.$VALUES = arr_createCafeViewImpl$CafeJoinType;
        A.checkNotNullParameter(arr_createCafeViewImpl$CafeJoinType, "entries");
        CreateCafeViewImpl.CafeJoinType.$ENTRIES = new EnumEntriesList(arr_createCafeViewImpl$CafeJoinType);
    }

    private CreateCafeViewImpl.CafeJoinType(String s, int v, String s1) {
        super(s, v);
        this.str = s1;
    }

    public static a getEntries() {
        return CreateCafeViewImpl.CafeJoinType.$ENTRIES;
    }

    @Override
    public String toString() {
        return this.str;
    }

    public static CreateCafeViewImpl.CafeJoinType valueOf(String s) {
        return (CreateCafeViewImpl.CafeJoinType)Enum.valueOf(CreateCafeViewImpl.CafeJoinType.class, s);
    }

    public static CreateCafeViewImpl.CafeJoinType[] values() {
        return (CreateCafeViewImpl.CafeJoinType[])CreateCafeViewImpl.CafeJoinType.$VALUES.clone();
    }
}

