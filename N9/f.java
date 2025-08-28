package N9;

import Hb.g;
import I9.a;
import I9.b;
import Kd.c;
import android.content.Context;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.manager.ChatRoomManager.MessageLoadingType;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.ChatMessageList;
import net.daum.android.cafe.model.chat.ChatMessageType;
import net.daum.android.cafe.model.chat.ChatMsgListModel;
import net.daum.android.cafe.model.chat.ChatRoomPushInfo;
import net.daum.android.cafe.model.chat.LastMessageInfo;
import net.daum.android.cafe.model.chat.Message;
import v7.N;

public final class f {
    public static final int GET_MESSAGE_COUNT = 50;
    public final c a;
    public final e b;
    public final ChatMessageList c;
    public final RetrofitManager d;
    public final g e;
    public final I9.e f;
    public ChatRoomManager.MessageLoadingType g;

    public f(Context context0, e e0, ChatInfo chatInfo0, I9.e e1) {
        super();
        ChatMessageList chatMessageList0 = new ChatMessageList();
        this.c = chatMessageList0;
        this.d = new RetrofitManager();
        this.e = v.getChatApi();
        this.g = ChatRoomManager.MessageLoadingType.Initial;
        c c0 = c.getInstance(context0);
        this.a = c0;
        c0.afterSetContentView();
        this.b = e0;
        chatMessageList0.setChatInfo(chatInfo0);
        this.f = e1;
    }

    public final void a(ChatInfo chatInfo0, String s, String s1, String s2) {
        g g0 = this.e;
        RetrofitManager retrofitManager0 = this.d;
        if(chatInfo0.isCafeChat()) {
            retrofitManager0.subscribe(g0.getPrevCafeChatMsgList(s, s2), new d(this, 7), new d(this, 8));
            return;
        }
        retrofitManager0.subscribe(g0.getPrevChatMsgList(s, s1, s2), new d(this, 9), new d(this, 10));
    }

    public final void b(Exception exception0) {
        if(this.isInitialLoading()) {
            ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
            boolean z = ExceptionCode.MGROUP_MSGBOX_BLOCKED_CAFE.equals(exceptionCode0);
            ChatMessageList chatMessageList0 = this.c;
            e e0 = this.b;
            if(z) {
                if(this.isCafeChat()) {
                    a a0 = new a(chatMessageList0.getChatInfo());
                    this.f.produceEvent(a0);
                }
                e0.onFailed(Z0.chat_message_block_cafe, true);
            }
            else if(this.isCafeChat() && ExceptionCode.MCAFE_LONG_TIME_NO_VISIT.equals(exceptionCode0)) {
                e0.onFailedWithSleepingMember(chatMessageList0.getChatInfo().getGrpcode());
            }
            else if(!this.isCafeChat() || ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
                e0.onFailed(Z0.chat_message_request_fail, true);
            }
            else {
                e0.onFailed(Z0.chat_message_request_fail_no_perm, true);
            }
        }
        this.resetMessageLoadingType();
    }

