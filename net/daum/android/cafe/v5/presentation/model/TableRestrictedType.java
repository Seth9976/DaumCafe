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
import net.daum.android.cafe.v5.domain.model.TableRestrictedTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00112\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\b\u001A\u00020\tJ\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u000Bj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "isTemporaryRestricted", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableRestrictedType extends Enum implements Parcelable {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "model", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[TableRestrictedTypeModel.values().length];
                try {
                    arr_v[TableRestrictedTypeModel.NORMAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[TableRestrictedTypeModel.TEMPORARY_RESTRICTED.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[TableRestrictedTypeModel.ADMIN_DELETED.ordinal()] = 3;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[TableRestrictedTypeModel.DELETED.ordinal()] = 4;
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

        public final TableRestrictedType from(TableRestrictedTypeModel tableRestrictedTypeModel0) {
            A.checkNotNullParameter(tableRestrictedTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[tableRestrictedTypeModel0.ordinal()]) {
                case 1: {
                    return null;
                }
                case 2: {
                    return TableRestrictedType.TEMPORARY_RESTRICTED;
                }
                case 3: {
                    return TableRestrictedType.ADMIN_DELETED;
                }
                case 4: {
                    return TableRestrictedType.DELETED;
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

        public final TableRestrictedType createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return TableRestrictedType.valueOf(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableRestrictedType[] newArray(int v) {
            return new TableRestrictedType[v];
        }
    }

    private static final a $ENTRIES;
    private static final TableRestrictedType[] $VALUES;
    public static final enum TableRestrictedType ADMIN_DELETED;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    public static final enum TableRestrictedType DELETED;
    public static final enum TableRestrictedType TEMPORARY_RESTRICTED;

    private static final TableRestrictedType[] $values() [...] // Inlined contents

    static {
        TableRestrictedType.TEMPORARY_RESTRICTED = new TableRestrictedType("TEMPORARY_RESTRICTED", 0);
        TableRestrictedType.ADMIN_DELETED = new TableRestrictedType("ADMIN_DELETED", 1);
        TableRestrictedType.DELETED = new TableRestrictedType("DELETED", 2);
        TableRestrictedType[] arr_tableRestrictedType = {TableRestrictedType.TEMPORARY_RESTRICTED, TableRestrictedType.ADMIN_DELETED, TableRestrictedType.DELETED};
        TableRestrictedType.$VALUES = arr_tableRestrictedType;
        A.checkNotNullParameter(arr_tableRestrictedType, "entries");
        TableRestrictedType.$ENTRIES = new EnumEntriesList(arr_tableRestrictedType);
        TableRestrictedType.Companion = new Companion(null);
        TableRestrictedType.CREATOR = new Creator();
    }

    private TableRestrictedType(String s, int v) {
        super(s, v);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static a getEntries() {
        return TableRestrictedType.$ENTRIES;
    }

    public final boolean isTemporaryRestricted() {
        return this == TableRestrictedType.TEMPORARY_RESTRICTED;
    }

    public static TableRestrictedType valueOf(String s) {
        return (TableRestrictedType)Enum.valueOf(TableRestrictedType.class, s);
    }

    public static TableRestrictedType[] values() {
        return (TableRestrictedType[])TableRestrictedType.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

