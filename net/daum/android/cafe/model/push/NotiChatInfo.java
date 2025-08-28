package net.daum.android.cafe.model.push;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.chat.ChatInfoType;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0013\u001A\u00020\u0014J\u0006\u0010\u0015\u001A\u00020\u0014J\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0019R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\b\"\u0004\b\f\u0010\nR\u001A\u0010\r\u001A\u00020\u000EX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/model/push/NotiChatInfo;", "", "grpid", "", "targetUserid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGrpid", "()Ljava/lang/String;", "setGrpid", "(Ljava/lang/String;)V", "getTargetUserid", "setTargetUserid", "type", "Lnet/daum/android/cafe/model/chat/ChatInfoType;", "getType", "()Lnet/daum/android/cafe/model/chat/ChatInfoType;", "setType", "(Lnet/daum/android/cafe/model/chat/ChatInfoType;)V", "isCafeChat", "", "isUserChat", "determineTypeFromPush", "", "pushType", "Lnet/daum/android/cafe/model/push/PushType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotiChatInfo {
    public static final int $stable = 8;
    private String grpid;
    private String targetUserid;
    private ChatInfoType type;

    public NotiChatInfo() {
        this(null, null, 3, null);
    }

    public NotiChatInfo(String s, String s1) {
        super();
        this.grpid = s;
        this.targetUserid = s1;
        this.type = ChatInfoType.UserChat;
    }

    public NotiChatInfo(String s, String s1, int v, s s2) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            s1 = "";
        }
        this(s, s1);
    }

    public final void determineTypeFromPush(PushType pushType0) {
        A.checkNotNullParameter(pushType0, "pushType");
        if(PushType.CHAT_MESSAGE_FROM_GROUP == pushType0) {
            this.type = ChatInfoType.CafeChat;
            return;
        }
        this.type = ChatInfoType.UserChat;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getTargetUserid() {
        return this.targetUserid;
    }

    public final ChatInfoType getType() {
        return this.type;
    }

    public final boolean isCafeChat() {
        return this.type == ChatInfoType.CafeChat;
    }

    public final boolean isUserChat() {
        return this.type == ChatInfoType.UserChat;
    }

    public final void setGrpid(String s) {
        this.grpid = s;
    }

    public final void setTargetUserid(String s) {
        this.targetUserid = s;
    }

    public final void setType(ChatInfoType chatInfoType0) {
        A.checkNotNullParameter(chatInfoType0, "<set-?>");
        this.type = chatInfoType0;
    }
}

