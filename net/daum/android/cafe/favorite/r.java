package net.daum.android.cafe.favorite;

import kotlin.Metadata;
import re.o;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001A\u0004\u0018\u00010\u0006H\'J&\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\n\u001A\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\'J2\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001A\u0004\u0018\u00010\u0006H\'¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteApi;", "", "insertFavoriteBoard", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/RequestResult;", "grpcode", "", "fldid", "notiyn", "deleteFavoriteBoard", "grpId", "modifyFavoriteBoard", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface r {
    @o("v2/favorite/folder/delete/{grpid}/{fldid}")
    N deleteFavoriteBoard(@s("grpid") String arg1, @s("fldid") String arg2);

    @o("v1/favorite/folder/insert/{grpcode}/{fldid}")
    N insertFavoriteBoard(@s("grpcode") String arg1, @s("fldid") String arg2, @t("notiyn") String arg3);

    @o("v1/favorite/folder/modify/{grpcode}/{fldid}")
    N modifyFavoriteBoard(@s("grpcode") String arg1, @s("fldid") String arg2, @t("notiyn") String arg3);
}

