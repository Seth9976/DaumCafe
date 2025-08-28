package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableJoinBirthConditionOfUserModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B+\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000F\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000BJ\u0010\u0010\u0010\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000BJ\t\u0010\u0011\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J:\u0010\u0013\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001A\u00020\u0003J\u0013\u0010\u0016\u001A\u00020\u00062\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\u0016\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u0003R\u0015\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\n\u0010\u000BR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\r\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u000E¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "Landroid/os/Parcelable;", "from", "", "to", "isMatched", "", "isCertified", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)V", "getFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTo", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinBirthConditionOfUser implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinBirthConditionOfUser;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableJoinBirthConditionOfUserModel)a0));
        }

        public TableJoinBirthConditionOfUser from(TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0) {
            A.checkNotNullParameter(tableJoinBirthConditionOfUserModel0, "model");
            return new TableJoinBirthConditionOfUser(tableJoinBirthConditionOfUserModel0.getFrom(), tableJoinBirthConditionOfUserModel0.getTo(), tableJoinBirthConditionOfUserModel0.isMatched(), tableJoinBirthConditionOfUserModel0.isCertified());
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

        public final TableJoinBirthConditionOfUser createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Integer integer0 = null;
            Integer integer1 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            if(parcel0.readInt() != 0) {
                integer0 = parcel0.readInt();
            }
            boolean z = false;
            boolean z1 = parcel0.readInt() != 0;
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new TableJoinBirthConditionOfUser(integer1, integer0, z1, z);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableJoinBirthConditionOfUser[] newArray(int v) {
            return new TableJoinBirthConditionOfUser[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final Integer from;
    private final boolean isCertified;
    private final boolean isMatched;
    private final Integer to;

    static {
        TableJoinBirthConditionOfUser.Companion = new Companion(null);
        TableJoinBirthConditionOfUser.CREATOR = new Creator();
        TableJoinBirthConditionOfUser.$stable = 8;
    }

    public TableJoinBirthConditionOfUser(Integer integer0, Integer integer1, boolean z, boolean z1) {
        super();
        this.from = integer0;
        this.to = integer1;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final Integer component1() {
        return this.from;
    }

    public final Integer component2() {
        return this.to;
    }

    public final boolean component3() {
        return this.isMatched;
    }

    public final boolean component4() {
        return this.isCertified;
    }

    public final TableJoinBirthConditionOfUser copy(Integer integer0, Integer integer1, boolean z, boolean z1) {
        return new TableJoinBirthConditionOfUser(integer0, integer1, z, z1);
    }

    public static TableJoinBirthConditionOfUser copy$default(TableJoinBirthConditionOfUser tableJoinBirthConditionOfUser0, Integer integer0, Integer integer1, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = tableJoinBirthConditionOfUser0.from;
        }
        if((v & 2) != 0) {
            integer1 = tableJoinBirthConditionOfUser0.to;
        }
        if((v & 4) != 0) {
            z = tableJoinBirthConditionOfUser0.isMatched;
        }
        if((v & 8) != 0) {
            z1 = tableJoinBirthConditionOfUser0.isCertified;
        }
        return tableJoinBirthConditionOfUser0.copy(integer0, integer1, z, z1);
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
        if(!(object0 instanceof TableJoinBirthConditionOfUser)) {
            return false;
        }
        if(!A.areEqual(this.from, ((TableJoinBirthConditionOfUser)object0).from)) {
            return false;
        }
        if(!A.areEqual(this.to, ((TableJoinBirthConditionOfUser)object0).to)) {
            return false;
        }
        return this.isMatched == ((TableJoinBirthConditionOfUser)object0).isMatched ? this.isCertified == ((TableJoinBirthConditionOfUser)object0).isCertified : false;
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Integer getTo() {
        return this.to;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.from == null ? 0 : this.from.hashCode();
        Integer integer0 = this.to;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return Boolean.hashCode(this.isCertified) + j0.f((v1 * 0x1F + v) * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override
    public String toString() {
        return "TableJoinBirthConditionOfUser(from=" + this.from + ", to=" + this.to + ", isMatched=" + this.isMatched + ", isCertified=" + this.isCertified + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        Integer integer0 = this.from;
        if(integer0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer0));
        }
        Integer integer1 = this.to;
        if(integer1 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer1));
        }
        parcel0.writeInt(((int)this.isMatched));
        parcel0.writeInt(((int)this.isCertified));
    }
}

