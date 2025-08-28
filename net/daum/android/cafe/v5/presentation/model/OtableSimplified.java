package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableSimplifiedModel;
import net.daum.android.cafe.v5.presentation.base.V;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001EBm\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001A\u00020\u0004H\u00C6\u0003J\t\u0010.\u001A\u00020\u0006H\u00C6\u0003J\t\u0010/\u001A\u00020\u0006H\u00C6\u0003J\t\u00100\u001A\u00020\tH\u00C6\u0003J\t\u00101\u001A\u00020\u000BH\u00C6\u0003J\u000B\u00102\u001A\u0004\u0018\u00010\rH\u00C6\u0003J\t\u00103\u001A\u00020\u000FH\u00C6\u0003J\t\u00104\u001A\u00020\u0011H\u00C6\u0003J\t\u00105\u001A\u00020\u0013H\u00C6\u0003J\t\u00106\u001A\u00020\u0013H\u00C6\u0003J\t\u00107\u001A\u00020\u0004H\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u0085\u0001\u00109\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00132\b\b\u0002\u0010\u0015\u001A\u00020\u00042\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u0006H\u00C6\u0001J\u0006\u0010:\u001A\u00020\u0013J\u0013\u0010;\u001A\u00020\u00112\b\u0010<\u001A\u0004\u0018\u00010=H\u00D6\u0003J\t\u0010>\u001A\u00020\u0013H\u00D6\u0001J\t\u0010?\u001A\u00020\u0006H\u00D6\u0001J\u0016\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020C2\u0006\u0010D\u001A\u00020\u0013R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001CR\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0013\u0010\f\u001A\u0004\u0018\u00010\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010)R\u0011\u0010\u0015\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010\u001AR\u0013\u0010\u0016\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010\u001C\u00A8\u0006F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "Landroid/os/Parcelable;", "Lnet/daum/android/cafe/v5/presentation/base/OtableNameDelegator;", "tableId", "", "name", "", "description", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "tableOptionType", "Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;", "restrictionStatus", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "defaultImage", "", "guestCount", "", "favoriteUserCount", "postCount", "noticePostId", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;ZIIJLjava/lang/String;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableOptionType", "()Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "getDefaultImage", "()Z", "getGuestCount", "()I", "getFavoriteUserCount", "getPostCount", "getNoticePostId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSimplified extends V implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableSimplifiedModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableSimplifiedModel)a0));
        }

        public OtableSimplified from(OtableSimplifiedModel otableSimplifiedModel0) {
            A.checkNotNullParameter(otableSimplifiedModel0, "model");
            return new OtableSimplified(otableSimplifiedModel0.getTableId(), otableSimplifiedModel0.getName(), otableSimplifiedModel0.getDescription(), new OcafeImage(otableSimplifiedModel0.getImageUrl()), TableType.Companion.from(otableSimplifiedModel0.getTableType()), TableOptionType.Companion.from(otableSimplifiedModel0.getTableOptionType()), TableRestrictionStatus.Companion.from(otableSimplifiedModel0.getRestrictionStatus()), otableSimplifiedModel0.getDefaultImage(), otableSimplifiedModel0.getGuestCount(), otableSimplifiedModel0.getFavoriteUserCount(), otableSimplifiedModel0.getPostCount(), otableSimplifiedModel0.getNoticePostId());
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

        public final OtableSimplified createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            long v = parcel0.readLong();
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            Object object0 = OcafeImage.CREATOR.createFromParcel(parcel0);
            TableType tableType0 = TableType.valueOf(parcel0.readString());
            Object object1 = parcel0.readInt() == 0 ? null : TableOptionType.CREATOR.createFromParcel(parcel0);
            Object object2 = TableRestrictionStatus.CREATOR.createFromParcel(parcel0);
            return parcel0.readInt() == 0 ? new OtableSimplified(v, s, s1, ((OcafeImage)object0), tableType0, ((TableOptionType)object1), ((TableRestrictionStatus)object2), false, parcel0.readInt(), parcel0.readInt(), parcel0.readLong(), parcel0.readString()) : new OtableSimplified(v, s, s1, ((OcafeImage)object0), tableType0, ((TableOptionType)object1), ((TableRestrictionStatus)object2), true, parcel0.readInt(), parcel0.readInt(), parcel0.readLong(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OtableSimplified[] newArray(int v) {
            return new OtableSimplified[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final boolean defaultImage;
    private final String description;
    private final int favoriteUserCount;
    private final int guestCount;
    private final OcafeImage image;
    private final String name;
    private final String noticePostId;
    private final long postCount;
    private final TableRestrictionStatus restrictionStatus;
    private final long tableId;
    private final TableOptionType tableOptionType;
    private final TableType tableType;

    static {
        OtableSimplified.Companion = new Companion(null);
        OtableSimplified.CREATOR = new Creator();
    }

    public OtableSimplified(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, TableRestrictionStatus tableRestrictionStatus0, boolean z, int v1, int v2, long v3, String s2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        super(s, tableRestrictionStatus0);
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.image = ocafeImage0;
        this.tableType = tableType0;
        this.tableOptionType = tableOptionType0;
        this.restrictionStatus = tableRestrictionStatus0;
        this.defaultImage = z;
        this.guestCount = v1;
        this.favoriteUserCount = v2;
        this.postCount = v3;
        this.noticePostId = s2;
    }

    public OtableSimplified(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, TableRestrictionStatus tableRestrictionStatus0, boolean z, int v1, int v2, long v3, String s2, int v4, s s3) {
        this(v, s, s1, ocafeImage0, tableType0, tableOptionType0, tableRestrictionStatus0, z, v1, v2, v3, ((v4 & 0x800) == 0 ? s2 : null));
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.favoriteUserCount;
    }

    public final long component11() {
        return this.postCount;
    }

    public final String component12() {
        return this.noticePostId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final OcafeImage component4() {
        return this.image;
    }

    public final TableType component5() {
        return this.tableType;
    }

    public final TableOptionType component6() {
        return this.tableOptionType;
    }

    public final TableRestrictionStatus component7() {
        return this.restrictionStatus;
    }

    public final boolean component8() {
        return this.defaultImage;
    }

    public final int component9() {
        return this.guestCount;
    }

    public final OtableSimplified copy(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, TableRestrictionStatus tableRestrictionStatus0, boolean z, int v1, int v2, long v3, String s2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        return new OtableSimplified(v, s, s1, ocafeImage0, tableType0, tableOptionType0, tableRestrictionStatus0, z, v1, v2, v3, s2);
    }

    public static OtableSimplified copy$default(OtableSimplified otableSimplified0, long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, TableRestrictionStatus tableRestrictionStatus0, boolean z, int v1, int v2, long v3, String s2, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otableSimplified0.tableId;
        String s3 = (v4 & 2) == 0 ? s : otableSimplified0.name;
        String s4 = (v4 & 4) == 0 ? s1 : otableSimplified0.description;
        OcafeImage ocafeImage1 = (v4 & 8) == 0 ? ocafeImage0 : otableSimplified0.image;
        TableType tableType1 = (v4 & 16) == 0 ? tableType0 : otableSimplified0.tableType;
        TableOptionType tableOptionType1 = (v4 & 0x20) == 0 ? tableOptionType0 : otableSimplified0.tableOptionType;
        TableRestrictionStatus tableRestrictionStatus1 = (v4 & 0x40) == 0 ? tableRestrictionStatus0 : otableSimplified0.restrictionStatus;
        boolean z1 = (v4 & 0x80) == 0 ? z : otableSimplified0.defaultImage;
        int v6 = (v4 & 0x100) == 0 ? v1 : otableSimplified0.guestCount;
        int v7 = (v4 & 0x200) == 0 ? v2 : otableSimplified0.favoriteUserCount;
        long v8 = (v4 & 0x400) == 0 ? v3 : otableSimplified0.postCount;
        return (v4 & 0x800) == 0 ? otableSimplified0.copy(v5, s3, s4, ocafeImage1, tableType1, tableOptionType1, tableRestrictionStatus1, z1, v6, v7, v8, s2) : otableSimplified0.copy(v5, s3, s4, ocafeImage1, tableType1, tableOptionType1, tableRestrictionStatus1, z1, v6, v7, v8, otableSimplified0.noticePostId);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableSimplified)) {
            return false;
        }
        if(this.tableId != ((OtableSimplified)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableSimplified)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableSimplified)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.image, ((OtableSimplified)object0).image)) {
            return false;
        }
        if(this.tableType != ((OtableSimplified)object0).tableType) {
            return false;
        }
        if(this.tableOptionType != ((OtableSimplified)object0).tableOptionType) {
            return false;
        }
        if(!A.areEqual(this.restrictionStatus, ((OtableSimplified)object0).restrictionStatus)) {
            return false;
        }
        if(this.defaultImage != ((OtableSimplified)object0).defaultImage) {
            return false;
        }
        if(this.guestCount != ((OtableSimplified)object0).guestCount) {
            return false;
        }
        if(this.favoriteUserCount != ((OtableSimplified)object0).favoriteUserCount) {
            return false;
        }
        return this.postCount == ((OtableSimplified)object0).postCount ? A.areEqual(this.noticePostId, ((OtableSimplified)object0).noticePostId) : false;
    }

    public final boolean getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteUserCount() {
        return this.favoriteUserCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNoticePostId() {
        return this.noticePostId;
    }

    public final long getPostCount() {
        return this.postCount;
    }

    public final TableRestrictionStatus getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableOptionType getTableOptionType() {
        return this.tableOptionType;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = androidx.compose.ui.contentcapture.a.c(j0.c(this.favoriteUserCount, j0.c(this.guestCount, j0.f((this.restrictionStatus.hashCode() + ((this.tableType.hashCode() + z.d(this.image, j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F)) * 0x1F + (this.tableOptionType == null ? 0 : this.tableOptionType.hashCode())) * 0x1F) * 0x1F, 0x1F, this.defaultImage), 0x1F), 0x1F), 0x1F, this.postCount);
        String s = this.noticePostId;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableSimplified(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", description=");
        stringBuilder0.append(this.description);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", tableOptionType=");
        stringBuilder0.append(this.tableOptionType);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(", defaultImage=");
        stringBuilder0.append(this.defaultImage);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", favoriteUserCount=");
        stringBuilder0.append(this.favoriteUserCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", noticePostId=");
        return j0.r(stringBuilder0, this.noticePostId, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.tableId);
        parcel0.writeString(this.name);
        parcel0.writeString(this.description);
        this.image.writeToParcel(parcel0, v);
        parcel0.writeString(this.tableType.name());
        TableOptionType tableOptionType0 = this.tableOptionType;
        if(tableOptionType0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            tableOptionType0.writeToParcel(parcel0, v);
        }
        this.restrictionStatus.writeToParcel(parcel0, v);
        parcel0.writeInt(((int)this.defaultImage));
        parcel0.writeInt(this.guestCount);
        parcel0.writeInt(this.favoriteUserCount);
        parcel0.writeLong(this.postCount);
        parcel0.writeString(this.noticePostId);
    }
}

