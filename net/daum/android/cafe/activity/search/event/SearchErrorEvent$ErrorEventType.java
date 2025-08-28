package net.daum.android.cafe.activity.search.event;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/search/event/SearchErrorEvent$ErrorEventType;", "", "<init>", "(Ljava/lang/String;I)V", "RequestLogin", "LoginSuccess", "RequestVerification", "DismisssVerifiaction", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchErrorEvent.ErrorEventType extends Enum {
    private static final a $ENTRIES;
    private static final SearchErrorEvent.ErrorEventType[] $VALUES;
    public static final enum SearchErrorEvent.ErrorEventType DismisssVerifiaction;
    public static final enum SearchErrorEvent.ErrorEventType LoginSuccess;
    public static final enum SearchErrorEvent.ErrorEventType RequestLogin;
    public static final enum SearchErrorEvent.ErrorEventType RequestVerification;

    private static final SearchErrorEvent.ErrorEventType[] $values() [...] // Inlined contents

    static {
        SearchErrorEvent.ErrorEventType.RequestLogin = new SearchErrorEvent.ErrorEventType("RequestLogin", 0);
        SearchErrorEvent.ErrorEventType.LoginSuccess = new SearchErrorEvent.ErrorEventType("LoginSuccess", 1);
        SearchErrorEvent.ErrorEventType.RequestVerification = new SearchErrorEvent.ErrorEventType("RequestVerification", 2);
        SearchErrorEvent.ErrorEventType.DismisssVerifiaction = new SearchErrorEvent.ErrorEventType("DismisssVerifiaction", 3);
        SearchErrorEvent.ErrorEventType[] arr_searchErrorEvent$ErrorEventType = {SearchErrorEvent.ErrorEventType.RequestLogin, SearchErrorEvent.ErrorEventType.LoginSuccess, SearchErrorEvent.ErrorEventType.RequestVerification, SearchErrorEvent.ErrorEventType.DismisssVerifiaction};
        SearchErrorEvent.ErrorEventType.$VALUES = arr_searchErrorEvent$ErrorEventType;
        A.checkNotNullParameter(arr_searchErrorEvent$ErrorEventType, "entries");
        SearchErrorEvent.ErrorEventType.$ENTRIES = new EnumEntriesList(arr_searchErrorEvent$ErrorEventType);
    }

    private SearchErrorEvent.ErrorEventType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchErrorEvent.ErrorEventType.$ENTRIES;
    }

    public static SearchErrorEvent.ErrorEventType valueOf(String s) {
        return (SearchErrorEvent.ErrorEventType)Enum.valueOf(SearchErrorEvent.ErrorEventType.class, s);
    }

    public static SearchErrorEvent.ErrorEventType[] values() {
        return (SearchErrorEvent.ErrorEventType[])SearchErrorEvent.ErrorEventType.$VALUES.clone();
    }
}

