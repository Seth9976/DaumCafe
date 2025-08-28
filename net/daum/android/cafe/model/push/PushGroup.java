package net.daum.android.cafe.model.push;

import U7.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000E\b\u0086\u0081\u0002\u0018\u0000 \u000E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/model/push/PushGroup;", "", "<init>", "(Ljava/lang/String;I)V", "FEED", "CAFE", "NEW_COMMENT", "OTABLE_NEW_POST", "CHAT", "SCHEDULE", "TEST", "APP", "APP_SCHEME", "UNDEFINED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PushGroup extends Enum {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001C\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/model/push/PushGroup$Companion;", "", "<init>", "()V", "valueOfOrDefault", "Lnet/daum/android/cafe/model/push/PushGroup;", "value", "", "default", "Lkotlin/Function0;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PushGroup valueOfOrDefault(String s, a a0) {
            Object object0;
            A.checkNotNullParameter(s, "value");
            A.checkNotNullParameter(a0, "default");
            try {
                object0 = Result.constructor-impl(PushGroup.valueOf(s));
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(r.createFailure(throwable0));
            }
            Object object1 = a0.invoke();
            if(Result.isFailure-impl(object0)) {
                object0 = object1;
            }
            return (PushGroup)object0;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final PushGroup[] $VALUES;
    public static final enum PushGroup APP;
    public static final enum PushGroup APP_SCHEME;
    public static final enum PushGroup CAFE;
    public static final enum PushGroup CHAT;
    public static final Companion Companion;
    public static final enum PushGroup FEED;
    public static final enum PushGroup NEW_COMMENT;
    public static final enum PushGroup OTABLE_NEW_POST;
    public static final enum PushGroup SCHEDULE;
    public static final enum PushGroup TEST;
    public static final enum PushGroup UNDEFINED;

    private static final PushGroup[] $values() [...] // Inlined contents

    static {
        PushGroup.FEED = new PushGroup("FEED", 0);
        PushGroup.CAFE = new PushGroup("CAFE", 1);
        PushGroup.NEW_COMMENT = new PushGroup("NEW_COMMENT", 2);
        PushGroup.OTABLE_NEW_POST = new PushGroup("OTABLE_NEW_POST", 3);
        PushGroup.CHAT = new PushGroup("CHAT", 4);
        PushGroup.SCHEDULE = new PushGroup("SCHEDULE", 5);
        PushGroup.TEST = new PushGroup("TEST", 6);
        PushGroup.APP = new PushGroup("APP", 7);
        PushGroup.APP_SCHEME = new PushGroup("APP_SCHEME", 8);
        PushGroup.UNDEFINED = new PushGroup("UNDEFINED", 9);
        PushGroup[] arr_pushGroup = {PushGroup.FEED, PushGroup.CAFE, PushGroup.NEW_COMMENT, PushGroup.OTABLE_NEW_POST, PushGroup.CHAT, PushGroup.SCHEDULE, PushGroup.TEST, PushGroup.APP, PushGroup.APP_SCHEME, PushGroup.UNDEFINED};
        PushGroup.$VALUES = arr_pushGroup;
        A.checkNotNullParameter(arr_pushGroup, "entries");
        PushGroup.$ENTRIES = new EnumEntriesList(arr_pushGroup);
        PushGroup.Companion = new Companion(null);
    }

    private PushGroup(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return PushGroup.$ENTRIES;
    }

    public static PushGroup valueOf(String s) {
        return (PushGroup)Enum.valueOf(PushGroup.class, s);
    }

    public static PushGroup[] values() {
        return (PushGroup[])PushGroup.$VALUES.clone();
    }
}

