package net.daum.android.cafe.activity.notice;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.push.PushType;

public final class v {
    public v(s s0) {
        super();
    }

    public final MyNoticeTab getSelectedTab(PushType pushType0) {
        A.checkNotNullParameter(pushType0, "pushType");
        if(pushType0.isNewComment()) {
            return new CafeAction(MyNoticeCafeActionSubTab.NewComment);
        }
        if(pushType0.isOcafeComment()) {
            return OcafeAction.INSTANCE;
        }
        if(pushType0.isUserChat()) {
            return new Chat(MyNoticeChatSubTab.Chat);
        }
        return pushType0.isCafeChat() ? new Chat(MyNoticeChatSubTab.CafeChat) : new CafeAction(MyNoticeCafeActionSubTab.Action);
    }

    public final String getTAG() {
        return MyNoticeFragment.w;
    }

    public final void setTAG(String s) {
        MyNoticeFragment.w = s;
    }
}

