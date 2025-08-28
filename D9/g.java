package D9;

import net.daum.android.cafe.activity.cafe.openchat.list.OpenChatListAdapter.Type;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[OpenChatListAdapter.Type.values().length];
        g.a = arr_v;
        try {
            arr_v[OpenChatListAdapter.Type.ChatRoom.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[OpenChatListAdapter.Type.MoreLoading.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

