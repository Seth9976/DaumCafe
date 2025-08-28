package net.daum.android.cafe.activity.photo;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B5\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\u0004\u0012\b\b\u0002\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\u0006\u0010\u001B\u001A\u00020\u001CJ\u0016\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u001CR\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u001A\u0010\u0005\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u000E\"\u0004\b\u0010\u0010\u0011R\u001A\u0010\u0006\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001A\u0010\b\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u000E\"\u0004\b\u0017\u0010\u0011R\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\u0018\"\u0004\b\u0019\u0010\u001A¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/activity/photo/UploadedPhotoExtra;", "Lnet/daum/android/cafe/activity/photo/PickPhotoExtra;", "Landroid/os/Parcelable;", "url", "", "fileName", "fileSize", "", "mimeType", "isUploadFailed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "getFileName", "setFileName", "(Ljava/lang/String;)V", "getFileSize", "()J", "setFileSize", "(J)V", "getMimeType", "setMimeType", "()Z", "setUploadFailed", "(Z)V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UploadedPhotoExtra extends PickPhotoExtra implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final D Companion;
    public final String c;
    public String d;
    public long e;
    public String f;
    public boolean g;

    static {
        UploadedPhotoExtra.Companion = new D(null);
        UploadedPhotoExtra.CREATOR = new E();
        UploadedPhotoExtra.$stable = 8;
    }

    public UploadedPhotoExtra(String s, String s1, long v, String s2, boolean z) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "fileName");
        A.checkNotNullParameter(s2, "mimeType");
        super(s);
        this.c = s;
        this.d = s1;
        this.e = v;
        this.f = s2;
        this.g = z;
    }

    public UploadedPhotoExtra(String s, String s1, long v, String s2, boolean z, int v1, s s3) {
        if((v1 & 4) != 0) {
            v = 0L;
        }
        if((v1 & 8) != 0) {
            s2 = "";
        }
        if((v1 & 16) != 0) {
            z = false;
        }
        this(s, s1, v, s2, z);
    }

    @Override  // net.daum.android.cafe.activity.photo.PickPhotoExtra, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getFileName() {
        return this.d;
    }

    public final long getFileSize() {
        return this.e;
    }

    public final String getMimeType() {
        return this.f;
    }

    @Override  // net.daum.android.cafe.activity.photo.PickPhotoExtra
    public String getUrl() {
        return this.c;
    }

    public final boolean isUploadFailed() {
        return this.g;
    }

    public final void setFileName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.d = s;
    }

    public final void setFileSize(long v) {
        this.e = v;
    }

    public final void setMimeType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.f = s;
    }

    public final void setUploadFailed(boolean z) {
        this.g = z;
    }

    @Override  // net.daum.android.cafe.activity.photo.PickPhotoExtra, android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.c);
        parcel0.writeString(this.d);
        parcel0.writeLong(this.e);
        parcel0.writeString(this.f);
        parcel0.writeInt(((int)this.g));
    }
}

