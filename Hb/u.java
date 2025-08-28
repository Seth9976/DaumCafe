package Hb;

import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.mynotice.NoticeCafeAction;
import net.daum.android.cafe.model.mynotice.NoticeNewComment;
import re.a;
import re.b;
import re.f;
import re.o;
import re.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000E\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u0018\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u000E\u0010\t\u001A\b\u0012\u0004\u0012\u00020\n0\u0003H\'J\u0018\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\f\u001A\u00020\rH\'J\u0018\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000F\u001A\u00020\u0010H\'¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/MyNoticeApi;", "", "getCafeActionLists", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeActions;", "resetAllNotice", "Lnet/daum/android/cafe/model/RequestResult;", "content", "", "removeAllNoticeNewComment", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeActionDeleteResult;", "deleteNoticeCafeAction", "noticeCafeAction", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeAction;", "deleteNoticeNewComment", "noticeNewComment", "Lnet/daum/android/cafe/model/mynotice/NoticeNewComment;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface u {
    @o("v6/alim/cafealim?action=remove")
    h deleteNoticeCafeAction(@a NoticeCafeAction arg1);

    @o("v6/alim/cafealim?action=remove")
    h deleteNoticeNewComment(@a NoticeNewComment arg1);

    @f("v6/alim/cafealim")
    h getCafeActionLists();

    @b("v1/alim/interest/all")
    h removeAllNoticeNewComment();

    @o("v1/alim/reset/{content}")
    h resetAllNotice(@s("content") String arg1);
}

