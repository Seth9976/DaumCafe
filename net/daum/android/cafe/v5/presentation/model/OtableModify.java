package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.request.OtableModifyRequestModel;
import net.daum.android.cafe.v5.presentation.base.X;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0011\u001A\u00020\u0012J\u0006\u0010\u0013\u001A\u00020\u0014J\b\u0010\u0015\u001A\u00020\u0000H\u0016J\t\u0010\u0016\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0004HÆ\u0003J\'\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u0004HÆ\u0001J\u0006\u0010\u001A\u001A\u00020\u001BJ\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020\u001BHÖ\u0001J\t\u0010!\u001A\u00020\u0004HÖ\u0001J\u0016\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\u001BR\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001A\u0010\u0005\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\n\"\u0004\b\u000E\u0010\fR\u001A\u0010\u0006\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableModify;", "Landroid/os/Parcelable;", "Lnet/daum/android/cafe/v5/presentation/base/Updatable;", "tableName", "", "description", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTableName", "()Ljava/lang/String;", "setTableName", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getImageUrl", "setImageUrl", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/OtableModifyRequestModel;", "toImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "copyObj", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableModify implements Parcelable, X {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OtableModify createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new OtableModify(parcel0.readString(), parcel0.readString(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OtableModify[] newArray(int v) {
            return new OtableModify[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String description;
    private String imageUrl;
    private String tableName;

    static {
        OtableModify.CREATOR = new Creator();
        OtableModify.$stable = 8;
    }

    public OtableModify(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        super();
        this.tableName = s;
        this.description = s1;
        this.imageUrl = s2;
    }

    public final String component1() {
        return this.tableName;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final OtableModify copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        return new OtableModify(s, s1, s2);
    }

    public static OtableModify copy$default(OtableModify otableModify0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableModify0.tableName;
        }
        if((v & 2) != 0) {
            s1 = otableModify0.description;
        }
        if((v & 4) != 0) {
            s2 = otableModify0.imageUrl;
        }
        return otableModify0.copy(s, s1, s2);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public Object copyObj() {
        return this.copyObj();
    }

    public OtableModify copyObj() {
        return OtableModify.copy$default(this, null, null, null, 7, null);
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
        if(!(object0 instanceof OtableModify)) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OtableModify)object0).tableName)) {
            return false;
        }
        return A.areEqual(this.description, ((OtableModify)object0).description) ? A.areEqual(this.imageUrl, ((OtableModify)object0).imageUrl) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getTableName() {
        return this.tableName;
    }

    @Override
    public int hashCode() {
        return this.imageUrl.hashCode() + j0.e(this.tableName.hashCode() * 0x1F, 0x1F, this.description);
    }

    public final void setDescription(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.description = s;
    }

    public final void setImageUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.imageUrl = s;
    }

    public final void setTableName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.tableName = s;
    }

    public final OcafeImage toImage() {
        return new OcafeImage(this.imageUrl);
    }

    public final OtableModifyRequestModel toRequestModel() {
        return new OtableModifyRequestModel(this.tableName, this.description, this.imageUrl);
    }

    @Override
    public String toString() {
        String s = this.imageUrl;
        return j0.r(a.w("OtableModify(tableName=", this.tableName, ", description=", this.description, ", imageUrl="), s, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.tableName);
        parcel0.writeString(this.description);
        parcel0.writeString(this.imageUrl);
    }
}

