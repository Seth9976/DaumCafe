package ma;

import kotlin.Metadata;
import net.daum.android.cafe.model.bookmark.AddTagRequest;
import okhttp3.B0;
import re.b;
import re.f;
import re.o;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\t\u001A\u00020\bH\'J\u0018\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\f\u001A\u00020\rH\'J\"\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u000F\u001A\u00020\u00102\b\b\u0003\u0010\u0011\u001A\u00020\u0006H\'J\u000E\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u0003H\'J\u000E\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u0003H\'J\u0018\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0018\u001A\u00020\u0019H\'J\u0018\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\f\u001A\u00020\rH\'¨\u0006\u001BÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/repository/BookmarkApi;", "", "getListTagedBookmarks", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/bookmark/ListBookmarksResult;", "tagId", "", "pageNo", "", "noOfRowsPerPage", "removePinBookmark", "Lnet/daum/android/cafe/model/RequestResult;", "bookmarkId", "", "deleteBookmarks", "requestBody", "Lokhttp3/RequestBody;", "action", "deleteBookmarksArticleDeleted", "Lnet/daum/android/cafe/model/bookmark/DeletedRequestResult;", "getListTags", "Lnet/daum/android/cafe/model/bookmark/ListTagsResult;", "addTagToBookmark", "Lnet/daum/android/cafe/model/bookmark/TagBookmarkResult;", "addTagRequest", "Lnet/daum/android/cafe/model/bookmark/AddTagRequest;", "addPinBookmark", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface a {
    @o("v1/bookmarks/{bookmarkId}/pins")
    N addPinBookmark(@s("bookmarkId") long arg1);

    @o("v1/tags")
    N addTagToBookmark(@re.a AddTagRequest arg1);

    @o("v1/bookmarks")
    N deleteBookmarks(@re.a B0 arg1, @t("action") String arg2);

    static N deleteBookmarks$default(a a0, B0 b00, String s, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteBookmarks");
        }
        if((v & 2) != 0) {
            s = "remove";
        }
        return a0.deleteBookmarks(b00, s);
    }

    @b("v1/bookmarks/deleted")
    N deleteBookmarksArticleDeleted();

    @f("v1/bookmarks")
    N getListTagedBookmarks(@t("tagId") String arg1, @t("pageNo") int arg2, @t("noOfRowsPerPage") int arg3);

    @f("v1/tags")
    N getListTags();

    @b("v1/bookmarks/{bookmarkId}/pins")
    N removePinBookmark(@s("bookmarkId") long arg1);
}

