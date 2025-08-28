package Hb;

import kotlin.Metadata;
import re.f;
import re.o;
import re.t;
import v7.N;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000E\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J$\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\n\b\u0003\u0010\t\u001A\u0004\u0018\u00010\bH\'J,\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\f\u001A\u00020\b2\b\b\u0001\u0010\r\u001A\u00020\b2\b\b\u0001\u0010\u000E\u001A\u00020\bH\'J6\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\f\u001A\u00020\b2\b\b\u0001\u0010\r\u001A\u00020\b2\b\b\u0001\u0010\u000E\u001A\u00020\b2\b\b\u0001\u0010\u0011\u001A\u00020\bH\'¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/InterestArticleApi;", "", "getInterestCafeList", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/interest/InterestCafeList;", "getInterestArticleList", "Lnet/daum/android/cafe/model/interest/InterestArticleListResult;", "grpid", "", "pivotId", "getInterestArticleState", "Lnet/daum/android/cafe/model/interest/InterestArticleResult;", "grpcode", "fldid", "dataid", "switchInterestArticleState", "Lnet/daum/android/cafe/model/RequestResult;", "turn", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface k {
    @f("v1/interest/article/list")
    N getInterestArticleList(@t("grpid") String arg1, @t("pivotId") String arg2);

    static N getInterestArticleList$default(k k0, String s, String s1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInterestArticleList");
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        return k0.getInterestArticleList(s, s1);
    }

    @f("v1/interest/article")
    N getInterestArticleState(@t("grpcode") String arg1, @t("fldid") String arg2, @t("dataid") String arg3);

    @f("v1/interest/article/cafe/list")
    N getInterestCafeList();

    @o("v1/interest/article")
    N switchInterestArticleState(@t("grpcode") String arg1, @t("fldid") String arg2, @t("dataid") String arg3, @t("turn") String arg4);
}

