package com.kakao.sdk.share.model;

import B.e;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u00A2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000B\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000E\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u000FJ\u0010\u0010\u0011\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u000FJB\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0005H\u00C6\u0001\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b\u0015\u0010\u000FJ\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u00D6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u000FJ \u0010 \u001A\u00020\u001F2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001E\u001A\u00020\u0005H\u00D6\u0001\u00A2\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010\"\u001A\u0004\b#\u0010\fR\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010\"\u001A\u0004\b$\u0010\fR\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010%\u001A\u0004\b&\u0010\u000FR\u0017\u0010\u0007\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010%\u001A\u0004\b\'\u0010\u000FR\u0017\u0010\b\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\b\u0010%\u001A\u0004\b(\u0010\u000F\u00A8\u0006)"}, d2 = {"Lcom/kakao/sdk/share/model/ImageInfo;", "Landroid/os/Parcelable;", "", "url", "contentType", "", "length", "width", "height", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;III)Lcom/kakao/sdk/share/model/ImageInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUrl", "getContentType", "I", "getLength", "getWidth", "getHeight", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ImageInfo implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ImageInfo createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ImageInfo(parcel0.readString(), parcel0.readString(), parcel0.readInt(), parcel0.readInt(), parcel0.readInt());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ImageInfo[] newArray(int v) {
            return new ImageInfo[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String contentType;
    private final int height;
    private final int length;
    private final String url;
    private final int width;

    static {
        ImageInfo.CREATOR = new Creator();
    }

    public ImageInfo(String s, String s1, int v, int v1, int v2) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "contentType");
        super();
        this.url = s;
        this.contentType = s1;
        this.length = v;
        this.width = v1;
        this.height = v2;
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.contentType;
    }

    public final int component3() {
        return this.length;
    }

    public final int component4() {
        return this.width;
    }

    public final int component5() {
        return this.height;
    }

    public final ImageInfo copy(String s, String s1, int v, int v1, int v2) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "contentType");
        return new ImageInfo(s, s1, v, v1, v2);
    }

    public static ImageInfo copy$default(ImageInfo imageInfo0, String s, String s1, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            s = imageInfo0.url;
        }
        if((v3 & 2) != 0) {
            s1 = imageInfo0.contentType;
        }
        if((v3 & 4) != 0) {
            v = imageInfo0.length;
        }
        if((v3 & 8) != 0) {
            v1 = imageInfo0.width;
        }
        if((v3 & 16) != 0) {
            v2 = imageInfo0.height;
        }
        return imageInfo0.copy(s, s1, v, v1, v2);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ImageInfo)) {
            return false;
        }
        if(!A.areEqual(this.url, ((ImageInfo)object0).url)) {
            return false;
        }
        if(!A.areEqual(this.contentType, ((ImageInfo)object0).contentType)) {
            return false;
        }
        if(this.length != ((ImageInfo)object0).length) {
            return false;
        }
        return this.width == ((ImageInfo)object0).width ? this.height == ((ImageInfo)object0).height : false;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLength() {
        return this.length;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override
    public int hashCode() {
        return this.height + j0.c(this.width, j0.c(this.length, j0.e(this.url.hashCode() * 0x1F, 0x1F, this.contentType), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ImageInfo(url=");
        stringBuilder0.append(this.url);
        stringBuilder0.append(", contentType=");
        stringBuilder0.append(this.contentType);
        stringBuilder0.append(", length=");
        stringBuilder0.append(this.length);
        stringBuilder0.append(", width=");
        stringBuilder0.append(this.width);
        stringBuilder0.append(", height=");
        return e.r(stringBuilder0, this.height, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.url);
        parcel0.writeString(this.contentType);
        parcel0.writeInt(this.length);
        parcel0.writeInt(this.width);
        parcel0.writeInt(this.height);
    }
}

