package Hb;

import kotlin.Metadata;
import re.f;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J^\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\u00062\b\b\u0001\u0010\n\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\u00062\b\b\u0001\u0010\f\u001A\u00020\u00062\b\b\u0001\u0010\r\u001A\u00020\u000E2\b\b\u0001\u0010\u000F\u001A\u00020\u000E2\b\b\u0003\u0010\u0010\u001A\u00020\u000EH\'J3\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\u00062\n\b\u0001\u0010\u0012\u001A\u0004\u0018\u00010\u000EH\'¢\u0006\u0002\u0010\u0013J^\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\t\u001A\u00020\u00062\b\b\u0003\u0010\u0015\u001A\u00020\u00062\b\b\u0001\u0010\u0016\u001A\u00020\u00062\b\b\u0003\u0010\u0017\u001A\u00020\u00062\b\b\u0001\u0010\u0018\u001A\u00020\u00062\b\b\u0001\u0010\r\u001A\u00020\u000E2\b\b\u0003\u0010\u0010\u001A\u00020\u000EH\'¨\u0006\u001AÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/ArticleListApi;", "", "getBoardsList", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/Boards;", "grpcode", "", "getArticleList", "Lnet/daum/android/cafe/model/Articles;", "fldid", "firstBbsDepth", "lastBbsDepth", "uniNoti", "pageNum", "", "prevPage", "size", "getMemoList", "lastMemoId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lio/reactivex/Single;", "getArticlesFromBoard", "query", "headContent", "searchType", "sortType", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface c {
    public static final b Companion = null;
    public static final int SIZE = 20;

    static {
        c.Companion = b.a;
    }

    @f("v2/articles/{grpcode}/{fldid}")
    N getArticleList(@s("grpcode") String arg1, @s("fldid") String arg2, @t("firstbbsdepth") String arg3, @t("lastbbsdepth") String arg4, @t("uniNoti") String arg5, @t("page") int arg6, @t("prev_page") int arg7, @t("listnum") int arg8);

    static N getArticleList$default(c c0, String s, String s1, String s2, String s3, String s4, int v, int v1, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getArticleList");
        }
        return (v3 & 0x80) == 0 ? c0.getArticleList(s, s1, s2, s3, s4, v, v1, v2) : c0.getArticleList(s, s1, s2, s3, s4, v, v1, 20);
    }

    @f("v1/search/articles/{grpcode}/{fldid}")
    N getArticlesFromBoard(@s("grpcode") String arg1, @s("fldid") String arg2, @t("query") String arg3, @t("head") String arg4, @t("item") String arg5, @t("sorttype") String arg6, @t("pagenum") int arg7, @t("listnum") int arg8);

    static N getArticlesFromBoard$default(c c0, String s, String s1, String s2, String s3, String s4, String s5, int v, int v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getArticlesFromBoard");
        }
        String s6 = (v2 & 4) == 0 ? s2 : "";
        String s7 = (v2 & 16) == 0 ? s4 : "head";
        return (v2 & 0x80) == 0 ? c0.getArticlesFromBoard(s, s1, s6, s3, s7, s5, v, v1) : c0.getArticlesFromBoard(s, s1, s6, s3, s7, s5, v, 20);
    }

    @f("v2/folders/{grpcode}")
    N getBoardsList(@s("grpcode") String arg1);

    @f("v1/articles/{grpcode}/{fldid}")
    N getMemoList(@s("grpcode") String arg1, @s("fldid") String arg2, @t("lastmemoid") Integer arg3);
}

