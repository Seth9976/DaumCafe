package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.ProfileTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00072\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "CERTIFIED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileType extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/ProfileType$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/ProfileTypeModel;", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements net.daum.android.cafe.v5.presentation.base.a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[ProfileTypeModel.values().length];
                try {
                    arr_v[ProfileTypeModel.PUBLIC.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[ProfileTypeModel.CERTIFIED.ordinal()] = 2;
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
        public Object from(a a0) {
            return this.from(((ProfileTypeModel)a0));
        }

        public ProfileType from(ProfileTypeModel profileTypeModel0) {
            A.checkNotNullParameter(profileTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[profileTypeModel0.ordinal()]) {
                case 1: {
                    return ProfileType.PUBLIC;
                }
                case 2: {
                    return ProfileType.CERTIFIED;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final ProfileType[] $VALUES;
    public static final enum ProfileType CERTIFIED;
    public static final Companion Companion;
    public static final enum ProfileType PUBLIC;

    private static final ProfileType[] $values() [...] // Inlined contents

    static {
        ProfileType.PUBLIC = new ProfileType("PUBLIC", 0);
        ProfileType.CERTIFIED = new ProfileType("CERTIFIED", 1);
        ProfileType[] arr_profileType = {ProfileType.PUBLIC, ProfileType.CERTIFIED};
        ProfileType.$VALUES = arr_profileType;
        A.checkNotNullParameter(arr_profileType, "entries");
        ProfileType.$ENTRIES = new EnumEntriesList(arr_profileType);
        ProfileType.Companion = new Companion(null);
    }

    private ProfileType(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return ProfileType.$ENTRIES;
    }

    public static ProfileType valueOf(String s) {
        return (ProfileType)Enum.valueOf(ProfileType.class, s);
    }

    public static ProfileType[] values() {
        return (ProfileType[])ProfileType.$VALUES.clone();
    }
}

