package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryConditionTypeModel;
import net.daum.android.cafe.v5.domain.model.request.CredentialCategoryRequestModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000E\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BJ\u0006\u0010\f\u001A\u00020\rJ\u0006\u0010\u000E\u001A\u00020\u000FJ\u0016\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u000Fj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "ENROLL", "ALUMNI", "ENROLL_OR_ALUMNI", "toCredentialCategoryString", "", "context", "Landroid/content/Context;", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/CredentialCategoryRequestModel;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CredentialCategoryConditionType extends Enum implements Parcelable {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType$Companion;", "", "<init>", "()V", "get", "Lnet/daum/android/cafe/v5/presentation/model/CredentialCategoryConditionType;", "ordinal", "", "from", "model", "Lnet/daum/android/cafe/v5/domain/model/CredentialCategoryConditionTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[CredentialCategoryConditionTypeModel.values().length];
                try {
                    arr_v[CredentialCategoryConditionTypeModel.ENROLL.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[CredentialCategoryConditionTypeModel.ALUMNI.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[CredentialCategoryConditionTypeModel.ENROLL_OR_ALUMNI.ordinal()] = 3;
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

        public final CredentialCategoryConditionType from(CredentialCategoryConditionTypeModel credentialCategoryConditionTypeModel0) {
            A.checkNotNullParameter(credentialCategoryConditionTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[credentialCategoryConditionTypeModel0.ordinal()]) {
                case 1: {
                    return CredentialCategoryConditionType.ENROLL;
                }
                case 2: {
                    return CredentialCategoryConditionType.ALUMNI;
                }
                case 3: {
                    return CredentialCategoryConditionType.ENROLL_OR_ALUMNI;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        public final CredentialCategoryConditionType get(int v) {
            return CredentialCategoryConditionType.values()[v];
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final CredentialCategoryConditionType createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return CredentialCategoryConditionType.valueOf(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final CredentialCategoryConditionType[] newArray(int v) {
            return new CredentialCategoryConditionType[v];
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.CredentialCategoryConditionType.WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[CredentialCategoryConditionType.values().length];
            try {
                arr_v[CredentialCategoryConditionType.ENROLL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[CredentialCategoryConditionType.ENROLL_OR_ALUMNI.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[CredentialCategoryConditionType.ALUMNI.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            net.daum.android.cafe.v5.presentation.model.CredentialCategoryConditionType.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final a $ENTRIES;
    private static final CredentialCategoryConditionType[] $VALUES;
    public static final enum CredentialCategoryConditionType ALUMNI;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    public static final enum CredentialCategoryConditionType ENROLL;
    public static final enum CredentialCategoryConditionType ENROLL_OR_ALUMNI;

    private static final CredentialCategoryConditionType[] $values() [...] // Inlined contents

    static {
        CredentialCategoryConditionType.ENROLL = new CredentialCategoryConditionType("ENROLL", 0);
        CredentialCategoryConditionType.ALUMNI = new CredentialCategoryConditionType("ALUMNI", 1);
        CredentialCategoryConditionType.ENROLL_OR_ALUMNI = new CredentialCategoryConditionType("ENROLL_OR_ALUMNI", 2);
        CredentialCategoryConditionType[] arr_credentialCategoryConditionType = {CredentialCategoryConditionType.ENROLL, CredentialCategoryConditionType.ALUMNI, CredentialCategoryConditionType.ENROLL_OR_ALUMNI};
        CredentialCategoryConditionType.$VALUES = arr_credentialCategoryConditionType;
        A.checkNotNullParameter(arr_credentialCategoryConditionType, "entries");
        CredentialCategoryConditionType.$ENTRIES = new EnumEntriesList(arr_credentialCategoryConditionType);
        CredentialCategoryConditionType.Companion = new Companion(null);
        CredentialCategoryConditionType.CREATOR = new Creator();
    }

    private CredentialCategoryConditionType(String s, int v) {
        super(s, v);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static a getEntries() {
        return CredentialCategoryConditionType.$ENTRIES;
    }

    public final String toCredentialCategoryString(Context context0) {
        int v;
        A.checkNotNullParameter(context0, "context");
        switch(net.daum.android.cafe.v5.presentation.model.CredentialCategoryConditionType.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                v = Z0.CertifiedTableEnterConditionFragment_university_enroll;
                break;
            }
            case 2: {
                v = Z0.CertifiedTableEnterConditionFragment_university_enroll_alumni;
                break;
            }
            case 3: {
                v = Z0.CertifiedTableEnterConditionFragment_university_alumni;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        String s = context0.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public final CredentialCategoryRequestModel toRequestModel() {
        switch(net.daum.android.cafe.v5.presentation.model.CredentialCategoryConditionType.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return CredentialCategoryRequestModel.ENROLL;
            }
            case 2: {
                return CredentialCategoryRequestModel.ENROLL_OR_ALUMNI;
            }
            case 3: {
                return CredentialCategoryRequestModel.ALUMNI;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static CredentialCategoryConditionType valueOf(String s) {
        return (CredentialCategoryConditionType)Enum.valueOf(CredentialCategoryConditionType.class, s);
    }

    public static CredentialCategoryConditionType[] values() {
        return (CredentialCategoryConditionType[])CredentialCategoryConditionType.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

