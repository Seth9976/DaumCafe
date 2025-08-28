package Hb;

import kotlin.Metadata;
import re.b;
import re.f;
import re.o;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000E\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u000E\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003H\'J,\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\t\u001A\u00020\n2\b\b\u0001\u0010\u000B\u001A\u00020\n2\b\b\u0001\u0010\f\u001A\u00020\nH\'J\"\u0010\r\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u000E\u001A\u00020\u000F2\b\b\u0001\u0010\u0010\u001A\u00020\nH\'J,\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\t\u001A\u00020\n2\b\b\u0001\u0010\u0012\u001A\u00020\n2\b\b\u0001\u0010\f\u001A\u00020\nH\'¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/KeywordAlimApi;", "", "getList", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/Keywords;", "getWordList", "Lnet/daum/android/cafe/model/KeywordWordList;", "insert", "Lnet/daum/android/cafe/model/RequestResult;", "grpId", "", "fldId", "keyword", "updatePushSetting", "id", "", "pushyn", "delete", "keywordFldId", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface m {
    @b("v1/alim/keyword")
    N delete(@t("grpid") String arg1, @t("fldid") String arg2, @t("keyword") String arg3);

    @f("v1/alim/keyword")
    N getList();

    @f("v1/alim/keywords")
    N getWordList();

    @o("v1/alim/keyword")
    N insert(@t("grpid") String arg1, @t("fldid") String arg2, @t("keyword") String arg3);

    @o("v1/alim/keyword/pushSetting/{id}/{pushyn}")
    N updatePushSetting(@s("id") int arg1, @s("pushyn") String arg2);
}

