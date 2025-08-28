package ub;

import kotlin.Metadata;
import re.f;
import re.t;
import retrofit2.h;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/service/OpengraphLoaderApi;", "", "getLinkInfo", "Lretrofit2/Call;", "Lnet/daum/android/cafe/model/LinkInfoModel;", "url", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface e {
    @f("v1/link/info")
    h getLinkInfo(@t("url") String arg1);
}

