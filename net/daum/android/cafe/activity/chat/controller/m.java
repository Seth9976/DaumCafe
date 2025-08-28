package net.daum.android.cafe.activity.chat.controller;

import N9.f;
import android.widget.TextView;
import m3.k;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class m {
    public final f a;
    public final ChatRoomActivity b;
    public final TextView c;
    public final TextView d;

    public m(ChatRoomActivity chatRoomActivity0) {
        super();
        i i0 = new i(this);
        k k0 = new k(this, 14);
        this.b = chatRoomActivity0;
        f f0 = chatRoomActivity0.getChatRoomManager();
        this.a = f0;
        CafeLayout cafeLayout0 = (CafeLayout)chatRoomActivity0.findViewById(T0.cafe_layout);
        cafeLayout0.setOnClickNavigationBarMenuListener(i0);
        cafeLayout0.setOnClickNavigationBarTitleListener(k0);
        this.c = cafeLayout0.getNavigationBarTitleTextView();
        this.d = cafeLayout0.getNavigationBar().getSubTitleTextView();
        this.renderNavigationBarInfo(f0.getChatInfo());
    }

    // 去混淆评级： 低(20)
    public final boolean a(ChatInfo chatInfo0) {
        return this.a.isInitialLoading() || chatInfo0 == null || chatInfo0.isCafeChat();
    }

    // 去混淆评级： 低(20)
    public int getBlockDialogConfirmButton() {
        return this.a.getChatInfo().isBlockUser() ? Z0.AlertDialog_select_unblock_user : Z0.AlertDialog_select_block_user;
    }

    public int getBlockDialogTitle() {
        f f0 = this.a;
        if(f0.getChatInfo().isBlockUser()) {
            return f0.getChatInfo().isCafeChat() ? Z0.chat_message_block_cafe_message : Z0.chat_message_block_user_message;
        }
        return f0.getChatInfo().isCafeChat() ? Z0.chat_message_block_cafe_message : Z0.chat_message_block_user_message;
    }

    public void renderNavigationBarInfo(ChatInfo chatInfo0) {
        if(chatInfo0 == null) {
            return;
        }
        TextView textView0 = this.c;
        if(chatInfo0.isBlockUser() && !chatInfo0.isCafeChat()) {
            textView0.setCompoundDrawablesWithIntrinsicBounds(S0.ico_36_member_off, 0, 0, 0);
        }
        else if(chatInfo0.isPushOff()) {
            textView0.setCompoundDrawablesWithIntrinsicBounds(S0.ico_36_alarm_off, 0, 0, 0);
        }
        else {
            textView0.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        TextView textView1 = this.d;
        if(chatInfo0.isCafeChat()) {
            textView0.setText(chatInfo0.getGrpname());
            textView1.setVisibility(8);
        }
        else {
            textView1.setVisibility(0);
            textView0.setText(chatInfo0.getHtmlTargetNickname());
            textView1.setText(chatInfo0.getGrpname());
        }
        int v = Z0.chat_message_description_profile_navigation_button;
        Object[] arr_object = {textView0.getText()};
        textView0.setContentDescription(this.b.getString(v, arr_object));
        textView0.setClickable(false);
    }
}

