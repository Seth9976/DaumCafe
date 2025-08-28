package Hb;

import kotlin.Metadata;
import re.f;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001A\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001A\u00020\bH\'¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/SearchApi;", "", "getSuggestsFromQuery", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/cafesearch/SuggestResult;", "q", "", "limit", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface z {
    @f("v1/suggest")
    N getSuggestsFromQuery(@t("q") String arg1, @t("limit") int arg2);
}

