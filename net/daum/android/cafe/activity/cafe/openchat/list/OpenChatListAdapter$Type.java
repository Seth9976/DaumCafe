package net.daum.android.cafe.activity.cafe.openchat.list;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OpenChatListAdapter.Type extends Enum {
    private static final OpenChatListAdapter.Type[] $VALUES;
    public static final enum OpenChatListAdapter.Type ChatRoom;
    public static final enum OpenChatListAdapter.Type MoreLoading;

    private static OpenChatListAdapter.Type[] $values() [...] // Inlined contents

    static {
        OpenChatListAdapter.Type.ChatRoom = new OpenChatListAdapter.Type("ChatRoom", 0);
        OpenChatListAdapter.Type.MoreLoading = new OpenChatListAdapter.Type("MoreLoading", 1);
        OpenChatListAdapter.Type.$VALUES = new OpenChatListAdapter.Type[]{OpenChatListAdapter.Type.ChatRoom, OpenChatListAdapter.Type.MoreLoading};
    }

    private OpenChatListAdapter.Type(String s, int v) {
        super(s, v);
    }

    public static OpenChatListAdapter.Type getType(int v) {
        OpenChatListAdapter.Type[] arr_openChatListAdapter$Type = OpenChatListAdapter.Type.values();
        for(int v1 = 0; v1 < arr_openChatListAdapter$Type.length; ++v1) {
            OpenChatListAdapter.Type openChatListAdapter$Type0 = arr_openChatListAdapter$Type[v1];
            if(openChatListAdapter$Type0.ordinal() == v) {
                return openChatListAdapter$Type0;
            }
        }
        return OpenChatListAdapter.Type.ChatRoom;
    }

    public static OpenChatListAdapter.Type valueOf(String s) {
        return (OpenChatListAdapter.Type)Enum.valueOf(OpenChatListAdapter.Type.class, s);
    }

    public static OpenChatListAdapter.Type[] values() {
        return (OpenChatListAdapter.Type[])OpenChatListAdapter.Type.$VALUES.clone();
    }
}

