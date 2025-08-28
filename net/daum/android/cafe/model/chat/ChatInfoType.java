package net.daum.android.cafe.model.chat;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ChatInfoType extends Enum {
    private static final ChatInfoType[] $VALUES;
    public static final enum ChatInfoType CafeChat;
    public static final enum ChatInfoType UserChat;
    private final int id;

    private static ChatInfoType[] $values() [...] // Inlined contents

    static {
        ChatInfoType.UserChat = new ChatInfoType("UserChat", 0, 0);
        ChatInfoType.CafeChat = new ChatInfoType("CafeChat", 1, 1);
        ChatInfoType.$VALUES = new ChatInfoType[]{ChatInfoType.UserChat, ChatInfoType.CafeChat};
    }

    private ChatInfoType(String s, int v, int v1) {
        super(s, v);
        this.id = v1;
    }

    public int getId() {
        return this.id;
    }

    public static ChatInfoType valueOf(String s) {
        return (ChatInfoType)Enum.valueOf(ChatInfoType.class, s);
    }

    public static ChatInfoType[] values() {
        return (ChatInfoType[])ChatInfoType.$VALUES.clone();
    }
}

