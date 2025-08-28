package net.daum.android.cafe.model.chat;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ChatMessageType extends Enum {
    private static final ChatMessageType[] $VALUES;
    public static final enum ChatMessageType BookMark;
    public static final enum ChatMessageType CafeText;
    public static final enum ChatMessageType TargetText;
    public static final enum ChatMessageType TimeLine;
    public static final enum ChatMessageType Undefined;
    public static final enum ChatMessageType UserText;
    private final int id;

    private static ChatMessageType[] $values() [...] // Inlined contents

    static {
        ChatMessageType.Undefined = new ChatMessageType("Undefined", 0, -1);
        ChatMessageType.TimeLine = new ChatMessageType("TimeLine", 1, 0);
        ChatMessageType.BookMark = new ChatMessageType("BookMark", 2, 1);
        ChatMessageType.UserText = new ChatMessageType("UserText", 3, 2);
        ChatMessageType.TargetText = new ChatMessageType("TargetText", 4, 3);
        ChatMessageType.CafeText = new ChatMessageType("CafeText", 5, 4);
        ChatMessageType.$VALUES = new ChatMessageType[]{ChatMessageType.Undefined, ChatMessageType.TimeLine, ChatMessageType.BookMark, ChatMessageType.UserText, ChatMessageType.TargetText, ChatMessageType.CafeText};
    }

    private ChatMessageType(String s, int v, int v1) {
        super(s, v);
        this.id = v1;
    }

    public int getId() {
        return this.id;
    }

    public static ChatMessageType valueOf(String s) {
        return (ChatMessageType)Enum.valueOf(ChatMessageType.class, s);
    }

    public static ChatMessageType[] values() {
        return (ChatMessageType[])ChatMessageType.$VALUES.clone();
    }
}

