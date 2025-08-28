package net.daum.android.cafe.activity.search.result.error;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.error.CafeErrorCodeModel.MSEARCH_FORBIDDEN;
import net.daum.android.cafe.v5.domain.model.error.CafeErrorCodeModel.MSEARCH_FORBIDDEN_ADULT;
import net.daum.android.cafe.v5.domain.model.error.CafeErrorCodeModel.MSEARCH_REALNAMEFAIL;
import net.daum.android.cafe.v5.domain.model.error.CafeErrorCodeModel.NETWORK_ERROR;
import net.daum.android.cafe.v5.domain.model.error.CafeErrorCodeModel.UNKNOWN;
import net.daum.android.cafe.v5.domain.model.error.CafeErrorCodeModel;
import net.daum.android.cafe.v5.presentation.base.e;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "Lnet/daum/android/cafe/v5/presentation/base/CafeErrorCodeAcceptor$AcceptErrorType;", "", "errorCode", "Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;)V", "getErrorCode", "()Lnet/daum/android/cafe/v5/domain/model/error/CafeErrorCodeModel;", "SearchForbidden", "SearchRealNameFail", "SearchForbiddenAdult", "NetworkError", "Unknown", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchResultErrorAcceptor.ErrorType extends Enum implements e {
    private static final a $ENTRIES;
    private static final SearchResultErrorAcceptor.ErrorType[] $VALUES;
    public static final enum SearchResultErrorAcceptor.ErrorType NetworkError;
    public static final enum SearchResultErrorAcceptor.ErrorType SearchForbidden;
    public static final enum SearchResultErrorAcceptor.ErrorType SearchForbiddenAdult;
    public static final enum SearchResultErrorAcceptor.ErrorType SearchRealNameFail;
    public static final enum SearchResultErrorAcceptor.ErrorType Unknown;
    private final CafeErrorCodeModel errorCode;

    private static final SearchResultErrorAcceptor.ErrorType[] $values() [...] // Inlined contents

    static {
        SearchResultErrorAcceptor.ErrorType.SearchForbidden = new SearchResultErrorAcceptor.ErrorType("SearchForbidden", 0, MSEARCH_FORBIDDEN.INSTANCE);
        SearchResultErrorAcceptor.ErrorType.SearchRealNameFail = new SearchResultErrorAcceptor.ErrorType("SearchRealNameFail", 1, MSEARCH_REALNAMEFAIL.INSTANCE);
        SearchResultErrorAcceptor.ErrorType.SearchForbiddenAdult = new SearchResultErrorAcceptor.ErrorType("SearchForbiddenAdult", 2, MSEARCH_FORBIDDEN_ADULT.INSTANCE);
        SearchResultErrorAcceptor.ErrorType.NetworkError = new SearchResultErrorAcceptor.ErrorType("NetworkError", 3, NETWORK_ERROR.INSTANCE);
        SearchResultErrorAcceptor.ErrorType.Unknown = new SearchResultErrorAcceptor.ErrorType("Unknown", 4, UNKNOWN.INSTANCE);
        SearchResultErrorAcceptor.ErrorType[] arr_searchResultErrorAcceptor$ErrorType = {SearchResultErrorAcceptor.ErrorType.SearchForbidden, SearchResultErrorAcceptor.ErrorType.SearchRealNameFail, SearchResultErrorAcceptor.ErrorType.SearchForbiddenAdult, SearchResultErrorAcceptor.ErrorType.NetworkError, SearchResultErrorAcceptor.ErrorType.Unknown};
        SearchResultErrorAcceptor.ErrorType.$VALUES = arr_searchResultErrorAcceptor$ErrorType;
        A.checkNotNullParameter(arr_searchResultErrorAcceptor$ErrorType, "entries");
        SearchResultErrorAcceptor.ErrorType.$ENTRIES = new EnumEntriesList(arr_searchResultErrorAcceptor$ErrorType);
    }

    private SearchResultErrorAcceptor.ErrorType(String s, int v, CafeErrorCodeModel cafeErrorCodeModel0) {
        super(s, v);
        this.errorCode = cafeErrorCodeModel0;
    }

    public static a getEntries() {
        return SearchResultErrorAcceptor.ErrorType.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.e
    public CafeErrorCodeModel getErrorCode() {
        return this.errorCode;
    }

    public static SearchResultErrorAcceptor.ErrorType valueOf(String s) {
        return (SearchResultErrorAcceptor.ErrorType)Enum.valueOf(SearchResultErrorAcceptor.ErrorType.class, s);
    }

    public static SearchResultErrorAcceptor.ErrorType[] values() {
        return (SearchResultErrorAcceptor.ErrorType[])SearchResultErrorAcceptor.ErrorType.$VALUES.clone();
    }
}

