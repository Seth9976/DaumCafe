package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \r2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0006\u001A\u00020\u0007J\u0016\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\u0007j\u0002\b\u0005¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "IDENTITY_VERIFICATION", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableOptionType extends Enum implements Parcelable {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableOptionType$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;", "rawType", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TableOptionType from(String s) {
            A.checkNotNullParameter(s, "rawType");
            for(Object object0: TableOptionType.getEntries()) {
                if(A.areEqual(((TableOptionType)object0).name(), s)) {
                    return (TableOptionType)object0;
                }
                if(false) {
                    break;
                }
            }
            return null;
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

        public final TableOptionType createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return TableOptionType.valueOf(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableOptionType[] newArray(int v) {
            return new TableOptionType[v];
        }
    }

    private static final a $ENTRIES;
    private static final TableOptionType[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    public static final enum TableOptionType IDENTITY_VERIFICATION;

    private static final TableOptionType[] $values() [...] // Inlined contents

    static {
        TableOptionType.IDENTITY_VERIFICATION = new TableOptionType("IDENTITY_VERIFICATION", 0);
        TableOptionType[] arr_tableOptionType = {TableOptionType.IDENTITY_VERIFICATION};
        TableOptionType.$VALUES = arr_tableOptionType;
        A.checkNotNullParameter(arr_tableOptionType, "entries");
        TableOptionType.$ENTRIES = new EnumEntriesList(arr_tableOptionType);
        TableOptionType.Companion = new Companion(null);
        TableOptionType.CREATOR = new Creator();
    }

    private TableOptionType(String s, int v) {
        super(s, v);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static a getEntries() {
        return TableOptionType.$ENTRIES;
    }

    public static TableOptionType valueOf(String s) {
        return (TableOptionType)Enum.valueOf(TableOptionType.class, s);
    }

    public static TableOptionType[] values() {
        return (TableOptionType[])TableOptionType.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

