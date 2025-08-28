package net.daum.android.cafe.model.myfeed;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\r\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u000E\u001A\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/model/myfeed/Image;", "", "url", "", "fileName", "format", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getFileName", "getFormat", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Image {
    public static final int $stable;
    private final String fileName;
    private final String format;
    private final String url;

    public Image(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "url");
        super();
        this.url = s;
        this.fileName = s1;
        this.format = s2;
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.fileName;
    }

    public final String component3() {
        return this.format;
    }

    public final Image copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "url");
        return new Image(s, s1, s2);
    }

    public static Image copy$default(Image image0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = image0.url;
        }
        if((v & 2) != 0) {
            s1 = image0.fileName;
        }
        if((v & 4) != 0) {
            s2 = image0.format;
        }
        return image0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Image)) {
            return false;
        }
        if(!A.areEqual(this.url, ((Image)object0).url)) {
            return false;
        }
        return A.areEqual(this.fileName, ((Image)object0).fileName) ? A.areEqual(this.format, ((Image)object0).format) : false;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        int v = this.url.hashCode();
        int v1 = 0;
        int v2 = this.fileName == null ? 0 : this.fileName.hashCode();
        String s = this.format;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return j0.r(a.w("Image(url=", this.url, ", fileName=", this.fileName, ", format="), this.format, ")");
    }
}

