package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.setting.PhotoSize;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0006\u0010\u0012\u001A\u00020\u0013J\u0013\u0010\u0014\u001A\u00020\u00032\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\u0016\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u0013R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0002\u0010\b\"\u0004\b\t\u0010\nR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/PostSetting;", "Landroid/os/Parcelable;", "isCopyAllowed", "", "photoSize", "Lnet/daum/android/cafe/util/setting/PhotoSize;", "<init>", "(ZLnet/daum/android/cafe/util/setting/PhotoSize;)V", "()Z", "setCopyAllowed", "(Z)V", "getPhotoSize", "()Lnet/daum/android/cafe/util/setting/PhotoSize;", "setPhotoSize", "(Lnet/daum/android/cafe/util/setting/PhotoSize;)V", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostSetting implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public boolean b;
    public PhotoSize c;

    static {
        PostSetting.CREATOR = new I();
        PostSetting.$stable = 8;
    }

    public PostSetting(boolean z, PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "photoSize");
        super();
        this.b = z;
        this.c = photoSize0;
    }

    public final boolean component1() {
        return this.b;
    }

    public final PhotoSize component2() {
        return this.c;
    }

    public final PostSetting copy(boolean z, PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "photoSize");
        return new PostSetting(z, photoSize0);
    }

    public static PostSetting copy$default(PostSetting postSetting0, boolean z, PhotoSize photoSize0, int v, Object object0) {
        if((v & 1) != 0) {
            z = postSetting0.b;
        }
        if((v & 2) != 0) {
            photoSize0 = postSetting0.c;
        }
        return postSetting0.copy(z, photoSize0);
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
        if(!(object0 instanceof PostSetting)) {
            return false;
        }
        return this.b == ((PostSetting)object0).b ? this.c == ((PostSetting)object0).c : false;
    }

    public final PhotoSize getPhotoSize() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + Boolean.hashCode(this.b) * 0x1F;
    }

    public final boolean isCopyAllowed() {
        return this.b;
    }

    public final void setCopyAllowed(boolean z) {
        this.b = z;
    }

    public final void setPhotoSize(PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "<set-?>");
        this.c = photoSize0;
    }

    @Override
    public String toString() {
        return "PostSetting(isCopyAllowed=" + this.b + ", photoSize=" + this.c + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(((int)this.b));
        parcel0.writeString(this.c.name());
    }
}

