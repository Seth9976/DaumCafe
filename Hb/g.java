package Hb;

import kotlin.Metadata;
import re.b;
import re.c;
import re.e;
import re.f;
import re.o;
import re.s;
import re.t;
import retrofit2.h;
import v7.N;
import v7.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\u0018\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J,\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\f\u001A\u00020\u0006H\'J\"\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\f\u001A\u00020\u0006H\'J.\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\n\b\u0003\u0010\u000F\u001A\u0004\u0018\u00010\u0006H\'J$\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\n\b\u0003\u0010\u000F\u001A\u0004\u0018\u00010\u0006H\'J.\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\n\b\u0003\u0010\u000F\u001A\u0004\u0018\u00010\u0006H\'J\u000E\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u0003H\'J\u0012\u0010\u0014\u001A\u00020\u00152\b\b\u0001\u0010\u0016\u001A\u00020\u0006H\'J,\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\u0016\u001A\u00020\u0006H\'J\"\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0016\u001A\u00020\u0006H\'J\"\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\"\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u001B\u001A\u00020\u0006H\'J\"\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\"\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\u0018\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u001F0\u00032\b\b\u0001\u0010 \u001A\u00020!H\'J\u0018\u0010\"\u001A\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010 \u001A\u00020!H\'J\"\u0010$\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\u0018\u0010%\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\"\u0010&\u001A\b\u0012\u0004\u0012\u00020\u000B0\'2\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'J\u0018\u0010(\u001A\b\u0012\u0004\u0012\u00020\u000B0\'2\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J,\u0010)\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010*\u001A\u00020\u0006H\'\u00A8\u0006+\u00C0\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/ChatApi;", "", "getChatMsgList", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/chat/UserChatMsgListModel;", "grpid", "", "targetUserid", "getCafeChatMsgList", "Lnet/daum/android/cafe/model/chat/CafeChatMsgListModel;", "readLastMsg", "Lnet/daum/android/cafe/model/RequestResult;", "lastMsgid", "readLastCafeMsg", "getPrevChatMsgList", "pivotMsgid", "getPrevCafeChatMsgList", "getNextChatMsgList", "getGlobalChatPush", "Lnet/daum/android/cafe/model/chat/GlobalChatPush;", "setGlobalChatPush", "Lio/reactivex/Completable;", "pushyn", "setPush", "setCafePush", "setUserBlock", "setCafeBlock", "blockyn", "unblockUser", "reportUser", "getBlockUserList", "Lnet/daum/android/cafe/model/chat/BlockUserList;", "page", "", "getBlockCafeList", "Lnet/daum/android/cafe/model/chat/BlockCafeList;", "deleteChatRoom", "deleteCafeChatRoom", "deleteChatRoomCall", "Lretrofit2/Call;", "deleteCafeChatRoomCall", "sendMessage", "content", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface g {
    @b("v1/group/chat")
    N deleteCafeChatRoom(@t("grpid") String arg1);

    @b("v1/group/chat")
    h deleteCafeChatRoomCall(@t("grpid") String arg1);

    @b("v1/chat")
    N deleteChatRoom(@t("grpid") String arg1, @t("targetUserid") String arg2);

    @b("v1/chat")
    h deleteChatRoomCall(@t("grpid") String arg1, @t("targetUserid") String arg2);

    @f("v1/group/block/list")
    N getBlockCafeList(@t("page") int arg1);

    @f("v1/block/list")
    N getBlockUserList(@t("page") int arg1);

    @f("v1/group/chat/msg/list/{grpid}")
    N getCafeChatMsgList(@s("grpid") String arg1);

    @f("v1/chat/msg/list/{grpid}/{targetUserid}")
    N getChatMsgList(@s("grpid") String arg1, @s("targetUserid") String arg2);

    @f("v1/setting/push")
    N getGlobalChatPush();

    @f("v1/chat/msg/list/next/{grpid}/{targetUserid}")
    N getNextChatMsgList(@s("grpid") String arg1, @s("targetUserid") String arg2, @t("pivotMsgid") String arg3);

    static N getNextChatMsgList$default(g g0, String s, String s1, String s2, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextChatMsgList");
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        return g0.getNextChatMsgList(s, s1, s2);
    }

    @f("v1/group/chat/msg/list/prev/{grpid}")
    N getPrevCafeChatMsgList(@s("grpid") String arg1, @t("pivotMsgid") String arg2);

    static N getPrevCafeChatMsgList$default(g g0, String s, String s1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevCafeChatMsgList");
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        return g0.getPrevCafeChatMsgList(s, s1);
    }

    @f("v1/chat/msg/list/prev/{grpid}/{targetUserid}")
    N getPrevChatMsgList(@s("grpid") String arg1, @s("targetUserid") String arg2, @t("pivotMsgid") String arg3);

    static N getPrevChatMsgList$default(g g0, String s, String s1, String s2, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevChatMsgList");
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        return g0.getPrevChatMsgList(s, s1, s2);
    }

    @o("v1/group/chat/read")
    N readLastCafeMsg(@t("grpid") String arg1, @t("lastMsgid") String arg2);

    @o("v1/chat/read")
    N readLastMsg(@t("grpid") String arg1, @t("targetUserid") String arg2, @t("lastMsgid") String arg3);

    @o("v1/msg/spam")
    N reportUser(@t("grpid") String arg1, @t("targetUserid") String arg2);

    @e
    @o("v1/chat/msg")
    N sendMessage(@c("grpid") String arg1, @c("targetUserid") String arg2, @c("content") String arg3);

    @o("v1/group/block")
    N setCafeBlock(@t("grpid") String arg1, @t("blockyn") String arg2);

    @o("v1/group/chat/settings/push")
    N setCafePush(@t("grpid") String arg1, @t("pushyn") String arg2);

    @o("v1/setting/push")
    a setGlobalChatPush(@t("pushyn") String arg1);

    @o("v1/chat/settings/push")
    N setPush(@t("grpid") String arg1, @t("targetUserid") String arg2, @t("pushyn") String arg3);

    @o("v1/block")
    N setUserBlock(@t("grpid") String arg1, @t("targetUserid") String arg2);

    @b("v1/block")
    N unblockUser(@t("grpid") String arg1, @t("targetUserid") String arg2);
}

