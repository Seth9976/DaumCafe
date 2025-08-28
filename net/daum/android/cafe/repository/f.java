package net.daum.android.cafe.repository;

import Hb.v;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;

public final class f {
    public static final int $stable = 8;
    public final v a;

    public f(v v0) {
        A.checkNotNullParameter(v0, "noticeChatApi");
        super();
        this.a = v0;
    }

    public final h deleteChatRoomCall(String s, String s1) {
        A.checkNotNullParameter(s, "grpid");
        return this.a.deleteChatRoomCall(s, s1);
    }

    public static h deleteChatRoomCall$default(f f0, String s, String s1, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        return f0.deleteChatRoomCall(s, s1);
    }

    public final h deleteGroupChatRoomCall(String s) {
        A.checkNotNullParameter(s, "grpid");
        return this.a.deleteCafeChatRoomCall(s);
    }

    public final h getCafeChatInfoList(Long long0) {
        return this.a.getCafeChatInfoList(long0);
    }

    public static h getCafeChatInfoList$default(f f0, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            long0 = null;
        }
        return f0.getCafeChatInfoList(long0);
    }

    public final h getChatInfoList(Long long0) {
        return this.a.getChatInfoList(long0);
    }

    public static h getChatInfoList$default(f f0, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            long0 = null;
        }
        return f0.getChatInfoList(long0);
    }

    public final h getNoticeChatCount() {
        return this.a.getNoticeChatCount();
    }
}

