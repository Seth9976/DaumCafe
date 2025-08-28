package net.daum.android.cafe.activity.chat.manager;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ChatRoomManager.MessageLoadingType extends Enum {
    private static final ChatRoomManager.MessageLoadingType[] $VALUES;
    public static final enum ChatRoomManager.MessageLoadingType Initial;
    public static final enum ChatRoomManager.MessageLoadingType Next;
    public static final enum ChatRoomManager.MessageLoadingType Previous;
    public static final enum ChatRoomManager.MessageLoadingType Recent;

    private static ChatRoomManager.MessageLoadingType[] $values() [...] // Inlined contents

    static {
        ChatRoomManager.MessageLoadingType.Initial = new ChatRoomManager.MessageLoadingType("Initial", 0);
        ChatRoomManager.MessageLoadingType.Recent = new ChatRoomManager.MessageLoadingType("Recent", 1);
        ChatRoomManager.MessageLoadingType.Previous = new ChatRoomManager.MessageLoadingType("Previous", 2);
        ChatRoomManager.MessageLoadingType.Next = new ChatRoomManager.MessageLoadingType("Next", 3);
        ChatRoomManager.MessageLoadingType.$VALUES = new ChatRoomManager.MessageLoadingType[]{ChatRoomManager.MessageLoadingType.Initial, ChatRoomManager.MessageLoadingType.Recent, ChatRoomManager.MessageLoadingType.Previous, ChatRoomManager.MessageLoadingType.Next};
    }

    private ChatRoomManager.MessageLoadingType(String s, int v) {
        super(s, v);
    }

    public static ChatRoomManager.MessageLoadingType valueOf(String s) {
        return (ChatRoomManager.MessageLoadingType)Enum.valueOf(ChatRoomManager.MessageLoadingType.class, s);
    }

    public static ChatRoomManager.MessageLoadingType[] values() {
        return (ChatRoomManager.MessageLoadingType[])ChatRoomManager.MessageLoadingType.$VALUES.clone();
    }
}

