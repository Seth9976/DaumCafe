package net.daum.android.cafe.model.article;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class CommentEntityMetaType extends Enum {
    private static final CommentEntityMetaType[] $VALUES;
    public static final enum CommentEntityMetaType EDIT;
    public static final enum CommentEntityMetaType REPLY;
    public static final enum CommentEntityMetaType WRITE;

    private static CommentEntityMetaType[] $values() [...] // Inlined contents

    static {
        CommentEntityMetaType.WRITE = new CommentEntityMetaType("WRITE", 0);
        CommentEntityMetaType.REPLY = new CommentEntityMetaType("REPLY", 1);
        CommentEntityMetaType.EDIT = new CommentEntityMetaType("EDIT", 2);
        CommentEntityMetaType.$VALUES = new CommentEntityMetaType[]{CommentEntityMetaType.WRITE, CommentEntityMetaType.REPLY, CommentEntityMetaType.EDIT};
    }

    private CommentEntityMetaType(String s, int v) {
        super(s, v);
    }

    public static CommentEntityMetaType valueOf(String s) {
        return (CommentEntityMetaType)Enum.valueOf(CommentEntityMetaType.class, s);
    }

    public static CommentEntityMetaType[] values() {
        return (CommentEntityMetaType[])CommentEntityMetaType.$VALUES.clone();
    }
}

