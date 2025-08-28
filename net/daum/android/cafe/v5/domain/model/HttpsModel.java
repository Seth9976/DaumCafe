package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003JE\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/HttpsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "path", "", "image", "original", "download", "property", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getImage", "getOriginal", "getDownload", "getProperty", "getInfo", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HttpsModel implements a {
    public static final int $stable;
    private final String download;
    private final String image;
    private final String info;
    private final String original;
    private final String path;
    private final String property;

    public HttpsModel(String s, String s1, String s2, String s3, String s4, String s5) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(s1, "image");
        A.checkNotNullParameter(s2, "original");
        A.checkNotNullParameter(s3, "download");
        A.checkNotNullParameter(s4, "property");
        A.checkNotNullParameter(s5, "info");
        super();
        this.path = s;
        this.image = s1;
        this.original = s2;
        this.download = s3;
        this.property = s4;
        this.info = s5;
    }

    public final String component1() {
        return this.path;
    }

    public final String component2() {
        return this.image;
    }

    public final String component3() {
        return this.original;
    }

    public final String component4() {
        return this.download;
    }

    public final String component5() {
        return this.property;
    }

    public final String component6() {
        return this.info;
    }

    public final HttpsModel copy(String s, String s1, String s2, String s3, String s4, String s5) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(s1, "image");
        A.checkNotNullParameter(s2, "original");
        A.checkNotNullParameter(s3, "download");
        A.checkNotNullParameter(s4, "property");
        A.checkNotNullParameter(s5, "info");
        return new HttpsModel(s, s1, s2, s3, s4, s5);
    }

    public static HttpsModel copy$default(HttpsModel httpsModel0, String s, String s1, String s2, String s3, String s4, String s5, int v, Object object0) {
        if((v & 1) != 0) {
            s = httpsModel0.path;
        }
        if((v & 2) != 0) {
            s1 = httpsModel0.image;
        }
        if((v & 4) != 0) {
            s2 = httpsModel0.original;
        }
        if((v & 8) != 0) {
            s3 = httpsModel0.download;
        }
        if((v & 16) != 0) {
            s4 = httpsModel0.property;
        }
        if((v & 0x20) != 0) {
            s5 = httpsModel0.info;
        }
        return httpsModel0.copy(s, s1, s2, s3, s4, s5);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HttpsModel)) {
            return false;
        }
        if(!A.areEqual(this.path, ((HttpsModel)object0).path)) {
            return false;
        }
        if(!A.areEqual(this.image, ((HttpsModel)object0).image)) {
            return false;
        }
        if(!A.areEqual(this.original, ((HttpsModel)object0).original)) {
            return false;
        }
        if(!A.areEqual(this.download, ((HttpsModel)object0).download)) {
            return false;
        }
        return A.areEqual(this.property, ((HttpsModel)object0).property) ? A.areEqual(this.info, ((HttpsModel)object0).info) : false;
    }

    public final String getDownload() {
        return this.download;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getOriginal() {
        return this.original;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getProperty() {
        return this.property;
    }

    @Override
    public int hashCode() {
        return this.info.hashCode() + j0.e(j0.e(j0.e(j0.e(this.path.hashCode() * 0x1F, 0x1F, this.image), 0x1F, this.original), 0x1F, this.download), 0x1F, this.property);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HttpsModel(path=", this.path, ", image=", this.image, ", original=");
        z.z(stringBuilder0, this.original, ", download=", this.download, ", property=");
        return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.property, ", info=", this.info, ")");
    }
}

