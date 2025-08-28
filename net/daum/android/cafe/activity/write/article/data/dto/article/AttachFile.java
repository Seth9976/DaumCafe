package net.daum.android.cafe.activity.write.article.data.dto.article;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/AttachFile;", "", "fileUrl", "", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFileUrl", "()Ljava/lang/String;", "getMimeType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AttachFile {
    public static final int $stable;
    private final String fileUrl;
    private final String mimeType;

    public AttachFile(String s, String s1) {
        A.checkNotNullParameter(s, "fileUrl");
        A.checkNotNullParameter(s1, "mimeType");
        super();
        this.fileUrl = s;
        this.mimeType = s1;
    }

    public final String component1() {
        return this.fileUrl;
    }

    public final String component2() {
        return this.mimeType;
    }

    public final AttachFile copy(String s, String s1) {
        A.checkNotNullParameter(s, "fileUrl");
        A.checkNotNullParameter(s1, "mimeType");
        return new AttachFile(s, s1);
    }

    public static AttachFile copy$default(AttachFile attachFile0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = attachFile0.fileUrl;
        }
        if((v & 2) != 0) {
            s1 = attachFile0.mimeType;
        }
        return attachFile0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AttachFile)) {
            return false;
        }
        return A.areEqual(this.fileUrl, ((AttachFile)object0).fileUrl) ? A.areEqual(this.mimeType, ((AttachFile)object0).mimeType) : false;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    @Override
    public int hashCode() {
        return this.mimeType.hashCode() + this.fileUrl.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "AttachFile(fileUrl=" + this.fileUrl + ", mimeType=" + this.mimeType + ")";
    }
}

