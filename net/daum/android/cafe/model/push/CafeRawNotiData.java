package net.daum.android.cafe.model.push;

import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u00AB\u0001\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0002\u001A\u00020\u001AH\u0016J\n\u0010\u001B\u001A\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u001C\u001A\u0004\u0018\u00010\u0003J\u0006\u0010\u001D\u001A\u00020\u0003J\u0006\u0010\u001E\u001A\u00020\u0003J\u0006\u0010\u001F\u001A\u00020\u0003J\u0006\u0010 \u001A\u00020\tJ\u0006\u0010!\u001A\u00020\u0003J\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010J\u0006\u0010\u0012\u001A\u00020\u0003J\b\u0010\"\u001A\u00020#H\u0016J\u0006\u0010$\u001A\u00020\u0001J\b\u0010%\u001A\u00020&H\u0016R\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001A\u00020\u0003X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001A\u00020\u0003X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0007\u001A\u0004\u0018\u00010\u0003X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0012\u0010\b\u001A\u0004\u0018\u00010\tX\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010\u0019R\u0012\u0010\n\u001A\u0004\u0018\u00010\tX\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\r\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001A\u0004\u0018\u00010\tX\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u0012\u001A\u0004\u0018\u00010\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006\'"}, d2 = {"Lnet/daum/android/cafe/model/push/CafeRawNotiData;", "Lnet/daum/android/cafe/model/push/NotiData;", "type", "", "grpid", "title", "content", "appURL", "tableId", "", "postId", "grpcode", "fldid", "fldtype", "dataid", "chatInfo", "Lnet/daum/android/cafe/model/push/NotiChatInfo;", "scheduleid", "dataKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/push/NotiChatInfo;Ljava/lang/Long;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getAppURL", "Ljava/lang/Long;", "Lnet/daum/android/cafe/model/push/PushType;", "rawType", "grpId", "grpCode", "fldId", "fldType", "scheduleId", "dataId", "onCompleted", "", "createNotiDataByType", "getNotificationId", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeRawNotiData implements NotiData {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[PushType.values().length];
            try {
                arr_v[PushType.APP_SCHEME.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.OTABLE_NEW_POST.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 8;
    private final String appURL;
    private final NotiChatInfo chatInfo;
    private final String content;
    private final String dataKey;
    private final String dataid;
    private final String fldid;
    private final String fldtype;
    private final String grpcode;
    private final String grpid;
    private final Long postId;
    private final Long scheduleid;
    private final Long tableId;
    private final String title;
    private final String type;

    public CafeRawNotiData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x3FFF, null);
    }

    public CafeRawNotiData(String s, String s1, String s2, String s3, String s4, Long long0, Long long1, String s5, String s6, String s7, String s8, NotiChatInfo notiChatInfo0, Long long2, String s9) {
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        super();
        this.type = s;
        this.grpid = s1;
        this.title = s2;
        this.content = s3;
        this.appURL = s4;
        this.tableId = long0;
        this.postId = long1;
        this.grpcode = s5;
        this.fldid = s6;
        this.fldtype = s7;
        this.dataid = s8;
        this.chatInfo = notiChatInfo0;
        this.scheduleid = long2;
        this.dataKey = s9;
    }

    public CafeRawNotiData(String s, String s1, String s2, String s3, String s4, Long long0, Long long1, String s5, String s6, String s7, String s8, NotiChatInfo notiChatInfo0, Long long2, String s9, int v, s s10) {
        this(((v & 1) == 0 ? s : null), ((v & 2) == 0 ? s1 : null), ((v & 4) == 0 ? s2 : ""), ((v & 8) == 0 ? s3 : ""), ((v & 16) == 0 ? s4 : null), ((v & 0x20) == 0 ? long0 : 0L), ((v & 0x40) == 0 ? long1 : 0L), ((v & 0x80) == 0 ? s5 : null), ((v & 0x100) == 0 ? s6 : null), ((v & 0x200) == 0 ? s7 : null), ((v & 0x400) == 0 ? s8 : null), ((v & 0x800) == 0 ? notiChatInfo0 : null), ((v & 0x1000) == 0 ? long2 : 0L), ((v & 0x2000) == 0 ? s9 : null));
    }

    public final NotiChatInfo chatInfo() {
        return this.chatInfo;
    }

    public final NotiData createNotiDataByType() {
        String s = "";
        switch(WhenMappings.$EnumSwitchMapping$0[this.type().ordinal()]) {
            case 1: {
                String s1 = this.getTitle();
                String s2 = this.getContent();
                String s3 = this.getAppURL();
                if(s3 != null) {
                    s = s3;
                }
                return new AppSchemeNotiData(s1, s2, s, this.type);
            }
            case 2: {
                String s4 = this.getTitle();
                String s5 = this.getContent();
                String s6 = this.getAppURL();
                String s7 = s6 == null ? "" : s6;
                long v = this.tableId == null ? 0L : ((long)this.tableId);
                return this.postId == null ? new OtableNewPostNotiData(s4, s5, s7, this.type, v, 0L) : new OtableNewPostNotiData(s4, s5, s7, this.type, v, ((long)this.postId));
            }
            default: {
                return this;
            }
        }
    }

    public final String dataId() {
        return this.dataid == null ? "" : this.dataid;
    }

    public final String dataKey() {
        return this.dataKey == null ? "" : this.dataKey;
    }

    public final String fldId() {
        return this.fldid == null ? "" : this.fldid;
    }

    public final String fldType() {
        return this.fldtype == null ? "" : this.fldtype;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getAppURL() {
        return this.appURL;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getContent() {
        return this.content;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public int getNotificationId() {
        PushType pushType0 = this.type();
        String s = this.grpCode();
        String s1 = this.fldId();
        String s2 = this.dataId();
        NotiChatInfo notiChatInfo0 = this.chatInfo();
        return notiChatInfo0 == null ? Objects.hash(new Object[]{pushType0, s, s1, s2, null}) : Objects.hash(new Object[]{pushType0, s, s1, s2, notiChatInfo0.getTargetUserid()});
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getTitle() {
        return this.title;
    }

    public final String grpCode() {
        return this.grpcode == null ? "" : this.grpcode;
    }

    public final String grpId() {
        return this.grpid;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public boolean isAppNotice() {
        return NotiData.super.isAppNotice();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public boolean isAppUpdate() {
        return NotiData.super.isAppUpdate();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public boolean isMyNoticeGroup() {
        return NotiData.super.isMyNoticeGroup();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public void onCompleted() {
        NotiChatInfo notiChatInfo0 = this.chatInfo;
        if(notiChatInfo0 != null) {
            notiChatInfo0.determineTypeFromPush(this.type());
        }
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String rawType() {
        return this.type;
    }

    public final long scheduleId() {
        return this.scheduleid == null ? 0L : ((long)this.scheduleid);
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public MainTab startTab() {
        return NotiData.super.startTab();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public PushType type() {
        return PushType.Companion.by((this.type == null ? "" : this.type));
    }
}

