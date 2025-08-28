package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableJoinGenderConditionOfUserModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001CB\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0005HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0006\u0010\u0010\u001A\u00020\u0011J\u0013\u0010\u0012\u001A\u00020\u00052\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u0011R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u000B¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "Landroid/os/Parcelable;", "gender", "", "isMatched", "", "isCertified", "<init>", "(Ljava/lang/String;ZZ)V", "getGender", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableJoinGenderConditionOfUser implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinGenderConditionOfUserModel;", "Lnet/daum/android/cafe/v5/presentation/model/TableJoinGenderConditionOfUser;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableJoinGenderConditionOfUserModel)a0));
        }

        public TableJoinGenderConditionOfUser from(TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0) {
            A.checkNotNullParameter(tableJoinGenderConditionOfUserModel0, "model");
            return new TableJoinGenderConditionOfUser(tableJoinGenderConditionOfUserModel0.getGender(), tableJoinGenderConditionOfUserModel0.isMatched(), tableJoinGenderConditionOfUserModel0.isCertified());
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

        public final TableJoinGenderConditionOfUser createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            boolean z = false;
            boolean z1 = parcel0.readInt() != 0;
            if(parcel0.readInt() != 0) {
                z = true;
            }
            return new TableJoinGenderConditionOfUser(s, z1, z);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TableJoinGenderConditionOfUser[] newArray(int v) {
            return new TableJoinGenderConditionOfUser[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final String gender;
    private final boolean isCertified;
    private final boolean isMatched;

    static {
        TableJoinGenderConditionOfUser.Companion = new Companion(null);
        TableJoinGenderConditionOfUser.CREATOR = new Creator();
        TableJoinGenderConditionOfUser.$stable = 8;
    }

    public TableJoinGenderConditionOfUser(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "gender");
        super();
        this.gender = s;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final String component1() {
        return this.gender;
    }

    public final boolean component2() {
        return this.isMatched;
    }

    public final boolean component3() {
        return this.isCertified;
    }

    public final TableJoinGenderConditionOfUser copy(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "gender");
        return new TableJoinGenderConditionOfUser(s, z, z1);
    }

    public static TableJoinGenderConditionOfUser copy$default(TableJoinGenderConditionOfUser tableJoinGenderConditionOfUser0, String s, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            s = tableJoinGenderConditionOfUser0.gender;
        }
        if((v & 2) != 0) {
            z = tableJoinGenderConditionOfUser0.isMatched;
        }
        if((v & 4) != 0) {
            z1 = tableJoinGenderConditionOfUser0.isCertified;
        }
        return tableJoinGenderConditionOfUser0.copy(s, z, z1);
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
        if(!(object0 instanceof TableJoinGenderConditionOfUser)) {
            return false;
        }
        if(!A.areEqual(this.gender, ((TableJoinGenderConditionOfUser)object0).gender)) {
            return false;
        }
        return this.isMatched == ((TableJoinGenderConditionOfUser)object0).isMatched ? this.isCertified == ((TableJoinGenderConditionOfUser)object0).isCertified : false;
    }

    public final String getGender() {
        return this.gender;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isCertified) + j0.f(this.gender.hashCode() * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TableJoinGenderConditionOfUser(gender=");
        stringBuilder0.append(this.gender);
        stringBuilder0.append(", isMatched=");
        stringBuilder0.append(this.isMatched);
        stringBuilder0.append(", isCertified=");
        return z.l(stringBuilder0, this.isCertified, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.gender);
        parcel0.writeInt(((int)this.isMatched));
        parcel0.writeInt(((int)this.isCertified));
    }
}

