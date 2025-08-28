package net.daum.android.cafe.activity.chat.controller;

import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class ChatRoomNavigationBarController.ChatRoomMenu extends Enum {
    private static final ChatRoomNavigationBarController.ChatRoomMenu[] $VALUES;
    public static final enum ChatRoomNavigationBarController.ChatRoomMenu ALARM_OFF;
    public static final enum ChatRoomNavigationBarController.ChatRoomMenu ALARM_ON;
    public static final enum ChatRoomNavigationBarController.ChatRoomMenu BLOCK_OFF;
    public static final enum ChatRoomNavigationBarController.ChatRoomMenu BLOCK_ON;
    public static final enum ChatRoomNavigationBarController.ChatRoomMenu DELETE_ROOM;
    public static final enum ChatRoomNavigationBarController.ChatRoomMenu REPORT_USER;
    private int strResId;

    private static ChatRoomNavigationBarController.ChatRoomMenu[] $values() [...] // Inlined contents

    static {
        ChatRoomNavigationBarController.ChatRoomMenu.ALARM_ON = new ChatRoomNavigationBarController.ChatRoomMenu("ALARM_ON", 0, Z0.chat_message_alarm_on);
        ChatRoomNavigationBarController.ChatRoomMenu.ALARM_OFF = new ChatRoomNavigationBarController.ChatRoomMenu("ALARM_OFF", 1, Z0.chat_message_alarm_off);
        ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_ON = new ChatRoomNavigationBarController.ChatRoomMenu("BLOCK_ON", 2, Z0.chat_message_unblock_user);
        ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_OFF = new ChatRoomNavigationBarController.ChatRoomMenu("BLOCK_OFF", 3, Z0.chat_message_block_user);
        ChatRoomNavigationBarController.ChatRoomMenu.REPORT_USER = new ChatRoomNavigationBarController.ChatRoomMenu("REPORT_USER", 4, Z0.chat_message_report_user);
        ChatRoomNavigationBarController.ChatRoomMenu.DELETE_ROOM = new ChatRoomNavigationBarController.ChatRoomMenu("DELETE_ROOM", 5, Z0.chat_message_delete_chat_room);
        ChatRoomNavigationBarController.ChatRoomMenu.$VALUES = new ChatRoomNavigationBarController.ChatRoomMenu[]{ChatRoomNavigationBarController.ChatRoomMenu.ALARM_ON, ChatRoomNavigationBarController.ChatRoomMenu.ALARM_OFF, ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_ON, ChatRoomNavigationBarController.ChatRoomMenu.BLOCK_OFF, ChatRoomNavigationBarController.ChatRoomMenu.REPORT_USER, ChatRoomNavigationBarController.ChatRoomMenu.DELETE_ROOM};
    }

    private ChatRoomNavigationBarController.ChatRoomMenu(String s, int v, int v1) {
        super(s, v);
        this.strResId = v1;
    }

    public int getStrResId() {
        return this.strResId;
    }

    public static ChatRoomNavigationBarController.ChatRoomMenu valueOf(String s) {
        return (ChatRoomNavigationBarController.ChatRoomMenu)Enum.valueOf(ChatRoomNavigationBarController.ChatRoomMenu.class, s);
    }

    public static ChatRoomNavigationBarController.ChatRoomMenu[] values() {
        return (ChatRoomNavigationBarController.ChatRoomMenu[])ChatRoomNavigationBarController.ChatRoomMenu.$VALUES.clone();
    }
}

