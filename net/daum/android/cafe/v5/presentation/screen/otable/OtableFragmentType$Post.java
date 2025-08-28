package net.daum.android.cafe.v5.presentation.screen.otable;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0006¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001A\u00020\bHÆ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÆ\u0003J1\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u0006HÆ\u0001J\u0006\u0010\u0018\u001A\u00020\u0019J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001F\u001A\u00020\u0006HÖ\u0001J\u0016\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u0019R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000F¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType$Post;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType;", "Landroid/os/Parcelable;", "tableId", "", "postId", "", "viewType", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewType;", "searchCtx", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewType;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getViewType", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewType;", "getSearchCtx", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableFragmentType.Post extends F implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final long b;
    public final String c;
    public final OtablePostViewType d;
    public final String e;

    static {
        OtableFragmentType.Post.CREATOR = new E();
        OtableFragmentType.Post.$stable = 8;
    }

    public OtableFragmentType.Post(long v, String s, OtablePostViewType otablePostViewType0, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(otablePostViewType0, "viewType");
        A.checkNotNullParameter(s1, "searchCtx");
        super(null);
        this.b = v;
        this.c = s;
        this.d = otablePostViewType0;
        this.e = s1;
    }

    public final long component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final OtablePostViewType component3() {
        return this.d;
    }

    public final String component4() {
        return this.e;
    }

    public final OtableFragmentType.Post copy(long v, String s, OtablePostViewType otablePostViewType0, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(otablePostViewType0, "viewType");
        A.checkNotNullParameter(s1, "searchCtx");
        return new OtableFragmentType.Post(v, s, otablePostViewType0, s1);
    }

    public static OtableFragmentType.Post copy$default(OtableFragmentType.Post otableFragmentType$Post0, long v, String s, OtablePostViewType otablePostViewType0, String s1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableFragmentType$Post0.b;
        }
        if((v1 & 2) != 0) {
            s = otableFragmentType$Post0.c;
        }
        if((v1 & 4) != 0) {
            otablePostViewType0 = otableFragmentType$Post0.d;
        }
        if((v1 & 8) != 0) {
            s1 = otableFragmentType$Post0.e;
        }
        return otableFragmentType$Post0.copy(v, s, otablePostViewType0, s1);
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
        if(!(object0 instanceof OtableFragmentType.Post)) {
            return false;
        }
        if(this.b != ((OtableFragmentType.Post)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((OtableFragmentType.Post)object0).c)) {
            return false;
        }
        return this.d == ((OtableFragmentType.Post)object0).d ? A.areEqual(this.e, ((OtableFragmentType.Post)object0).e) : false;
    }

    public final String getPostId() {
        return this.c;
    }

    public final String getSearchCtx() {
        return this.e;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.F
    public long getTableId() {
        return this.b;
    }

    public final OtablePostViewType getViewType() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + j0.e(Long.hashCode(this.b) * 0x1F, 0x1F, this.c)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Post(tableId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", viewType=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", searchCtx=");
        return j0.r(stringBuilder0, this.e, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.b);
        parcel0.writeString(this.c);
        parcel0.writeString(this.d.name());
        parcel0.writeString(this.e);
    }
}

