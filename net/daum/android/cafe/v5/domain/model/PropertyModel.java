package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003JO\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001A\u00020\u0003HÖ\u0001J\t\u0010#\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000ER\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000ER\u0011\u0010\n\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000E¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PropertyModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "version", "", "filename", "", "contentType", "origin", "cResult", "filesize", "edate", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V", "getVersion", "()I", "getFilename", "()Ljava/lang/String;", "getContentType", "getOrigin", "getCResult", "getFilesize", "getEdate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PropertyModel implements a {
    public static final int $stable;
    private final int cResult;
    private final String contentType;
    private final int edate;
    private final String filename;
    private final int filesize;
    private final String origin;
    private final int version;

    public PropertyModel(int v, String s, String s1, String s2, int v1, int v2, int v3) {
        A.checkNotNullParameter(s, "filename");
        A.checkNotNullParameter(s1, "contentType");
        A.checkNotNullParameter(s2, "origin");
        super();
        this.version = v;
        this.filename = s;
        this.contentType = s1;
        this.origin = s2;
        this.cResult = v1;
        this.filesize = v2;
        this.edate = v3;
    }

    public final int component1() {
        return this.version;
    }

    public final String component2() {
        return this.filename;
    }

    public final String component3() {
        return this.contentType;
    }

    public final String component4() {
        return this.origin;
    }

    public final int component5() {
        return this.cResult;
    }

    public final int component6() {
        return this.filesize;
    }

    public final int component7() {
        return this.edate;
    }

    public final PropertyModel copy(int v, String s, String s1, String s2, int v1, int v2, int v3) {
        A.checkNotNullParameter(s, "filename");
        A.checkNotNullParameter(s1, "contentType");
        A.checkNotNullParameter(s2, "origin");
        return new PropertyModel(v, s, s1, s2, v1, v2, v3);
    }

    public static PropertyModel copy$default(PropertyModel propertyModel0, int v, String s, String s1, String s2, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = propertyModel0.version;
        }
        if((v4 & 2) != 0) {
            s = propertyModel0.filename;
        }
        if((v4 & 4) != 0) {
            s1 = propertyModel0.contentType;
        }
        if((v4 & 8) != 0) {
            s2 = propertyModel0.origin;
        }
        if((v4 & 16) != 0) {
            v1 = propertyModel0.cResult;
        }
        if((v4 & 0x20) != 0) {
            v2 = propertyModel0.filesize;
        }
        if((v4 & 0x40) != 0) {
            v3 = propertyModel0.edate;
        }
        return propertyModel0.copy(v, s, s1, s2, v1, v2, v3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PropertyModel)) {
            return false;
        }
        if(this.version != ((PropertyModel)object0).version) {
            return false;
        }
        if(!A.areEqual(this.filename, ((PropertyModel)object0).filename)) {
            return false;
        }
        if(!A.areEqual(this.contentType, ((PropertyModel)object0).contentType)) {
            return false;
        }
        if(!A.areEqual(this.origin, ((PropertyModel)object0).origin)) {
            return false;
        }
        if(this.cResult != ((PropertyModel)object0).cResult) {
            return false;
        }
        return this.filesize == ((PropertyModel)object0).filesize ? this.edate == ((PropertyModel)object0).edate : false;
    }

    public final int getCResult() {
        return this.cResult;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final int getEdate() {
        return this.edate;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final int getFilesize() {
        return this.filesize;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final int getVersion() {
        return this.version;
    }

    @Override
    public int hashCode() {
        return this.edate + j0.c(this.filesize, j0.c(this.cResult, j0.e(j0.e(j0.e(this.version * 0x1F, 0x1F, this.filename), 0x1F, this.contentType), 0x1F, this.origin), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("PropertyModel(version=", this.version, ", filename=", this.filename, ", contentType=");
        z.z(stringBuilder0, this.contentType, ", origin=", this.origin, ", cResult=");
        e.D(stringBuilder0, this.cResult, ", filesize=", this.filesize, ", edate=");
        return e.l(this.edate, ")", stringBuilder0);
    }
}

