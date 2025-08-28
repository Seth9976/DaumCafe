package Hb;

import kotlin.Metadata;
import re.b;
import re.f;
import re.t;
import v7.N;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\'J0\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\b\u001A\u00020\u00062\n\b\u0003\u0010\t\u001A\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\'J0\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\f\u001A\u00020\u00062\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001A\u0004\u0018\u00010\u0006H\'J0\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\f\u001A\u00020\u00062\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001A\u0004\u0018\u00010\u0006H\'J\u0018\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000F0\u00032\b\b\u0001\u0010\f\u001A\u00020\u0006H\'J\u000E\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00110\u0003H\'¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/MyFeedApi;", "", "getMyFeedList", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/myfeed/MyFeedResult;", "lastFeedId", "", "getMyFeedListByCategory", "category", "keyword", "getNewFeedCount", "Lnet/daum/android/cafe/model/myfeed/NewFeedCountResult;", "feedId", "getNewFeedCountObservable", "delete", "Lnet/daum/android/cafe/model/RequestResult;", "getPopularCategoryArticleList", "Lnet/daum/android/cafe/model/popular/category/PopularCategoryArticleResult;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface s {
    @b("v1/myfeed/{feedId}")
    N delete(@re.s("feedId") String arg1);

    @f("v2/myfeed/all")
    N getMyFeedList(@t("lastFeedId") String arg1);

    static N getMyFeedList$default(s s0, String s1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyFeedList");
        }
        if((v & 1) != 0) {
            s1 = null;
        }
        return s0.getMyFeedList(s1);
    }

    @f("v2/myfeed/category/{category}")
    N getMyFeedListByCategory(@re.s("category") String arg1, @t("keyword") String arg2, @t("lastFeedId") String arg3);

    static N getMyFeedListByCategory$default(s s0, String s1, String s2, String s3, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyFeedListByCategory");
        }
        if((v & 2) != 0) {
            s2 = null;
        }
        if((v & 4) != 0) {
            s3 = null;
        }
        return s0.getMyFeedListByCategory(s1, s2, s3);
    }

    @f("v1/myfeed/newFeedCount")
    N getNewFeedCount(@t("feedId") String arg1, @t("category") String arg2, @t("keyword") String arg3);

    static N getNewFeedCount$default(s s0, String s1, String s2, String s3, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNewFeedCount");
        }
        if((v & 2) != 0) {
            s2 = null;
        }
        if((v & 4) != 0) {
            s3 = null;
        }
        return s0.getNewFeedCount(s1, s2, s3);
    }

    @f("v1/myfeed/newFeedCount")
    N getNewFeedCountObservable(@t("feedId") String arg1, @t("category") String arg2, @t("keyword") String arg3);

    static N getNewFeedCountObservable$default(s s0, String s1, String s2, String s3, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNewFeedCountObservable");
        }
        if((v & 2) != 0) {
            s2 = null;
        }
        if((v & 4) != 0) {
            s3 = null;
        }
        return s0.getNewFeedCountObservable(s1, s2, s3);
    }

    @f("v2/popular/category/articles")
    N getPopularCategoryArticleList();
}

