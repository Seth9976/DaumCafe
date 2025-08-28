package net.daum.android.cafe.activity.chat.controller;

import N9.f;
import android.view.View;
import java.util.ArrayList;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class i implements e {
    public final m a;

    public i(m m0) {
        super();
        this.a = m0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        m m0 = this.a;
        switch(l.a[navigationButtonType0.ordinal()]) {
            case 1: {
                m0.b.finish();
                return;
            }
            case 2: {
                ChatRoomActivity chatRoomActivity0 = m0.b;
                if(C0.isEnableToShowDialog(chatRoomActivity0, view0)) {
                    f f0 = m0.a;
                    if(!f0.isInitialLoading() && f0.getChatInfo() != null) {
                        boolean z = f0.getChatInfo().isPushOff();
                        boolean z1 = f0.getChatInfo().isBlockUser();
                        ArrayList arrayList0 = new ArrayList();
                        if(!z1) {
                            arrayList0.add((z ? ChatRoomNavigationBarController.ChatRoomMenu.ALARM_ON : ChatRoomNavigationBarController.ChatRoomMenu.ALARM_OFF));
                        }
                        arrayList0.add((z1 ? ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_ON : ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_OFF));
                        if(!m0.a(f0.getChatInfo())) {
                            arrayList0.add(ChatRoomNavigationBarController.ChatRoomMenu.REPORT_USER);
                        }
                        arrayList0.add(ChatRoomNavigationBarController.ChatRoomMenu.DELETE_ROOM);
                        ArrayList arrayList1 = new ArrayList();
                        for(Object object0: arrayList0) {
                            arrayList1.add(chatRoomActivity0.getString(((ChatRoomNavigationBarController.ChatRoomMenu)object0).getStrResId()));
                        }
                        new xd.m(chatRoomActivity0).setTitle(Z0.chat_message_setting_chat_room).setSingleChoiceItems(arrayList1, 0, new j(m0, arrayList0, z)).setCancelable(true).show();
                    }
                }
            }
        }
    }
}

