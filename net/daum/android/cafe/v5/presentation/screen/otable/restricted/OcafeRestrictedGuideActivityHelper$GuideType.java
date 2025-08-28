package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/restricted/OcafeRestrictedGuideActivityHelper$GuideType;", "", "url", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "TEMP_RESTRICTED", "ADMIN_DELETED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeRestrictedGuideActivityHelper.GuideType extends Enum {
    private static final a $ENTRIES;
    private static final OcafeRestrictedGuideActivityHelper.GuideType[] $VALUES;
    public static final enum OcafeRestrictedGuideActivityHelper.GuideType ADMIN_DELETED;
    public static final enum OcafeRestrictedGuideActivityHelper.GuideType TEMP_RESTRICTED;
    private final String url;

    private static final OcafeRestrictedGuideActivityHelper.GuideType[] $values() [...] // Inlined contents

    static {
        OcafeRestrictedGuideActivityHelper.GuideType.TEMP_RESTRICTED = new OcafeRestrictedGuideActivityHelper.GuideType("TEMP_RESTRICTED", 0, "https://cs.daum.net/redbell/right/libelProcess.html");
        OcafeRestrictedGuideActivityHelper.GuideType.ADMIN_DELETED = new OcafeRestrictedGuideActivityHelper.GuideType("ADMIN_DELETED", 1, "https://top.cafe.daum.net/_c21_/guide?for=restriction_rule");
        OcafeRestrictedGuideActivityHelper.GuideType[] arr_ocafeRestrictedGuideActivityHelper$GuideType = {OcafeRestrictedGuideActivityHelper.GuideType.TEMP_RESTRICTED, OcafeRestrictedGuideActivityHelper.GuideType.ADMIN_DELETED};
        OcafeRestrictedGuideActivityHelper.GuideType.$VALUES = arr_ocafeRestrictedGuideActivityHelper$GuideType;
        A.checkNotNullParameter(arr_ocafeRestrictedGuideActivityHelper$GuideType, "entries");
        OcafeRestrictedGuideActivityHelper.GuideType.$ENTRIES = new EnumEntriesList(arr_ocafeRestrictedGuideActivityHelper$GuideType);
    }

    private OcafeRestrictedGuideActivityHelper.GuideType(String s, int v, String s1) {
        super(s, v);
        this.url = s1;
    }

    public static a getEntries() {
        return OcafeRestrictedGuideActivityHelper.GuideType.$ENTRIES;
    }

    public final String getUrl() {
        return this.url;
    }

    public static OcafeRestrictedGuideActivityHelper.GuideType valueOf(String s) {
        return (OcafeRestrictedGuideActivityHelper.GuideType)Enum.valueOf(OcafeRestrictedGuideActivityHelper.GuideType.class, s);
    }

    public static OcafeRestrictedGuideActivityHelper.GuideType[] values() {
        return (OcafeRestrictedGuideActivityHelper.GuideType[])OcafeRestrictedGuideActivityHelper.GuideType.$VALUES.clone();
    }
}

