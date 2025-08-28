package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "TABLE", "ALL", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchResultTypeModel extends Enum implements a {
    private static final kotlin.enums.a $ENTRIES;
    private static final SearchResultTypeModel[] $VALUES;
    public static final enum SearchResultTypeModel ALL;
    public static final enum SearchResultTypeModel CAFE;
    public static final enum SearchResultTypeModel TABLE;

    private static final SearchResultTypeModel[] $values() [...] // Inlined contents

    static {
        SearchResultTypeModel.CAFE = new SearchResultTypeModel("CAFE", 0);
        SearchResultTypeModel.TABLE = new SearchResultTypeModel("TABLE", 1);
        SearchResultTypeModel.ALL = new SearchResultTypeModel("ALL", 2);
        SearchResultTypeModel[] arr_searchResultTypeModel = {SearchResultTypeModel.CAFE, SearchResultTypeModel.TABLE, SearchResultTypeModel.ALL};
        SearchResultTypeModel.$VALUES = arr_searchResultTypeModel;
        A.checkNotNullParameter(arr_searchResultTypeModel, "entries");
        SearchResultTypeModel.$ENTRIES = new EnumEntriesList(arr_searchResultTypeModel);
    }

    private SearchResultTypeModel(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return SearchResultTypeModel.$ENTRIES;
    }

    public static SearchResultTypeModel valueOf(String s) {
        return (SearchResultTypeModel)Enum.valueOf(SearchResultTypeModel.class, s);
    }

    public static SearchResultTypeModel[] values() {
        return (SearchResultTypeModel[])SearchResultTypeModel.$VALUES.clone();
    }
}

