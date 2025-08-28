package kotlin.io.encoding;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/io/encoding/Base64$PaddingOption;", "", "<init>", "(Ljava/lang/String;I)V", "PRESENT", "ABSENT", "PRESENT_OPTIONAL", "ABSENT_OPTIONAL", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Base64.PaddingOption extends Enum {
    private static final a $ENTRIES;
    private static final Base64.PaddingOption[] $VALUES;
    public static final enum Base64.PaddingOption ABSENT;
    public static final enum Base64.PaddingOption ABSENT_OPTIONAL;
    public static final enum Base64.PaddingOption PRESENT;
    public static final enum Base64.PaddingOption PRESENT_OPTIONAL;

    private static final Base64.PaddingOption[] $values() [...] // Inlined contents

    static {
        Base64.PaddingOption.PRESENT = new Base64.PaddingOption("PRESENT", 0);
        Base64.PaddingOption.ABSENT = new Base64.PaddingOption("ABSENT", 1);
        Base64.PaddingOption.PRESENT_OPTIONAL = new Base64.PaddingOption("PRESENT_OPTIONAL", 2);
        Base64.PaddingOption.ABSENT_OPTIONAL = new Base64.PaddingOption("ABSENT_OPTIONAL", 3);
        Base64.PaddingOption[] arr_base64$PaddingOption = {Base64.PaddingOption.PRESENT, Base64.PaddingOption.ABSENT, Base64.PaddingOption.PRESENT_OPTIONAL, Base64.PaddingOption.ABSENT_OPTIONAL};
        Base64.PaddingOption.$VALUES = arr_base64$PaddingOption;
        A.checkNotNullParameter(arr_base64$PaddingOption, "entries");
        Base64.PaddingOption.$ENTRIES = new EnumEntriesList(arr_base64$PaddingOption);
    }

    private Base64.PaddingOption(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Base64.PaddingOption.$ENTRIES;
    }

    public static Base64.PaddingOption valueOf(String s) {
        return (Base64.PaddingOption)Enum.valueOf(Base64.PaddingOption.class, s);
    }

    public static Base64.PaddingOption[] values() {
        return (Base64.PaddingOption[])Base64.PaddingOption.$VALUES.clone();
    }
}

