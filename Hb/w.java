package Hb;

import java.util.Map;
import kotlin.Metadata;
import re.f;
import re.i;
import re.o;
import re.s;
import re.t;
import re.u;
import v7.N;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0088\u0001\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\b\u001A\u00020\u00062\u0014\b\u0001\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0001\u0010\u000B\u001A\u00020\u00062\b\b\u0001\u0010\f\u001A\u00020\u00062\b\b\u0001\u0010\r\u001A\u00020\u00062\b\b\u0001\u0010\u000E\u001A\u00020\u00062\b\b\u0001\u0010\u000F\u001A\u00020\u00062\b\b\u0001\u0010\u0010\u001A\u00020\u00062\b\b\u0001\u0010\u0011\u001A\u00020\u0006H\'J\u0018\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0014\u001A\u00020\u0006H\'J,\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\b\u001A\u00020\u0006H\'J6\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\b\u001A\u00020\u00062\b\b\u0001\u0010\u0019\u001A\u00020\u001AH\'J,\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\b\u001A\u00020\u0006H\'J,\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\b\u001A\u00020\u0006H\'¨\u0006\u001DÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/PageViewApi;", "", "getArticle", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/Article;", "grpcode", "", "fldid", "dataid", "params", "", "fontPath", "fontWeight", "titleFontSize", "articleFontSize", "commentFontSize", "imageSize", "skinType", "loadBookmarkState", "Lnet/daum/android/cafe/model/bookmark/BookmarkExistResult;", "permLink", "deleteArticle", "Lnet/daum/android/cafe/model/Articles;", "deleteComment", "Lnet/daum/android/cafe/model/Comments;", "seqid", "", "getMemoArticles", "getComments", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface w {
    @o("v2/article/delete/{grpcode}/{fldid}/{dataid}")
    N deleteArticle(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3);

    @o("v1/comment/delete")
    N deleteComment(@t("grpcode") String arg1, @t("fldid") String arg2, @t("dataid") String arg3, @t("seqid") int arg4);

    @f("v1/hybrid/{grpcode}/{fldid}/{dataid}")
    N getArticle(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3, @u Map arg4, @i("X-CAFEAPP-FONTURL") String arg5, @i("X-CAFEAPP-FONTWEIGHT") String arg6, @i("X-CAFEAPP-TITLE-FONTSIZE") String arg7, @i("X-CAFEAPP-ARTICLE-FONTSIZE") String arg8, @i("X-CAFEAPP-COMMENT-FONTSIZE") String arg9, @i("X-CAFEAPP-IMAGESIZE") String arg10, @i("X-CAFEAPP-SKINTYPE") String arg11);

    @f("v2/comment/{grpcode}/{fldid}/{dataid}?rcnt=20")
    N getComments(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3);

    @f("v1/memo/{grpcode}/{fldid}/{dataid}?rcnt=20")
    N getMemoArticles(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3);

    @f("v1/bookmarked")
    N loadBookmarkState(@t("permLink") String arg1);
}

