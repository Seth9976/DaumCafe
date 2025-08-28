package Cc;

import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.model.request.SearchCommentSortTypeDTO;
import net.daum.android.cafe.v5.data.model.request.SearchPostResultTypeDTO;
import net.daum.android.cafe.v5.data.model.request.SearchPostSortTypeDTO;
import net.daum.android.cafe.v5.data.model.request.SearchTargetDTO;
import re.f;
import re.t;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JQ\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\t\u001A\u00020\n2\b\b\u0001\u0010\u000B\u001A\u00020\f2\b\b\u0001\u0010\r\u001A\u00020\u000E2\n\b\u0001\u0010\u000F\u001A\u0004\u0018\u00010\u0010H\'¢\u0006\u0002\u0010\u0011JG\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\t\u001A\u00020\u00142\b\b\u0001\u0010\u000B\u001A\u00020\f2\b\b\u0001\u0010\r\u001A\u00020\u000E2\n\b\u0001\u0010\u000F\u001A\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0005\u001A\u00020\u0006H\'¢\u0006\u0002\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/network/OcafeSearchApi;", "", "searchPosts", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchPostResultDTO;", "postType", "Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;", "searchType", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;", "sortType", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "query", "", "page", "", "tableId", "", "(Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;Ljava/lang/String;ILjava/lang/Long;)Lkotlinx/coroutines/flow/Flow;", "searchComments", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentResultDTO;", "Lnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;", "(Lnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;Ljava/lang/String;ILjava/lang/Long;Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;)Lkotlinx/coroutines/flow/Flow;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface e {
    @f("sh/search/comments")
    h searchComments(@t("sortType") SearchCommentSortTypeDTO arg1, @t("query") String arg2, @t("page") int arg3, @t("tableId") Long arg4, @t("postType") SearchTargetDTO arg5);

    static h searchComments$default(e e0, SearchCommentSortTypeDTO searchCommentSortTypeDTO0, String s, int v, Long long0, SearchTargetDTO searchTargetDTO0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchComments");
        }
        if((v1 & 16) != 0) {
            searchTargetDTO0 = SearchTargetDTO.TABLE;
        }
        return e0.searchComments(searchCommentSortTypeDTO0, s, v, long0, searchTargetDTO0);
    }

    @f("sh/search/posts")
    h searchPosts(@t("postType") SearchTargetDTO arg1, @t("searchType") SearchPostResultTypeDTO arg2, @t("sortType") SearchPostSortTypeDTO arg3, @t("query") String arg4, @t("page") int arg5, @t("tableId") Long arg6);
}

