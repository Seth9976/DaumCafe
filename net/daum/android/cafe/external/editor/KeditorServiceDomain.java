package net.daum.android.cafe.external.editor;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/external/editor/KeditorServiceDomain;", "", "domain", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDomain", "()Ljava/lang/String;", "CAFE", "TABLE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KeditorServiceDomain extends Enum {
    private static final a $ENTRIES;
    private static final KeditorServiceDomain[] $VALUES;
    public static final enum KeditorServiceDomain CAFE;
    public static final enum KeditorServiceDomain TABLE;
    private final String domain;

    private static final KeditorServiceDomain[] $values() [...] // Inlined contents

    static {
        KeditorServiceDomain.CAFE = new KeditorServiceDomain("CAFE", 0, "cafe.daum.net");
        KeditorServiceDomain.TABLE = new KeditorServiceDomain("TABLE", 1, "table.cafe.daum.net");
        KeditorServiceDomain[] arr_keditorServiceDomain = {KeditorServiceDomain.CAFE, KeditorServiceDomain.TABLE};
        KeditorServiceDomain.$VALUES = arr_keditorServiceDomain;
        A.checkNotNullParameter(arr_keditorServiceDomain, "entries");
        KeditorServiceDomain.$ENTRIES = new EnumEntriesList(arr_keditorServiceDomain);
    }

    private KeditorServiceDomain(String s, int v, String s1) {
        super(s, v);
        this.domain = s1;
    }

    public final String getDomain() {
        return this.domain;
    }

    public static a getEntries() {
        return KeditorServiceDomain.$ENTRIES;
    }

    public static KeditorServiceDomain valueOf(String s) {
        return (KeditorServiceDomain)Enum.valueOf(KeditorServiceDomain.class, s);
    }

    public static KeditorServiceDomain[] values() {
        return (KeditorServiceDomain[])KeditorServiceDomain.$VALUES.clone();
    }
}

