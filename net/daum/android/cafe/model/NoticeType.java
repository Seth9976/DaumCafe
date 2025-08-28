package net.daum.android.cafe.model;

import java.util.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class NoticeType extends Enum {
    private static final NoticeType[] $VALUES;
    public static final enum NoticeType NORMAL;
    public static final enum NoticeType NOTICE;

    private static NoticeType[] $values() [...] // Inlined contents

    static {
        NoticeType.NOTICE = new NoticeType() {
            public String title;

            {
                this("NOTICE", 0);
            }

            {
                super(s, v, 0);
            }

            @Override  // net.daum.android.cafe.model.NoticeType
            public String getMessage() {
                return this.title;
            }

            @Override  // net.daum.android.cafe.model.NoticeType
            public void setMessageList(List list0) {
                this.title = ((Article)list0.get(((int)(Math.random() * ((double)list0.size()))))).getPlainTextOfName();
            }
        };
        NoticeType.NORMAL = new NoticeType() {
            {
                this("NORMAL", 1);
            }

            {
                super(s, v, 0);
            }

            @Override  // net.daum.android.cafe.model.NoticeType
            public String getMessage() {
                return null;
            }

            @Override  // net.daum.android.cafe.model.NoticeType
            public void setMessageList(List list0) {
            }
        };
        NoticeType.$VALUES = new NoticeType[]{NoticeType.NOTICE, NoticeType.NORMAL};
    }

    private NoticeType(String s, int v) {
        super(s, v);
    }

    public NoticeType(String s, int v, int v1) {
        this(s, v);
    }

    public abstract String getMessage();

    public boolean isNotice() {
        return this.equals(NoticeType.NOTICE);
    }

    public abstract void setMessageList(List arg1);

    public static NoticeType valueOf(String s) {
        return (NoticeType)Enum.valueOf(NoticeType.class, s);
    }

    public static NoticeType[] values() {
        return (NoticeType[])NoticeType.$VALUES.clone();
    }
}

