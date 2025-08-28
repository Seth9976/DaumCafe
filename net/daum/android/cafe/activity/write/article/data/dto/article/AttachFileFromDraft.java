package net.daum.android.cafe.activity.write.article.data.dto.article;

import B.e;
import androidx.compose.animation.j0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J;\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001J\t\u0010\u001D\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000E¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/AttachFileFromDraft;", "Ljava/io/Serializable;", "seq", "", "name", "", "fileSize", "mimeType", "downloadUrl", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getSeq", "()I", "getName", "()Ljava/lang/String;", "getFileSize", "getMimeType", "getDownloadUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AttachFileFromDraft implements Serializable {
    public static final int $stable;
    private final String downloadUrl;
    private final int fileSize;
    private final String mimeType;
    private final String name;
    private final int seq;

    public AttachFileFromDraft(int v, String s, int v1, String s1, String s2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "mimeType");
        A.checkNotNullParameter(s2, "downloadUrl");
        super();
        this.seq = v;
        this.name = s;
        this.fileSize = v1;
        this.mimeType = s1;
        this.downloadUrl = s2;
    }

    public final int component1() {
        return this.seq;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.fileSize;
    }

    public final String component4() {
        return this.mimeType;
    }

    public final String component5() {
        return this.downloadUrl;
    }

    public final AttachFileFromDraft copy(int v, String s, int v1, String s1, String s2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "mimeType");
        A.checkNotNullParameter(s2, "downloadUrl");
        return new AttachFileFromDraft(v, s, v1, s1, s2);
    }

    public static AttachFileFromDraft copy$default(AttachFileFromDraft attachFileFromDraft0, int v, String s, int v1, String s1, String s2, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = attachFileFromDraft0.seq;
        }
        if((v2 & 2) != 0) {
            s = attachFileFromDraft0.name;
        }
        if((v2 & 4) != 0) {
            v1 = attachFileFromDraft0.fileSize;
        }
        if((v2 & 8) != 0) {
            s1 = attachFileFromDraft0.mimeType;
        }
        if((v2 & 16) != 0) {
            s2 = attachFileFromDraft0.downloadUrl;
        }
        return attachFileFromDraft0.copy(v, s, v1, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AttachFileFromDraft)) {
            return false;
        }
        if(this.seq != ((AttachFileFromDraft)object0).seq) {
            return false;
        }
        if(!A.areEqual(this.name, ((AttachFileFromDraft)object0).name)) {
            return false;
        }
        if(this.fileSize != ((AttachFileFromDraft)object0).fileSize) {
            return false;
        }
        return A.areEqual(this.mimeType, ((AttachFileFromDraft)object0).mimeType) ? A.areEqual(this.downloadUrl, ((AttachFileFromDraft)object0).downloadUrl) : false;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSeq() {
        return this.seq;
    }

    @Override
    public int hashCode() {
        return this.downloadUrl.hashCode() + j0.e(j0.c(this.fileSize, j0.e(this.seq * 0x1F, 0x1F, this.name), 0x1F), 0x1F, this.mimeType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("AttachFileFromDraft(seq=", this.seq, ", name=", this.name, ", fileSize=");
        j0.y(this.fileSize, ", mimeType=", this.mimeType, ", downloadUrl=", stringBuilder0);
        return j0.r(stringBuilder0, this.downloadUrl, ")");
    }
}

