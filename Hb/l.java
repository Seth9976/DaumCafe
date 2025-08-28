package Hb;

import java.util.Map;
import kotlin.Metadata;
import re.f;
import re.o;
import re.s;
import re.t;
import re.u;
import v7.N;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\"\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J.\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\u0014\b\u0001\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH\'J,\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\r\u001A\u00020\u00062\b\b\u0001\u0010\u000E\u001A\u00020\u0006H\'¨\u0006\u000FÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/JoinApi;", "", "joinForm", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/join/Join;", "grpcode", "", "joinQuizAnswer", "joinSubmit", "params", "", "joinAllowDeny", "Lnet/daum/android/cafe/model/RequestResult;", "status", "userid", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface l {
    @o("v1/manage/joinwaiters/{grpcode}/{status}")
    N joinAllowDeny(@s("grpcode") String arg1, @s("status") String arg2, @t("userids") String arg3);

    @f("v1/cafejoin/{grpcode}")
    N joinForm(@s("grpcode") String arg1);

    @f("v1/cafejoin/quizcheck/{grpcode}")
    N joinQuizAnswer(@s("grpcode") String arg1, @t("joinQuizAnswer") String arg2);

    @o("v1/cafejoin/member/{grpcode}")
    N joinSubmit(@s("grpcode") String arg1, @u Map arg2);
}

