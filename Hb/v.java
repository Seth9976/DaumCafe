package Hb;

import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import re.b;
import re.f;
import re.t;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001F\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\'¢\u0006\u0002\u0010\u0007J$\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001A\u00020\u000B2\n\b\u0003\u0010\f\u001A\u0004\u0018\u00010\u000BH\'J\u0018\u0010\r\u001A\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001A\u00020\u000BH\'J\u001F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000F0\u00032\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\'¢\u0006\u0002\u0010\u0007J\u000E\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00110\u0003H\'¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/NoticeChatApi;", "", "getChatInfoList", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/model/chat/ChatInfoList;", "pivotMsgid", "", "(Ljava/lang/Long;)Lkotlinx/coroutines/flow/Flow;", "deleteChatRoomCall", "Lnet/daum/android/cafe/model/RequestResult;", "grpid", "", "targetUserid", "deleteCafeChatRoomCall", "getCafeChatInfoList", "Lnet/daum/android/cafe/model/chat/CafeChatInfoList;", "getNoticeChatCount", "Lnet/daum/android/cafe/model/mynotice/NoticeChatCount;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface v {
    @b("v1/group/chat")
    h deleteCafeChatRoomCall(@t("grpid") String arg1);

    @b("v1/chat")
    h deleteChatRoomCall(@t("grpid") String arg1, @t("targetUserid") String arg2);

    static h deleteChatRoomCall$default(v v0, String s, String s1, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteChatRoomCall");
        }
        if((v1 & 2) != 0) {
            s1 = null;
        }
        return v0.deleteChatRoomCall(s, s1);
    }

    @f("v2/group/chat/list")
    h getCafeChatInfoList(@t("pivotMsgid") Long arg1);

    static h getCafeChatInfoList$default(v v0, Long long0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCafeChatInfoList");
        }
        if((v1 & 1) != 0) {
            long0 = null;
        }
        return v0.getCafeChatInfoList(long0);
    }

    @f("v2/chat/list")
    h getChatInfoList(@t("pivotMsgid") Long arg1);

    static h getChatInfoList$default(v v0, Long long0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getChatInfoList");
        }
        if((v1 & 1) != 0) {
            long0 = null;
        }
        return v0.getChatInfoList(long0);
    }

    @f("v1/chat/unread/count/total")
    h getNoticeChatCount();
}

