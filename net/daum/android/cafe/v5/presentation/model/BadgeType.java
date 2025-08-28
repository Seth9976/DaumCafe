package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.BadgeTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/BadgeType;", "", "<init>", "(Ljava/lang/String;I)V", "BOT", "UNKNOWN", "isValid", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BadgeType extends Enum {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/BadgeType$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/BadgeTypeModel;", "Lnet/daum/android/cafe/v5/presentation/model/BadgeType;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[BadgeTypeModel.values().length];
                try {
                    arr_v[BadgeTypeModel.BOT.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[BadgeTypeModel.UNKNOWN.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((BadgeTypeModel)a0));
        }

        public BadgeType from(BadgeTypeModel badgeTypeModel0) {
            A.checkNotNullParameter(badgeTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[badgeTypeModel0.ordinal()]) {
                case 1: {
                    return BadgeType.BOT;
                }
                case 2: {
                    return BadgeType.UNKNOWN;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final BadgeType[] $VALUES;
    public static final enum BadgeType BOT;
    public static final Companion Companion;
    public static final enum BadgeType UNKNOWN;

    private static final BadgeType[] $values() [...] // Inlined contents

    static {
        BadgeType.BOT = new BadgeType("BOT", 0);
        BadgeType.UNKNOWN = new BadgeType("UNKNOWN", 1);
        BadgeType[] arr_badgeType = {BadgeType.BOT, BadgeType.UNKNOWN};
        BadgeType.$VALUES = arr_badgeType;
        A.checkNotNullParameter(arr_badgeType, "entries");
        BadgeType.$ENTRIES = new EnumEntriesList(arr_badgeType);
        BadgeType.Companion = new Companion(null);
    }

    private BadgeType(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return BadgeType.$ENTRIES;
    }

    public final boolean isValid() {
        return this != BadgeType.UNKNOWN;
    }

    public static BadgeType valueOf(String s) {
        return (BadgeType)Enum.valueOf(BadgeType.class, s);
    }

    public static BadgeType[] values() {
        return (BadgeType[])BadgeType.$VALUES.clone();
    }
}

