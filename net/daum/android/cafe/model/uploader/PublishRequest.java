package net.daum.android.cafe.model.uploader;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003JE\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001E\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/model/uploader/PublishRequest;", "", "fileName", "", "fileSize", "", "grpcode", "mimeType", "target", "url", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getFileSize", "()I", "getGrpcode", "getMimeType", "getTarget", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PublishRequest {
    public static final int $stable;
    private final String fileName;
    private final int fileSize;
    private final String grpcode;
    private final String mimeType;
    private final String target;
    private final String url;

    public PublishRequest(String s, int v, String s1, String s2, String s3, String s4) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(s1, "grpcode");
        A.checkNotNullParameter(s2, "mimeType");
        A.checkNotNullParameter(s3, "target");
        A.checkNotNullParameter(s4, "url");
        super();
        this.fileName = s;
        this.fileSize = v;
        this.grpcode = s1;
        this.mimeType = s2;
        this.target = s3;
        this.url = s4;
    }

    public final String component1() {
        return this.fileName;
    }

    public final int component2() {
        return this.fileSize;
    }

    public final String component3() {
        return this.grpcode;
    }

    public final String component4() {
        return this.mimeType;
    }

    public final String component5() {
        return this.target;
    }

    public final String component6() {
        return this.url;
    }

    public final PublishRequest copy(String s, int v, String s1, String s2, String s3, String s4) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(s1, "grpcode");
        A.checkNotNullParameter(s2, "mimeType");
        A.checkNotNullParameter(s3, "target");
        A.checkNotNullParameter(s4, "url");
        return new PublishRequest(s, v, s1, s2, s3, s4);
    }

    public static PublishRequest copy$default(PublishRequest publishRequest0, String s, int v, String s1, String s2, String s3, String s4, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = publishRequest0.fileName;
        }
        if((v1 & 2) != 0) {
            v = publishRequest0.fileSize;
        }
        if((v1 & 4) != 0) {
            s1 = publishRequest0.grpcode;
        }
        if((v1 & 8) != 0) {
            s2 = publishRequest0.mimeType;
        }
        if((v1 & 16) != 0) {
            s3 = publishRequest0.target;
        }
        if((v1 & 0x20) != 0) {
            s4 = publishRequest0.url;
        }
        return publishRequest0.copy(s, v, s1, s2, s3, s4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PublishRequest)) {
            return false;
        }
        if(!A.areEqual(this.fileName, ((PublishRequest)object0).fileName)) {
            return false;
        }
        if(this.fileSize != ((PublishRequest)object0).fileSize) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((PublishRequest)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.mimeType, ((PublishRequest)object0).mimeType)) {
            return false;
        }
        return A.areEqual(this.target, ((PublishRequest)object0).target) ? A.areEqual(this.url, ((PublishRequest)object0).url) : false;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.url.hashCode() + j0.e(j0.e(j0.e(j0.c(this.fileSize, this.fileName.hashCode() * 0x1F, 0x1F), 0x1F, this.grpcode), 0x1F, this.mimeType), 0x1F, this.target);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.v("PublishRequest(fileName=", this.fileSize, this.fileName, ", fileSize=", ", grpcode=");
        z.z(stringBuilder0, this.grpcode, ", mimeType=", this.mimeType, ", target=");
        return a.t(stringBuilder0, this.target, ", url=", this.url, ")");
    }
}

