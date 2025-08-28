package net.daum.android.cafe.model.push;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.util.setting.SettingManager;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b*\b\u0086\u0081\u0002\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00011B+\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010$\u001A\u00020\bJ\u0006\u0010%\u001A\u00020\bJ\u0006\u0010&\u001A\u00020\bJ\u0006\u0010\'\u001A\u00020\bJ\u0006\u0010(\u001A\u00020\bJ\u0006\u0010)\u001A\u00020\bJ\u0006\u0010*\u001A\u00020\bJ\u0006\u0010+\u001A\u00020\bJ\u0006\u0010,\u001A\u00020\bJ\b\u0010-\u001A\u00020\bH\u0002J\u0006\u0010.\u001A\u00020\bJ\b\u0010/\u001A\u00020\u0003H\u0016J\u0006\u00100\u001A\u00020\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u000E\u0010\u0006\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u00062"}, d2 = {"Lnet/daum/android/cafe/model/push/PushType;", "", "startWith", "", "group", "Lnet/daum/android/cafe/model/push/PushGroup;", "desc", "isUseAppScheme", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lnet/daum/android/cafe/model/push/PushGroup;Ljava/lang/String;Z)V", "getStartWith", "()Ljava/lang/String;", "getGroup", "()Lnet/daum/android/cafe/model/push/PushGroup;", "()Z", "NEWSFEED_BBS", "NEWSFEED_USER", "NEWSFEED_KEYWORD", "NEWSFEED_HOT_ARTICLE", "NEWSFEED_INTEREST", "CAFE_ACTION_BBS_PREFIX", "CAFE_ACTION_USER_PREFIX", "CHAT_MESSAGE_FROM_USER", "CHAT_MESSAGE_FROM_GROUP", "SCHEDULE_CREATE", "SCHEDULE_MODIFY", "SCHEDULE_DELETE", "TABLE_COMMENT", "TABLE_REPLY", "OTABLE_NEW_POST", "APP_SCHEME", "TEST_CLIENT", "NOTICE", "UPDATE", "UNDEFINED", "isFeedGroup", "isMyNoticeGroup", "isTableNewPostGroup", "isScheduleGroup", "isNewComment", "isOcafeComment", "isUserChat", "isCafeChat", "isSelfTest", "isUndefined", "isPushEnabled", "toString", "isNotificationType", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PushType extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/push/PushType$Companion;", "", "<init>", "()V", "by", "Lnet/daum/android/cafe/model/push/PushType;", "type", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PushType by(String s) {
            A.checkNotNullParameter(s, "type");
            PushType[] arr_pushType = PushType.values();
            for(int v = 0; v < arr_pushType.length; ++v) {
                PushType pushType0 = arr_pushType[v];
                if(N.startsWith$default(s, pushType0.getStartWith(), false, 2, null) && !T.isBlank(s)) {
                    return pushType0 == null ? PushType.UNDEFINED : pushType0;
                }
            }
            return PushType.UNDEFINED;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[PushType.values().length];
            try {
                arr_v[PushType.NEWSFEED_BBS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.NEWSFEED_USER.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.NEWSFEED_KEYWORD.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.NEWSFEED_INTEREST.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.NEWSFEED_HOT_ARTICLE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.CAFE_ACTION_BBS_PREFIX.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.CAFE_ACTION_USER_PREFIX.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PushType.OTABLE_NEW_POST.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final a $ENTRIES;
    private static final PushType[] $VALUES;
    public static final enum PushType APP_SCHEME;
    public static final enum PushType CAFE_ACTION_BBS_PREFIX;
    public static final enum PushType CAFE_ACTION_USER_PREFIX;
    public static final enum PushType CHAT_MESSAGE_FROM_GROUP;
    public static final enum PushType CHAT_MESSAGE_FROM_USER;
    public static final Companion Companion;
    public static final enum PushType NEWSFEED_BBS;
    public static final enum PushType NEWSFEED_HOT_ARTICLE;
    public static final enum PushType NEWSFEED_INTEREST;
    public static final enum PushType NEWSFEED_KEYWORD;
    public static final enum PushType NEWSFEED_USER;
    public static final enum PushType NOTICE;
    public static final enum PushType OTABLE_NEW_POST;
    public static final enum PushType SCHEDULE_CREATE;
    public static final enum PushType SCHEDULE_DELETE;
    public static final enum PushType SCHEDULE_MODIFY;
    public static final enum PushType TABLE_COMMENT;
    public static final enum PushType TABLE_REPLY;
    public static final enum PushType TEST_CLIENT;
    public static final enum PushType UNDEFINED;
    public static final enum PushType UPDATE;
    private final String desc;
    private final PushGroup group;
    private final boolean isUseAppScheme;
    private final String startWith;

    private static final PushType[] $values() [...] // Inlined contents

    static {
        PushType.NEWSFEED_BBS = new PushType("NEWSFEED_BBS", 0, "FB", PushGroup.FEED, "즐겨찾는 게시판", false, 8, null);
        PushType.NEWSFEED_USER = new PushType("NEWSFEED_USER", 1, "FU", PushGroup.FEED, "즐겨찾는 회원", false, 8, null);
        PushType.NEWSFEED_KEYWORD = new PushType("NEWSFEED_KEYWORD", 2, "FK", PushGroup.FEED, "키워드", false, 8, null);
        PushType.NEWSFEED_HOT_ARTICLE = new PushType("NEWSFEED_HOT_ARTICLE", 3, "FH", PushGroup.FEED, "핫플", false, 8, null);
        PushType.NEWSFEED_INTEREST = new PushType("NEWSFEED_INTEREST", 4, "FI", PushGroup.NEW_COMMENT, "관심글", false, 8, null);
        PushType.CAFE_ACTION_BBS_PREFIX = new PushType("CAFE_ACTION_BBS_PREFIX", 5, "B", PushGroup.CAFE, "카페액션 게시판", false, 8, null);
        PushType.CAFE_ACTION_USER_PREFIX = new PushType("CAFE_ACTION_USER_PREFIX", 6, "U", PushGroup.CAFE, "카페액션 사용자", false, 8, null);
        PushType.CHAT_MESSAGE_FROM_USER = new PushType("CHAT_MESSAGE_FROM_USER", 7, "MP", PushGroup.CHAT, "개인쪽지", false, 8, null);
        PushType.CHAT_MESSAGE_FROM_GROUP = new PushType("CHAT_MESSAGE_FROM_GROUP", 8, "MC", PushGroup.CHAT, "단체쪽지", false, 8, null);
        PushType.SCHEDULE_CREATE = new PushType("SCHEDULE_CREATE", 9, "SC", PushGroup.SCHEDULE, "스케쥴 생성", false, 8, null);
        PushType.SCHEDULE_MODIFY = new PushType("SCHEDULE_MODIFY", 10, "SM", PushGroup.SCHEDULE, "스케쥴 수정", false, 8, null);
        PushType.SCHEDULE_DELETE = new PushType("SCHEDULE_DELETE", 11, "SD", PushGroup.SCHEDULE, "스케쥴 삭제", false, 8, null);
        PushType.TABLE_COMMENT = new PushType("TABLE_COMMENT", 12, "TC", PushGroup.APP_SCHEME, "테이블 댓글", true);
        PushType.TABLE_REPLY = new PushType("TABLE_REPLY", 13, "TO", PushGroup.APP_SCHEME, "테이블 답댓글", true);
        PushType.OTABLE_NEW_POST = new PushType("OTABLE_NEW_POST", 14, "PC", PushGroup.OTABLE_NEW_POST, "테이블 새글알림", true);
        PushType.APP_SCHEME = new PushType("APP_SCHEME", 15, "APPSCHEME", PushGroup.APP_SCHEME, "앱스킴", true);
        PushType.TEST_CLIENT = new PushType("TEST_CLIENT", 16, "_S", PushGroup.TEST, "사용자 푸시 테스트", false, 8, null);
        PushType.NOTICE = new PushType("NOTICE", 17, "NA", PushGroup.APP, "앱전체공지", false, 8, null);
        PushType.UPDATE = new PushType("UPDATE", 18, "UP", PushGroup.APP, "앱업데이트", false, 8, null);
        PushType.UNDEFINED = new PushType("UNDEFINED", 19, "UNDEFINED", PushGroup.UNDEFINED, "정의되지 않은 타입", false, 8, null);
        PushType[] arr_pushType = {PushType.NEWSFEED_BBS, PushType.NEWSFEED_USER, PushType.NEWSFEED_KEYWORD, PushType.NEWSFEED_HOT_ARTICLE, PushType.NEWSFEED_INTEREST, PushType.CAFE_ACTION_BBS_PREFIX, PushType.CAFE_ACTION_USER_PREFIX, PushType.CHAT_MESSAGE_FROM_USER, PushType.CHAT_MESSAGE_FROM_GROUP, PushType.SCHEDULE_CREATE, PushType.SCHEDULE_MODIFY, PushType.SCHEDULE_DELETE, PushType.TABLE_COMMENT, PushType.TABLE_REPLY, PushType.OTABLE_NEW_POST, PushType.APP_SCHEME, PushType.TEST_CLIENT, PushType.NOTICE, PushType.UPDATE, PushType.UNDEFINED};
        PushType.$VALUES = arr_pushType;
        A.checkNotNullParameter(arr_pushType, "entries");
        PushType.$ENTRIES = new EnumEntriesList(arr_pushType);
        PushType.Companion = new Companion(null);
    }

    private PushType(String s, int v, String s1, PushGroup pushGroup0, String s2, boolean z) {
        super(s, v);
        this.startWith = s1;
        this.group = pushGroup0;
        this.desc = s2;
        this.isUseAppScheme = z;
    }

    public PushType(String s, int v, String s1, PushGroup pushGroup0, String s2, boolean z, int v1, s s3) {
        if((v1 & 8) != 0) {
            z = false;
        }
        this(s, v, s1, pushGroup0, s2, z);
    }

    public static final PushType by(String s) {
        return PushType.Companion.by(s);
    }

    public static a getEntries() {
        return PushType.$ENTRIES;
    }

    public final PushGroup getGroup() {
        return this.group;
    }

    public final String getStartWith() {
        return this.startWith;
    }

    public final boolean isCafeChat() {
        return PushType.CHAT_MESSAGE_FROM_GROUP == this;
    }

    public final boolean isFeedGroup() {
        return this.group == PushGroup.FEED;
    }

    public final boolean isMyNoticeGroup() {
        return this.group == PushGroup.CAFE || this.group == PushGroup.NEW_COMMENT || this.group == PushGroup.CHAT;
    }

    public final boolean isNewComment() {
        return PushType.NEWSFEED_INTEREST == this;
    }

    public final boolean isNotificationType() {
        return !this.isUndefined();
    }

    public final boolean isOcafeComment() {
        return h0.listOf(new PushType[]{PushType.TABLE_COMMENT, PushType.TABLE_REPLY}).contains(this);
    }

    public final boolean isPushEnabled() {
        if(!SettingManager.isPushSetting()) {
            return false;
        }
        switch(WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SettingManager.isPushBbsFeed();
            }
            case 2: {
                return SettingManager.isPushUserFeed();
            }
            case 3: {
                return SettingManager.isPushKeywordFeed();
            }
            case 4: {
                return SettingManager.isPushInterestFeed();
            }
            case 5: {
                return SettingManager.isPushHotply();
            }
            case 6: {
                return SettingManager.isPushBbsAlim();
            }
            case 7: {
                return SettingManager.isPushUserAlim();
            }
            case 8: {
                return SettingManager.isPushOtableNewPost();
            }
            default: {
                return true;
            }
        }
    }

    public final boolean isScheduleGroup() {
        return this.group == PushGroup.SCHEDULE;
    }

    public final boolean isSelfTest() {
        return PushType.TEST_CLIENT == this;
    }

    public final boolean isTableNewPostGroup() {
        return this.group == PushGroup.OTABLE_NEW_POST;
    }

    private final boolean isUndefined() {
        return PushType.UNDEFINED == this;
    }

    public final boolean isUseAppScheme() {
        return this.isUseAppScheme;
    }

    public final boolean isUserChat() {
        return PushType.CHAT_MESSAGE_FROM_USER == this;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PushType(type=\'");
        stringBuilder0.append(this.startWith);
        stringBuilder0.append("\', group=");
        stringBuilder0.append(this.group);
        stringBuilder0.append(", desc=\'");
        return j0.r(stringBuilder0, this.desc, "\')");
    }

    public static PushType valueOf(String s) {
        return (PushType)Enum.valueOf(PushType.class, s);
    }

    public static PushType[] values() {
        return (PushType[])PushType.$VALUES.clone();
    }
}

