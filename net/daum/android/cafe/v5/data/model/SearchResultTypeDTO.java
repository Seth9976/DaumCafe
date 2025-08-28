package net.daum.android.cafe.v5.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SearchResultTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "TABLE", "ALL", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchResultTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchResultTypeDTO.ALL", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ALL extends SearchResultTypeDTO {
        public ALL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchResultTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public SearchResultTypeModel toModel() {
            return SearchResultTypeModel.ALL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchResultTypeDTO.CAFE", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE extends SearchResultTypeDTO {
        public CAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchResultTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public SearchResultTypeModel toModel() {
            return SearchResultTypeModel.CAFE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchResultTypeDTO.TABLE", "Lnet/daum/android/cafe/v5/data/model/SearchResultTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TABLE extends SearchResultTypeDTO {
        public TABLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.SearchResultTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public SearchResultTypeModel toModel() {
            return SearchResultTypeModel.TABLE;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final SearchResultTypeDTO[] $VALUES;
    public static final enum SearchResultTypeDTO ALL;
    public static final enum SearchResultTypeDTO CAFE;
    public static final enum SearchResultTypeDTO TABLE;

    private static final SearchResultTypeDTO[] $values() [...] // Inlined contents

    static {
        SearchResultTypeDTO.CAFE = new CAFE("CAFE", 0);
        SearchResultTypeDTO.TABLE = new TABLE("TABLE", 1);
        SearchResultTypeDTO.ALL = new ALL("ALL", 2);
        SearchResultTypeDTO[] arr_searchResultTypeDTO = {SearchResultTypeDTO.CAFE, SearchResultTypeDTO.TABLE, SearchResultTypeDTO.ALL};
        SearchResultTypeDTO.$VALUES = arr_searchResultTypeDTO;
        A.checkNotNullParameter(arr_searchResultTypeDTO, "entries");
        SearchResultTypeDTO.$ENTRIES = new EnumEntriesList(arr_searchResultTypeDTO);
    }

    private SearchResultTypeDTO(String s, int v) {
        super(s, v);
    }

    public SearchResultTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return SearchResultTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static SearchResultTypeDTO valueOf(String s) {
        return (SearchResultTypeDTO)Enum.valueOf(SearchResultTypeDTO.class, s);
    }

    public static SearchResultTypeDTO[] values() {
        return (SearchResultTypeDTO[])SearchResultTypeDTO.$VALUES.clone();
    }
}

