package net.daum.android.cafe.activity.notice.chat;

import U7.l;
import android.os.Bundle;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.a0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.k;
import net.daum.android.cafe.activity.notice.m;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.ChatRoomPushInfo;
import net.daum.android.cafe.model.chat.LastMessageInfo;

public final class d implements l {
    public final int b;
    public final Object c;

    public d(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                ((MyNoticeViewModel)((NoticeChatFragment)object1).q.getValue()).onMyNoticeEvent(m.INSTANCE);
                CafeBaseFragment.runSafely$default(((NoticeChatFragment)object1), 0L, new NoticeChatFragment.switchTab.1(((NoticeChatFragment)object1), k.get$default(MyNoticeChatSubTab.Companion, ((int)(((Integer)object0))), null, 2, null), null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                return net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.removeCafeChat.1.invokeSuspend$lambda$0(((List)object1), ((ChatInfo)object0));
            }
            case 2: {
                return net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.updateLastMsg.1.invokeSuspend$lambda$0(((LastMessageInfo)object1), ((ChatInfo)object0));
            }
            case 3: {
                return net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.updatePushInfo.1.invokeSuspend$lambda$0(((ChatRoomPushInfo)object1), ((ChatInfo)object0));
            }
            default: {
                A.checkNotNullParameter(((s)object0), "factory");
                Bundle bundle0 = ((NoticeChatSubTabFragment)object1).getArguments();
                return ((a0)(((s)object0))).create(((MyNoticeChatSubTab)MyNoticeChatSubTab.getEntries().get((bundle0 == null ? 0 : bundle0.getInt("position", 0)))));
            }
        }
    }
}

