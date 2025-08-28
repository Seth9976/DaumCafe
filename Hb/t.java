package Hb;

import kotlin.Metadata;
import re.f;
import re.o;
import re.s;
import v7.N;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\b\u001A\u00020\u0006H\'J\u0018\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\n\u001A\u00020\u0006H\'J\u000E\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\f0\u0003H\'J,\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u000E\u001A\u00020\u00062\b\b\u0001\u0010\u000F\u001A\u00020\u0006H\'J6\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u000E\u001A\u00020\u00062\b\b\u0001\u0010\u0011\u001A\u00020\u00062\b\b\u0001\u0010\u000F\u001A\u00020\u0006H\'¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/MyHomeApi;", "", "insertFavoriteCafe", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/RequestResult;", "grpcode", "", "deleteFavoriteCafe", "grpid", "modifyFavoriteCafe", "grpdis", "getFriendList", "Lnet/daum/android/cafe/model/FollowingUsers;", "insertFollowingUser", "userid", "isCnt", "modifyFollowingUser", "notiyn", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface t {
    @o("v2/favorite/cafe/delete/{grpid}")
    N deleteFavoriteCafe(@s("grpid") String arg1);

    @f("v2/follow/followings")
    N getFriendList();

    @o("v1/favorite/cafe/insert/{grpcode}")
    N insertFavoriteCafe(@s("grpcode") String arg1);

    @o("v1/follow/following/add/{grpcode}/{userid}")
    N insertFollowingUser(@s("grpcode") String arg1, @s("userid") String arg2, @re.t("isCnt") String arg3);

    @o("v1/favorite/cafe/modify")
    N modifyFavoriteCafe(@re.t("grpids") String arg1);

    @o("v1/follow/following/notify/{grpcode}/{userid}")
    N modifyFollowingUser(@s("grpcode") String arg1, @s("userid") String arg2, @re.t("notiyn") String arg3, @re.t("isCnt") String arg4);
}

