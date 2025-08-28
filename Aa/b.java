package aa;

import kotlin.Metadata;
import re.f;
import re.o;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000E\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J,\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\t\u001A\u00020\b2\b\b\u0001\u0010\n\u001A\u00020\bH\'¨\u0006\u000BÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/activity/createcafe/CreateCafeApi;", "", "checkProvisionAgree", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/create/CreatorCheckResult;", "createCafe", "Lnet/daum/android/cafe/model/create/CreateResult;", "grpDode", "", "cafeName", "joinType", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface b {
    @f("v1/provision")
    N checkProvisionAgree();

    @o("v1/generate/{grpCode}")
    N createCafe(@s("grpCode") String arg1, @t("grpname") String arg2, @t("jointype") String arg3);
}

