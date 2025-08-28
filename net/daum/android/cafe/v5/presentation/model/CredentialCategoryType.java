package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryType;", "", "<init>", "(Ljava/lang/String;I)V", "ENROLL", "ALUMNI", "toCredentialCategory", "Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CredentialCategoryType extends Enum {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryType$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryTypeModel;", "Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryType;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[CredentialCategoryTypeModel.values().length];
                try {
                    arr_v[CredentialCategoryTypeModel.ENROLL.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[CredentialCategoryTypeModel.ALUMNI.ordinal()] = 2;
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
            return this.from(((CredentialCategoryTypeModel)a0));
        }

        public CredentialCategoryType from(CredentialCategoryTypeModel credentialCategoryTypeModel0) {
            A.checkNotNullParameter(credentialCategoryTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[credentialCategoryTypeModel0.ordinal()]) {
                case 1: {
                    return CredentialCategoryType.ENROLL;
                }
                case 2: {
                    return CredentialCategoryType.ALUMNI;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.CredentialCategoryType.WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[CredentialCategoryType.values().length];
            try {
                arr_v[CredentialCategoryType.ENROLL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[CredentialCategoryType.ALUMNI.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            net.daum.android.cafe.v5.presentation.model.CredentialCategoryType.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final CredentialCategoryType[] $VALUES;
    public static final enum CredentialCategoryType ALUMNI;
    public static final Companion Companion;
    public static final enum CredentialCategoryType ENROLL;

    private static final CredentialCategoryType[] $values() [...] // Inlined contents

    static {
        CredentialCategoryType.ENROLL = new CredentialCategoryType("ENROLL", 0);
        CredentialCategoryType.ALUMNI = new CredentialCategoryType("ALUMNI", 1);
        CredentialCategoryType[] arr_credentialCategoryType = {CredentialCategoryType.ENROLL, CredentialCategoryType.ALUMNI};
        CredentialCategoryType.$VALUES = arr_credentialCategoryType;
        A.checkNotNullParameter(arr_credentialCategoryType, "entries");
        CredentialCategoryType.$ENTRIES = new EnumEntriesList(arr_credentialCategoryType);
        CredentialCategoryType.Companion = new Companion(null);
    }

    private CredentialCategoryType(String s, int v) {
        super(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CredentialCategoryType.$ENTRIES;
    }

    public final CredentialCategoryConditionType toCredentialCategory() {
        switch(net.daum.android.cafe.v5.presentation.model.CredentialCategoryType.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return CredentialCategoryConditionType.ENROLL;
            }
            case 2: {
                return CredentialCategoryConditionType.ALUMNI;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static CredentialCategoryType valueOf(String s) {
        return (CredentialCategoryType)Enum.valueOf(CredentialCategoryType.class, s);
    }

    public static CredentialCategoryType[] values() {
        return (CredentialCategoryType[])CredentialCategoryType.$VALUES.clone();
    }
}

