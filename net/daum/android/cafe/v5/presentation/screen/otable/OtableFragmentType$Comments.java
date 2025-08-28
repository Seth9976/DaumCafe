package net.daum.android.cafe.v5.presentation.screen.otable;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000F\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0013\u001A\u00020\u0014J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0014HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0006HÖ\u0001J\u0016\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u0014R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType$Comments;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType;", "Landroid/os/Parcelable;", "tableId", "", "postId", "", "targetCommentId", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTargetCommentId", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableFragmentType.Comments extends F implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final long b;
    public final String c;
    public final String d;

    static {
        OtableFragmentType.Comments.CREATOR = new C();
        OtableFragmentType.Comments.$stable = 8;
    }

    public OtableFragmentType.Comments(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        super(null);
        this.b = v;
        this.c = s;
        this.d = s1;
    }

    public final long component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final String component3() {
        return this.d;
    }

    public final OtableFragmentType.Comments copy(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        return new OtableFragmentType.Comments(v, s, s1);
    }

    public static OtableFragmentType.Comments copy$default(OtableFragmentType.Comments otableFragmentType$Comments0, long v, String s, String s1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableFragmentType$Comments0.b;
        }
        if((v1 & 2) != 0) {
            s = otableFragmentType$Comments0.c;
        }
        if((v1 & 4) != 0) {
            s1 = otableFragmentType$Comments0.d;
        }
        return otableFragmentType$Comments0.copy(v, s, s1);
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
        if(!(object0 instanceof OtableFragmentType.Comments)) {
            return false;
        }
        if(this.b != ((OtableFragmentType.Comments)object0).b) {
            return false;
        }
        return A.areEqual(this.c, ((OtableFragmentType.Comments)object0).c) ? A.areEqual(this.d, ((OtableFragmentType.Comments)object0).d) : false;
    }

    public final String getPostId() {
        return this.c;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.F
    public long getTableId() {
        return this.b;
    }

    public final String getTargetCommentId() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = j0.e(Long.hashCode(this.b) * 0x1F, 0x1F, this.c);
        return this.d == null ? v : v + this.d.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Comments(tableId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", targetCommentId=");
        return j0.r(stringBuilder0, this.d, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.b);
        parcel0.writeString(this.c);
        parcel0.writeString(this.d);
    }
}

