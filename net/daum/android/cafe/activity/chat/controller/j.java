package net.daum.android.cafe.activity.chat.controller;

import N9.f;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import g9.e;
import java.util.ArrayList;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.P;

public final class j implements DialogInterface.OnClickListener {
    public final ArrayList b;
    public final boolean c;
    public final m d;

    public j(m m0, ArrayList arrayList0, boolean z) {
        super();
        this.d = m0;
        this.b = arrayList0;
        this.c = z;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        m m0 = this.d;
        m0.a(m0.a.getChatInfo());
        ArrayList arrayList0 = this.b;
        Object object0 = arrayList0.get(v);
        f f0 = m0.a;
        ChatRoomActivity chatRoomActivity0 = m0.b;
        if(object0 == ChatRoomNavigationBarController.ChatRoomMenu.ALARM_ON || arrayList0.get(v) == ChatRoomNavigationBarController.ChatRoomMenu.ALARM_OFF) {
            if(f0.getChatInfo().isBlockUser()) {
                P.showCafeAlertDialog(chatRoomActivity0, Z0.chat_message_block_user_no_perm_alarm_setting);
                return;
            }
            f0.setPushOnOff(this.c);
        }
        else if(arrayList0.get(v) != ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_ON && arrayList0.get(v) != ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_OFF) {
            if(arrayList0.get(v) == ChatRoomNavigationBarController.ChatRoomMenu.DELETE_ROOM) {
                if(C0.isEnableToShowDialog(chatRoomActivity0)) {
                    new xd.m(chatRoomActivity0).setTitle(Z0.chat_message_delete_chat_room_title).setMessage(Z0.chat_message_delete_chat_room_message).setPositiveButton(Z0.delete, new h(m0, 0)).setNegativeButton(Z0.cancel, new e(19)).setCancelable(true).show();
                }
            }
            else if(arrayList0.get(v) == ChatRoomNavigationBarController.ChatRoomMenu.REPORT_USER && C0.isEnableToShowDialog(chatRoomActivity0)) {
                new xd.m(chatRoomActivity0).setTitle(Z0.chat_report_dialog_title).setMessage(Z0.chat_report_dialog_description).setPositiveButton(Z0.chat_report_dialog_confirm, new k(m0)).setNegativeButton(Z0.cancel, new e(21)).setCancelable(true).show();
            }
        }
        else if(C0.isEnableToShowDialog(chatRoomActivity0)) {
            int v1 = m0.getBlockDialogTitle();
            int v2 = m0.getBlockDialogConfirmButton();
            if(f0.getChatInfo().isBlockUser()) {
                f0.unblockChat();
                return;
            }
            new xd.m(chatRoomActivity0).setTitle(v1).setPositiveButton(v2, new h(m0, 1)).setNegativeButton(Z0.cancel, new e(20)).setCancelable(true).show();
        }
    }
}

