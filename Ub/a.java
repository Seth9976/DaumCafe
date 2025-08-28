package ub;

import kotlin.Metadata;
import okhttp3.B0;
import re.b;
import re.f;
import re.k;
import re.n;
import re.o;
import re.p;
import re.s;
import v7.N;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\"\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\nH\'J\"\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\r\u001A\u00020\u00062\b\b\u0001\u0010\u000E\u001A\u00020\u000FH\'J,\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\n2\b\b\u0001\u0010\u000E\u001A\u00020\u000FH\'J\"\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\nH\'J\"\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0015\u001A\u00020\u000FH\'J\"\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\u0006H\'¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/service/ArticleDraftApi;", "", "loadDraftList", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/activity/write/article/data/dto/LoadDraftListResult;", "grpid", "", "loadDraft", "Lnet/daum/android/cafe/activity/write/article/data/dto/LoadDraftResult;", "draftId", "", "postDraft", "Lnet/daum/android/cafe/activity/write/article/data/dto/PostDraftResult;", "grpId", "draftForm", "Lokhttp3/RequestBody;", "modifyDraft", "reUploadDraft", "Lnet/daum/android/cafe/model/RequestResult;", "deleteDrafts", "Lnet/daum/android/cafe/activity/write/article/data/dto/DeleteDraftsResult;", "idsForDelete", "deleteDraft", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface a {
    @b("v1/article/draft/{grpid}/{draftId}")
    N deleteDraft(@s("grpid") String arg1, @s("draftId") String arg2);

    @k({"Content-Type: application/json"})
    @o("v1/article/draft/{grpid}/deletes")
    N deleteDrafts(@s("grpid") String arg1, @re.a B0 arg2);

    @f("v1/article/draft/{grpid}/{draftId}")
    N loadDraft(@s("grpid") String arg1, @s("draftId") long arg2);

    @f("v1/article/draft/{grpid}")
    N loadDraftList(@s("grpid") String arg1);

    @k({"Content-Type: application/json"})
    @p("v1/article/draft/{grpid}/{draftId}")
    N modifyDraft(@s("grpid") String arg1, @s("draftId") long arg2, @re.a B0 arg3);

    @k({"Content-Type: application/json"})
    @o("v1/article/draft/{grpId}")
    N postDraft(@s("grpId") String arg1, @re.a B0 arg2);

    @n("v1/article/draft/{grpid}/{draftId}/re-upload")
    N reUploadDraft(@s("grpid") String arg1, @s("draftId") long arg2);
}

