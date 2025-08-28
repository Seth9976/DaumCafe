package net.daum.android.cafe.model.push;

import android.net.Uri;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B1\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000E\u001A\u00020\u000FH\u0016J\b\u0010\u0006\u001A\u00020\u0010H\u0016J\n\u0010\u0011\u001A\u0004\u0018\u00010\u0003H\u0016J\u0006\u0010\r\u001A\u00020\u0012J\b\u0010\u0013\u001A\u00020\u0014H\u0016R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0014\u0010\u0005\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\n¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/model/push/AppSchemeNotiData;", "Lnet/daum/android/cafe/model/push/NotiData;", "title", "", "content", "appURL", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getAppURL", "getType", "getNotificationId", "", "Lnet/daum/android/cafe/model/push/PushType;", "rawType", "Lnet/daum/android/cafe/model/push/AppSchemeNotiData$Type;", "startTab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "Type", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AppSchemeNotiData implements NotiData {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/model/push/AppSchemeNotiData$Type;", "", "<init>", "(Ljava/lang/String;I)V", "OCAFE", "HOME", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Type extends Enum {
        private static final a $ENTRIES;
        private static final Type[] $VALUES;
        public static final enum Type HOME;
        public static final enum Type OCAFE;

        private static final Type[] $values() [...] // Inlined contents

        static {
            Type.OCAFE = new Type("OCAFE", 0);
            Type.HOME = new Type("HOME", 1);
            Type[] arr_appSchemeNotiData$Type = {Type.OCAFE, Type.HOME};
            Type.$VALUES = arr_appSchemeNotiData$Type;
            A.checkNotNullParameter(arr_appSchemeNotiData$Type, "entries");
            Type.$ENTRIES = new EnumEntriesList(arr_appSchemeNotiData$Type);
        }

        private Type(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return Type.$ENTRIES;
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
            return (Type[])Type.$VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[Type.values().length];
            try {
                arr_v[Type.OCAFE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable;
    private final String appURL;
    private final String content;
    private final String title;
    private final String type;

    public AppSchemeNotiData() {
        this(null, null, null, null, 15, null);
    }

    public AppSchemeNotiData(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "appURL");
        super();
        this.title = s;
        this.content = s1;
        this.appURL = s2;
        this.type = s3;
    }

    public AppSchemeNotiData(String s, String s1, String s2, String s3, int v, s s4) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            s1 = "";
        }
        if((v & 4) != 0) {
            s2 = "";
        }
        if((v & 8) != 0) {
            s3 = null;
        }
        this(s, s1, s2, s3);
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
        return Objects.hash(new Object[]{this.getAppURL()});
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final Type getType() {
        String s = Uri.parse(this.getAppURL()).getHost();
        if(s != null) {
            switch(s) {
                case "tablecomments": 
                case "tablehome": 
                case "tablepost": {
                    return Type.OCAFE;
                }
                default: {
                    return Type.HOME;
                }
            }
        }
        return Type.HOME;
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
        NotiData.super.onCompleted();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String rawType() {
        return this.type;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public MainTab startTab() {
        return WhenMappings.$EnumSwitchMapping$0[this.getType().ordinal()] == 1 ? MainTab.OCAFE : MainTab.HOME;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public PushType type() {
        return PushType.Companion.by((this.type == null ? "" : this.type));
    }
}

