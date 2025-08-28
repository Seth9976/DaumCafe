package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserGender;", "", "<init>", "(Ljava/lang/String;I)V", "Female", "Male", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserGender extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserGender$Companion;", "", "<init>", "()V", "fromString", "Lnet/daum/android/cafe/v5/presentation/model/UserGender;", "genderString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UserGender fromString(String s) {
            A.checkNotNullParameter(s, "genderString");
            if(A.areEqual(s, "F")) {
                return UserGender.Female;
            }
            return A.areEqual(s, "M") ? UserGender.Male : UserGender.Male;
        }
    }

    private static final a $ENTRIES;
    private static final UserGender[] $VALUES;
    public static final Companion Companion;
    public static final enum UserGender Female;
    public static final enum UserGender Male;

    private static final UserGender[] $values() [...] // Inlined contents

    static {
        UserGender.Female = new UserGender("Female", 0);
        UserGender.Male = new UserGender("Male", 1);
        UserGender[] arr_userGender = {UserGender.Female, UserGender.Male};
        UserGender.$VALUES = arr_userGender;
        A.checkNotNullParameter(arr_userGender, "entries");
        UserGender.$ENTRIES = new EnumEntriesList(arr_userGender);
        UserGender.Companion = new Companion(null);
    }

    private UserGender(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return UserGender.$ENTRIES;
    }

    public static UserGender valueOf(String s) {
        return (UserGender)Enum.valueOf(UserGender.class, s);
    }

    public static UserGender[] values() {
        return (UserGender[])UserGender.$VALUES.clone();
    }
}

