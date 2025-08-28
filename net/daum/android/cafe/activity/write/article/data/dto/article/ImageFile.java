package net.daum.android.cafe.activity.write.article.data.dto.article;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J1\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000B¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/ImageFile;", "", "fileName", "", "imgUrl", "imgSize", "", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getImgUrl", "getImgSize", "()I", "getMimeType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageFile {
    public static final int $stable;
    private final String fileName;
    private final int imgSize;
    private final String imgUrl;
    private final String mimeType;

    public ImageFile(String s, String s1, int v, String s2) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(s1, "imgUrl");
        A.checkNotNullParameter(s2, "mimeType");
        super();
        this.fileName = s;
        this.imgUrl = s1;
        this.imgSize = v;
        this.mimeType = s2;
    }

    public final String component1() {
        return this.fileName;
    }

    public final String component2() {
        return this.imgUrl;
    }

    public final int component3() {
        return this.imgSize;
    }

    public final String component4() {
        return this.mimeType;
    }

    public final ImageFile copy(String s, String s1, int v, String s2) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(s1, "imgUrl");
        A.checkNotNullParameter(s2, "mimeType");
        return new ImageFile(s, s1, v, s2);
    }

    public static ImageFile copy$default(ImageFile imageFile0, String s, String s1, int v, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = imageFile0.fileName;
        }
        if((v1 & 2) != 0) {
            s1 = imageFile0.imgUrl;
        }
        if((v1 & 4) != 0) {
            v = imageFile0.imgSize;
        }
        if((v1 & 8) != 0) {
            s2 = imageFile0.mimeType;
        }
        return imageFile0.copy(s, s1, v, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ImageFile)) {
            return false;
        }
        if(!A.areEqual(this.fileName, ((ImageFile)object0).fileName)) {
            return false;
        }
        if(!A.areEqual(this.imgUrl, ((ImageFile)object0).imgUrl)) {
            return false;
        }
        return this.imgSize == ((ImageFile)object0).imgSize ? A.areEqual(this.mimeType, ((ImageFile)object0).mimeType) : false;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final int getImgSize() {
        return this.imgSize;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    @Override
    public int hashCode() {
        return this.mimeType.hashCode() + j0.c(this.imgSize, j0.e(this.fileName.hashCode() * 0x1F, 0x1F, this.imgUrl), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("ImageFile(fileName=", this.fileName, ", imgUrl=", this.imgUrl, ", imgSize=");
        stringBuilder0.append(this.imgSize);
        stringBuilder0.append(", mimeType=");
        stringBuilder0.append(this.mimeType);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

