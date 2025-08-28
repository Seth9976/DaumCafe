package net.daum.android.cafe.activity.chat;

import I9.k;
import L9.a;
import L9.c;
import N9.e;
import N9.f;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.controller.b;
import net.daum.android.cafe.activity.chat.controller.g;
import net.daum.android.cafe.activity.chat.controller.m;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.SendMsgUnavailableReason;
import net.daum.android.cafe.util.P;
import net.daum.android.cafe.util.z;

public class ChatRoomActivity extends k implements a, e {
    public g A;
    public b B;
    public View C;
    public boolean D;
    public I9.e x;
    public f y;
    public m z;

    public ChatRoomActivity() {
        super();
        this.D = false;
    }

    public f getChatRoomManager() {
        if(this.y == null) {
            __monitor_enter(this);
            try {
                if(this.y == null) {
                    this.y = new f(this, this, this.j(), this.x);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return this.y;
    }

    public final void h(int v) {
        this.B.setInputBar(false);
        if(this.C == null) {
            this.C = ((ViewStub)this.findViewById(T0.activity_chat_room_view_disabled)).inflate();
        }
        this.C.setVisibility(0);
        ((TextView)this.C.findViewById(T0.view_chat_room_disabled_text)).setText(v);
    }

    public void hideSoftKeyboard() {
        this.B.hideSoftKeyboard();
    }

    public final void i(ChatInfo chatInfo0) {
        if(chatInfo0 == null) {
            return;
        }
        if(chatInfo0.isTargetBlockCafe()) {
            this.h(Z0.chat_message_send_fail_by_receiver_cafe_block);
            return;
        }
        if(chatInfo0.isBlockCafe()) {
            this.h(Z0.chat_message_send_fail_by_sender_cafe_block);
            return;
        }
        if(chatInfo0.isBlockUser()) {
            this.h(Z0.chat_message_reason_block_user);
            return;
        }
        String s = chatInfo0.getMsgUnavailableReason();
        if(z.isNotEmpty(s)) {
            this.h(SendMsgUnavailableReason.getUnavailableReason(s));
        }
    }

    public final ChatInfo j() {
        ChatInfo chatInfo0 = (ChatInfo)y.getSerializableExtraCompat(this.getIntent(), "CHAT_INFO", ChatInfo.class);
        if(chatInfo0 == null) {
            String s = this.getIntent().getStringExtra("GRP_ID");
            String s1 = this.getIntent().getStringExtra("TARGET_USER_ID");
            ChatInfo chatInfo1 = new ChatInfo();
            chatInfo1.setGrpid(s);
            chatInfo1.setTargetUserid(s1);
            return chatInfo1;
        }
        return chatInfo0;
    }

    @Override  // N9.e
    public void onBlockChat() {
        if(this.getChatRoomManager().isCafeChat()) {
            this.finish();
            return;
        }
        this.getChatRoomManager().getChatInfo().setBlockUser(true);
        this.i(this.getChatRoomManager().getChatInfo());
    }

    @Override  // N9.e
    public void onCompleteSendingMessage() {
        this.B.clearInputBar();
    }

    @Override  // I9.k
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_chat_room);
        this.z = new m(this);
        this.A = new g(this);
        this.B = new b(this, this.findViewById(T0.activity_chat_room_input_layout));
        c.getInstance().registerChatRoom(this, this, this.getChatRoomManager().getChatInfo());
    }

    @Override  // N9.e
    public void onDeleteChatRoom() {
        this.finish();
    }

    @Override  // I9.k
    public final void onDestroy() {
        c.getInstance().unregisterChatRoom(this, this.getChatRoomManager().getChatInfo());
        super.onDestroy();
    }

    @Override  // N9.e
    public void onFailed(int v, boolean z) {
        if(z) {
            P.showCafeAlertDialog(this, v, new I9.g(this));
            return;
        }
        P.showCafeAlertDialog(this, v);
    }

    @Override  // N9.e
    public void onFailedWithDisableChatRoom(int v) {
        this.h(v);
    }

    @Override  // N9.e
    public void onFailedWithSleepingMember(String s) {
        this.startActivity(LockScreenActivity.getRestChatMemberIntent(this, s, 0x64000000, this.y.getChatInfo()));
        this.finish();
    }

    @Override  // N9.e
    public void onGetChatInfo(ChatInfo chatInfo0) {
        c.getInstance().updateChatInfo(chatInfo0);
        this.z.renderNavigationBarInfo(chatInfo0);
        this.A.updateChatInfo(chatInfo0);
        this.i(chatInfo0);
    }

    @Override  // N9.e
    public void onGetChatMessageList(List list0) {
        this.A.updateChatMessageList(list0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public final void onPause() {
        super.onPause();
        if(this.isFinishing()) {
            this.B.hideSoftKeyboard();
            c.getInstance().unregisterChatRoom(this, this.getChatRoomManager().getChatInfo());
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onPostCreate(Bundle bundle0) {
        super.onPostCreate(bundle0);
        this.getChatRoomManager().loadChatMsgList();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onPostResume() {
        super.onPostResume();
        if(this.D) {
            this.D = false;
            this.A.arriveNewMessage();
        }
    }

    @Override  // L9.a
    public void onReceiveNewMessage() {
        if(!this.isVisible()) {
            this.D = true;
            return;
        }
        this.D = false;
        this.A.arriveNewMessage();
    }

    @Override  // N9.e
    public void onSettingPush() {
        this.z.renderNavigationBarInfo(this.getChatRoomManager().getChatInfo());
    }

    @Override  // N9.e
    public void onUnBlockChat() {
        this.getChatRoomManager().getChatInfo().setBlockUser(false);
        this.B.setInputBar(true);
        View view0 = this.C;
        if(view0 == null) {
            return;
        }
        view0.setVisibility(8);
        this.i(this.getChatRoomManager().getChatInfo());
    }
}

