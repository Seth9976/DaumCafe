package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.EducationalLevelModel;
import net.daum.android.cafe.v5.domain.model.request.EducationalLevelRequestModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00102\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0007\u001A\u00020\bJ\u0006\u0010\t\u001A\u00020\nJ\u0016\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000E2\u0006\u0010\u000F\u001A\u00020\nj\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "UNIVERSITY", "GRADUATE_UNIVERSITY", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/EducationalLevelRequestModel;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EducationalLevel extends Enum implements Parcelable {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/EducationalLevel;", "model", "Lnet/daum/android/cafe/v5/domain/model/EducationalLevelModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[EducationalLevelModel.values().length];
                try {
                    arr_v[EducationalLevelModel.UNIVERSITY.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[EducationalLevelModel.GRADUATE_UNIVERSITY.ordinal()] = 2;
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

        public final EducationalLevel from(EducationalLevelModel educationalLevelModel0) {
            A.checkNotNullParameter(educationalLevelModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[educationalLevelModel0.ordinal()]) {
                case 1: {
                    return EducationalLevel.UNIVERSITY;
                }
                case 2: {
                    return EducationalLevel.GRADUATE_UNIVERSITY;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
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

        public final EducationalLevel createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return EducationalLevel.valueOf(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final EducationalLevel[] newArray(int v) {
            return new EducationalLevel[v];
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.EducationalLevel.WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[EducationalLevel.values().length];
            try {
                arr_v[EducationalLevel.UNIVERSITY.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EducationalLevel.GRADUATE_UNIVERSITY.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            net.daum.android.cafe.v5.presentation.model.EducationalLevel.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final a $ENTRIES;
    private static final EducationalLevel[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    public static final enum EducationalLevel GRADUATE_UNIVERSITY;
    public static final enum EducationalLevel UNIVERSITY;

    private static final EducationalLevel[] $values() [...] // Inlined contents

    static {
        EducationalLevel.UNIVERSITY = new EducationalLevel("UNIVERSITY", 0);
        EducationalLevel.GRADUATE_UNIVERSITY = new EducationalLevel("GRADUATE_UNIVERSITY", 1);
        EducationalLevel[] arr_educationalLevel = {EducationalLevel.UNIVERSITY, EducationalLevel.GRADUATE_UNIVERSITY};
        EducationalLevel.$VALUES = arr_educationalLevel;
        A.checkNotNullParameter(arr_educationalLevel, "entries");
        EducationalLevel.$ENTRIES = new EnumEntriesList(arr_educationalLevel);
        EducationalLevel.Companion = new Companion(null);
        EducationalLevel.CREATOR = new Creator();
    }

    private EducationalLevel(String s, int v) {
        super(s, v);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static a getEntries() {
        return EducationalLevel.$ENTRIES;
    }

    public final EducationalLevelRequestModel toRequestModel() {
        switch(net.daum.android.cafe.v5.presentation.model.EducationalLevel.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return EducationalLevelRequestModel.UNIVERSITY;
            }
            case 2: {
                return EducationalLevelRequestModel.GRADUATE_UNIVERSITY;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static EducationalLevel valueOf(String s) {
        return (EducationalLevel)Enum.valueOf(EducationalLevel.class, s);
    }

    public static EducationalLevel[] values() {
        return (EducationalLevel[])EducationalLevel.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

