package ub;

import kotlin.Metadata;
import okhttp3.B0;
import re.a;
import re.f;
import re.k;
import re.o;
import re.p;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\u001A\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u00032\n\b\u0001\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\'J,\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\f\u001A\u00020\u0006H\'J,\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\f\u001A\u00020\u0006H\'J\u0018\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0011\u001A\u00020\u0012H\'J\u0018\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0011\u001A\u00020\u0012H\'¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/service/ArticlePostApi;", "", "getBoardInfo", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/activity/write/article/data/dto/BoardInfoWithTemplate;", "grpcode", "", "fldid", "getBoardsList", "Lnet/daum/android/cafe/model/Boards;", "getArticleForModify", "Lnet/daum/android/cafe/activity/write/article/data/dto/ArticleForModify;", "dataid", "getMemoArticleForUpdate", "Lnet/daum/android/cafe/model/ArticleForUpdate;", "post", "Lnet/daum/android/cafe/model/Article;", "postForm", "Lokhttp3/RequestBody;", "modify", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface b {
    @f("v5/article/premodify/{grpcode}/{fldid}/{dataid}")
    N getArticleForModify(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3);

    @f("v2/article/write/{grpcode}")
    N getBoardInfo(@s("grpcode") String arg1, @t("fldid") String arg2);

    @f("v2/folders/{grpcode}")
    N getBoardsList(@s("grpcode") String arg1);

    @f("v4/article/premodify/{grpcode}/{fldid}/{dataid}")
    N getMemoArticleForUpdate(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3);

    @k({"Content-Type: application/json", "Referer: /internal_write"})
    @p("v2/article")
    N modify(@a B0 arg1);

    @k({"Content-Type: application/json", "Referer: /internal_write"})
    @o("v2/article")
    N post(@a B0 arg1);
}