    public void blockChat() {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 == null) {
            return;
        }
        d d0 = new d(this, 20);
        d d1 = new d(this, 21);
        this.a.show();
        g g0 = this.e;
        RetrofitManager retrofitManager0 = this.d;
        if(this.isCafeChat()) {
            retrofitManager0.subscribe(g0.setCafeBlock(chatInfo0.getGrpid(), "Y"), d0, d1);
            return;
        }
        retrofitManager0.subscribe(g0.setUserBlock(chatInfo0.getGrpid(), chatInfo0.getTargetUserid()), d0, d1);
    }

    public final void c(ArrayList arrayList0) {
        boolean z = this.isInitialLoading();
        I9.e e0 = this.f;
        e e1 = this.b;
        ChatMessageList chatMessageList0 = this.c;
        if(!z) {
            if((this.isRecentLoading() || this.isNextLoading()) && !arrayList0.isEmpty()) {
                ChatInfo chatInfo0 = chatMessageList0.getChatInfo();
                if(chatInfo0 != null) {
                    e0.produceEvent(new b(new LastMessageInfo(chatInfo0.getType(), chatInfo0.getGrpid(), chatInfo0.getTargetUserid(), ((Message)net.daum.android.cafe.widget.errorlayout.d.b(arrayList0, 1)))));
                }
            }
        }
        else if(this.isCafeChat() && arrayList0.isEmpty()) {
            e0.produceEvent(new a(chatMessageList0.getChatInfo()));
            e1.onFailed(Z0.chat_message_no_result, true);
            this.resetMessageLoadingType();
        }
        else {
            e1.onGetChatInfo(chatMessageList0.getChatInfo());
        }
        e1.onGetChatMessageList(arrayList0);
    }

    public final ArrayList d(ChatMsgListModel chatMsgListModel0) {
        ChatInfo chatInfo0 = chatMsgListModel0.getChatInfo();
        ChatMessageList chatMessageList0 = this.c;
        chatMessageList0.setChatInfo(chatInfo0);
        List list0 = chatMsgListModel0.getMsgList();
        ChatInfo chatInfo1 = chatMessageList0.getChatInfo();
        if(chatInfo1 != null && list0 != null) {
            if(list0.size() < 50) {
                chatMessageList0.setHasMoreForPrevSide(false);
                chatMessageList0.setHasMoreForNextSide(false);
            }
            else {
                if(Long.compare(chatInfo1.getStartMsgid(), ((Message)list0.get(0)).getMsgid()) < 0) {
                    chatMessageList0.setHasMoreForPrevSide(true);
                }
                else {
                    chatMessageList0.setHasMoreForPrevSide(false);
                }
                if(chatInfo1.getLastMsgid() > ((Message)j0.l(1, list0)).getMsgid()) {
                    chatMessageList0.setHasMoreForNextSide(true);
                }
                else {
                    chatMessageList0.setHasMoreForNextSide(false);
                }
            }
        }
        chatMessageList0.addAll(list0);
        chatMessageList0.initialLoaded();
        ArrayList arrayList0 = new ArrayList(chatMessageList0);
        if(!arrayList0.isEmpty() && ((Message)arrayList0.get(0)).getChatMessageType() == ChatMessageType.BookMark) {
            arrayList0.remove(0);
            chatMessageList0.removeBookMark();
        }
        return arrayList0;
    }

    public void deleteChatRoom() {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 == null) {
            return;
        }
        this.a.show();
        N n0 = this.isCafeChat() ? this.e.deleteCafeChatRoom(chatInfo0.getGrpid()) : this.e.deleteChatRoom(chatInfo0.getGrpid(), chatInfo0.getTargetUserid());
        d d0 = new d(this, 5);
        d d1 = new d(this, 6);
        this.d.subscribe(n0, d0, d1);
    }

    public final void e(List list0) {
        ChatMessageList chatMessageList0 = this.c;
        ChatInfo chatInfo0 = chatMessageList0.getChatInfo();
        if(chatInfo0 != null && list0 != null) {
            if(list0.size() < 50) {
                chatMessageList0.setHasMoreForPrevSide(false);
                return;
            }
            if(chatInfo0.getStartMsgid() < ((Message)list0.get(0)).getMsgid()) {
                chatMessageList0.setHasMoreForPrevSide(true);
                return;
            }
            chatMessageList0.setHasMoreForPrevSide(false);
        }
    }

    public final void f(boolean z) {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 != null) {
            chatInfo0.setBlockUser(z);
            I9.c c0 = new I9.c(new ChatRoomPushInfo(chatInfo0.getType(), chatInfo0.getGrpid(), chatInfo0.getTargetUserid(), chatInfo0.isPushOff(), chatInfo0.isBlockUser()));
            I9.e e0 = this.f;
            e0.produceEvent(c0);
            if(this.isCafeChat() && z) {
                e0.produceEvent(new a(chatInfo0));
            }
        }
    }

    public ChatInfo getChatInfo() {
        return this.c.getChatInfo();
    }

    public boolean hasBookMark() {
        return this.c.hasBookMark();
    }

    public boolean isCafeChat() {
        return this.c.isCafeChat();
    }

    public boolean isInitialLoading() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.g == ChatRoomManager.MessageLoadingType.Initial;
    }

    public boolean isNextLoading() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.g == ChatRoomManager.MessageLoadingType.Next;
    }

    public boolean isPreviousLoading() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.g == ChatRoomManager.MessageLoadingType.Previous;
    }

    public boolean isRecentLoading() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.g == ChatRoomManager.MessageLoadingType.Recent;
    }

    public void loadChatMsgList() {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        RetrofitManager retrofitManager0 = this.d;
        g g0 = this.e;
        if(this.isCafeChat()) {
            retrofitManager0.subscribe(g0.getCafeChatMsgList(chatInfo0.getGrpid()), new d(this, 16), new d(this, 17));
            return;
        }
        retrofitManager0.subscribe(g0.getChatMsgList(chatInfo0.getGrpid(), chatInfo0.getTargetUserid()), new d(this, 18), new d(this, 19));
    }

    public void loadNextChatMsgList(boolean z) {
        ChatMessageList chatMessageList0 = this.c;
        boolean z1 = true;
        if(z) {
            chatMessageList0.setHasMoreForNextSide(true);
        }
        ChatInfo chatInfo0 = chatMessageList0.getChatInfo();
        if(chatInfo0 != null && chatMessageList0.hasMoreForNextSide()) {
            __monitor_enter(this);
            if(this.g == null) {
                z1 = false;
            }
            __monitor_exit(this);
            if(!z1) {
                __monitor_enter(this);
                this.g = ChatRoomManager.MessageLoadingType.Next;
                __monitor_exit(this);
                N n0 = this.e.getNextChatMsgList(chatInfo0.getGrpid(), chatInfo0.getTargetUserid(), String.valueOf(chatMessageList0.getLastMsgId()));
                d d0 = new d(this, 0);
                d d1 = new d(this, 11);
                this.d.subscribe(n0, d0, d1);
            }
        }
    }

    public void loadPrevChatMsgList() {
        ChatMessageList chatMessageList0 = this.c;
        ChatInfo chatInfo0 = chatMessageList0.getChatInfo();
        if(chatInfo0 != null && chatMessageList0.hasMoreForPrevSide() && this.g == null) {
            __monitor_enter(this);
            this.g = ChatRoomManager.MessageLoadingType.Previous;
            __monitor_exit(this);
            this.a(chatInfo0, chatInfo0.getGrpid(), chatInfo0.getTargetUserid(), String.valueOf(chatMessageList0.getFirstMsgId()));
        }
    }

    public void loadRecentChatMsgList() {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 != null && this.g == null) {
            __monitor_enter(this);
            this.g = ChatRoomManager.MessageLoadingType.Recent;
            __monitor_exit(this);
            this.a(chatInfo0, chatInfo0.getGrpid(), chatInfo0.getTargetUserid(), null);
        }
    }

    public void readLastMsg(long v) {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 == null) {
            return;
        }
        long v1 = Math.max(v, chatInfo0.getLastMsgid());
        if(chatInfo0.getLastReadMsgid() < v1) {
            String s = chatInfo0.getGrpid();
            String s1 = chatInfo0.getTargetUserid();
            String s2 = String.valueOf(v1);
            g g0 = this.e;
            RetrofitManager retrofitManager0 = this.d;
            if(this.isCafeChat()) {
                retrofitManager0.subscribe(g0.readLastCafeMsg(s, s2), new d(this, 22), new Bd.d(2));
                return;
            }
            retrofitManager0.subscribe(g0.readLastMsg(s, s1, s2), new d(this, 23), new Bd.d(2));
        }
    }

    public void reportUser() {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 == null) {
            return;
        }
        this.a.show();
        N n0 = this.e.reportUser(chatInfo0.getGrpid(), chatInfo0.getTargetUserid());
        d d0 = new d(this, 1);
        d d1 = new d(this, 2);
        this.d.subscribe(n0, d0, d1);
    }

    public void resetMessageLoadingType() {
        __monitor_enter(this);
        this.g = null;
        __monitor_exit(this);
    }

    public void sendMessage(String s) {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 != null && !this.isInitialLoading()) {
            N n0 = this.e.sendMessage(chatInfo0.getGrpid(), chatInfo0.getTargetUserid(), s);
            d d0 = new d(this, 12);
            d d1 = new d(this, 13);
            this.d.subscribe(n0, d0, d1);
        }
    }

    public void setPushOnOff(boolean z) {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 == null) {
            return;
        }
        this.a.show();
        String s = chatInfo0.getGrpid();
        String s1 = chatInfo0.getTargetUserid();
        d d0 = new d(this, 3);
        d d1 = new d(this, 4);
        g g0 = this.e;
        RetrofitManager retrofitManager0 = this.d;
        if(this.isCafeChat()) {
            retrofitManager0.subscribe(g0.setCafePush(s, (z ? "Y" : "N")), d0, d1);
            return;
        }
        retrofitManager0.subscribe(g0.setPush(s, s1, (z ? "Y" : "N")), d0, d1);
    }

    public void unblockChat() {
        ChatInfo chatInfo0 = this.c.getChatInfo();
        if(chatInfo0 == null) {
            return;
        }
        this.a.show();
        if(!this.isCafeChat()) {
            N n0 = this.e.unblockUser(chatInfo0.getGrpid(), chatInfo0.getTargetUserid());
            d d0 = new d(this, 14);
            d d1 = new d(this, 15);
            this.d.subscribe(n0, d0, d1);
        }
    }

    public long updateTargetLastReadMsgid(List list0) {
        long v;
        __monitor_enter(this);
        try {
            v = 0L;
            ChatInfo chatInfo0 = this.c.getChatInfo();
            if(chatInfo0 != null) {
                for(int v1 = list0.size() - 1; v1 >= 0; --v1) {
                    Message message0 = (Message)list0.get(v1);
                    if((chatInfo0.isCafeChat() || message0.isReceived()) && 0L < message0.getMsgid()) {
                        v = message0.getMsgid();
                        break;
                    }
                }
                if(chatInfo0.getTargetLastReadMsgid() < v) {
                    chatInfo0.updateTargetLastReadMsgid(v);
                }
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_17:
        __monitor_exit(this);
        return v;
    label_19:
        __monitor_exit(this);
        return 0L;
    }
}

