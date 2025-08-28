package net.daum.android.cafe.v5.presentation.screen.otable.search;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.data.model.request.SearchPostResultTypeDTO;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001A\u00020\u000BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafePostSearchFilter$SearchRange;", "", "descRes", "", "<init>", "(Ljava/lang/String;II)V", "getDescRes", "()I", "TitleAndContent", "Title", "toRequest", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafePostSearchFilter.SearchRange extends Enum {
    private static final a $ENTRIES;
    private static final OcafePostSearchFilter.SearchRange[] $VALUES;
    public static final enum OcafePostSearchFilter.SearchRange Title;
    public static final enum OcafePostSearchFilter.SearchRange TitleAndContent;
    private final int descRes;

    private static final OcafePostSearchFilter.SearchRange[] $values() [...] // Inlined contents

    static {
        OcafePostSearchFilter.SearchRange.TitleAndContent = new OcafePostSearchFilter.SearchRange("TitleAndContent", 0, Z0.OtableSearchFragment_range_post_title_and_content);
        OcafePostSearchFilter.SearchRange.Title = new OcafePostSearchFilter.SearchRange("Title", 1, Z0.OtableSearchFragment_range_post_title);
        OcafePostSearchFilter.SearchRange[] arr_ocafePostSearchFilter$SearchRange = {OcafePostSearchFilter.SearchRange.TitleAndContent, OcafePostSearchFilter.SearchRange.Title};
        OcafePostSearchFilter.SearchRange.$VALUES = arr_ocafePostSearchFilter$SearchRange;
        A.checkNotNullParameter(arr_ocafePostSearchFilter$SearchRange, "entries");
        OcafePostSearchFilter.SearchRange.$ENTRIES = new EnumEntriesList(arr_ocafePostSearchFilter$SearchRange);
    }

    private OcafePostSearchFilter.SearchRange(String s, int v, int v1) {
        super(s, v);
        this.descRes = v1;
    }

    public final int getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return OcafePostSearchFilter.SearchRange.$ENTRIES;
    }

    public final SearchPostResultTypeDTO toRequest() {
        switch(g.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SearchPostResultTypeDTO.TITLE_CONTENT;
            }
            case 2: {
                return SearchPostResultTypeDTO.POST_TITLE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static OcafePostSearchFilter.SearchRange valueOf(String s) {
        return (OcafePostSearchFilter.SearchRange)Enum.valueOf(OcafePostSearchFilter.SearchRange.class, s);
    }

    public static OcafePostSearchFilter.SearchRange[] values() {
        return (OcafePostSearchFilter.SearchRange[])OcafePostSearchFilter.SearchRange.$VALUES.clone();
    }
}

