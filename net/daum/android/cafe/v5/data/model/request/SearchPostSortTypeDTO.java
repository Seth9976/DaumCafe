package net.daum.android.cafe.v5.data.model.request;

import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.m;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "", "<init>", "(Ljava/lang/String;I)V", "ACCURACY", "RECENCY", "RECOMMEND", "COMMENT", "TIMELY", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class SearchPostSortTypeDTO extends Enum {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)SearchPostSortTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    private static final a $ENTRIES;
    private static final SearchPostSortTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final enum SearchPostSortTypeDTO ACCURACY;
    public static final enum SearchPostSortTypeDTO COMMENT;
    public static final Companion Companion;
    public static final enum SearchPostSortTypeDTO RECENCY;
    public static final enum SearchPostSortTypeDTO RECOMMEND;
    public static final enum SearchPostSortTypeDTO TIMELY;

    private static final SearchPostSortTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        SearchPostSortTypeDTO.ACCURACY = new SearchPostSortTypeDTO("ACCURACY", 0);
        SearchPostSortTypeDTO.RECENCY = new SearchPostSortTypeDTO("RECENCY", 1);
        SearchPostSortTypeDTO.RECOMMEND = new SearchPostSortTypeDTO("RECOMMEND", 2);
        SearchPostSortTypeDTO.COMMENT = new SearchPostSortTypeDTO("COMMENT", 3);
        SearchPostSortTypeDTO.TIMELY = new SearchPostSortTypeDTO("TIMELY", 4);
        SearchPostSortTypeDTO[] arr_searchPostSortTypeDTO = {SearchPostSortTypeDTO.ACCURACY, SearchPostSortTypeDTO.RECENCY, SearchPostSortTypeDTO.RECOMMEND, SearchPostSortTypeDTO.COMMENT, SearchPostSortTypeDTO.TIMELY};
        SearchPostSortTypeDTO.$VALUES = arr_searchPostSortTypeDTO;
        SearchPostSortTypeDTO.$ENTRIES = new EnumEntriesList(arr_searchPostSortTypeDTO);
        SearchPostSortTypeDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(5);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(a0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(a0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(a0);
                break;
            }
        }
        SearchPostSortTypeDTO.$cachedSerializer$delegate = l0;
    }

    private SearchPostSortTypeDTO(String s, int v) {
        super(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.request.SearchPostSortTypeDTO", SearchPostSortTypeDTO.values());
    }

    public static a getEntries() {
        return SearchPostSortTypeDTO.$ENTRIES;
    }

    public static SearchPostSortTypeDTO valueOf(String s) {
        return (SearchPostSortTypeDTO)Enum.valueOf(SearchPostSortTypeDTO.class, s);
    }

    public static SearchPostSortTypeDTO[] values() {
        return (SearchPostSortTypeDTO[])SearchPostSortTypeDTO.$VALUES.clone();
    }
}

