package net.daum.android.cafe.activity.write.article.data.dto.article;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003JO\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001A\u00020\u0003HÖ\u0001J\t\u0010#\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000ER\u0011\u0010\n\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000E¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/ImageFileFromDraft;", "Ljava/io/Serializable;", "seq", "", "name", "", "fileSize", "mimeType", "imageUrl", "width", "height", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;II)V", "getSeq", "()I", "getName", "()Ljava/lang/String;", "getFileSize", "getMimeType", "getImageUrl", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageFileFromDraft implements Serializable {
    public static final int $stable;
    private final int fileSize;
    private final int height;
    private final String imageUrl;
    private final String mimeType;
    private final String name;
    private final int seq;
    private final int width;

    public ImageFileFromDraft(int v, String s, int v1, String s1, String s2, int v2, int v3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "mimeType");
        A.checkNotNullParameter(s2, "imageUrl");
        super();
        this.seq = v;
        this.name = s;
        this.fileSize = v1;
        this.mimeType = s1;
        this.imageUrl = s2;
        this.width = v2;
        this.height = v3;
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
        return this.imageUrl;
    }

    public final int component6() {
        return this.width;
    }

    public final int component7() {
        return this.height;
    }

    public final ImageFileFromDraft copy(int v, String s, int v1, String s1, String s2, int v2, int v3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "mimeType");
        A.checkNotNullParameter(s2, "imageUrl");
        return new ImageFileFromDraft(v, s, v1, s1, s2, v2, v3);
    }

    public static ImageFileFromDraft copy$default(ImageFileFromDraft imageFileFromDraft0, int v, String s, int v1, String s1, String s2, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = imageFileFromDraft0.seq;
        }
        if((v4 & 2) != 0) {
            s = imageFileFromDraft0.name;
        }
        if((v4 & 4) != 0) {
            v1 = imageFileFromDraft0.fileSize;
        }
        if((v4 & 8) != 0) {
            s1 = imageFileFromDraft0.mimeType;
        }
        if((v4 & 16) != 0) {
            s2 = imageFileFromDraft0.imageUrl;
        }
        if((v4 & 0x20) != 0) {
            v2 = imageFileFromDraft0.width;
        }
        if((v4 & 0x40) != 0) {
            v3 = imageFileFromDraft0.height;
        }
        return imageFileFromDraft0.copy(v, s, v1, s1, s2, v2, v3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ImageFileFromDraft)) {
            return false;
        }
        if(this.seq != ((ImageFileFromDraft)object0).seq) {
            return false;
        }
        if(!A.areEqual(this.name, ((ImageFileFromDraft)object0).name)) {
            return false;
        }
        if(this.fileSize != ((ImageFileFromDraft)object0).fileSize) {
            return false;
        }
        if(!A.areEqual(this.mimeType, ((ImageFileFromDraft)object0).mimeType)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((ImageFileFromDraft)object0).imageUrl)) {
            return false;
        }
        return this.width == ((ImageFileFromDraft)object0).width ? this.height == ((ImageFileFromDraft)object0).height : false;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageUrl() {
        return this.imageUrl;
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

    public final int getWidth() {
        return this.width;
    }

    @Override
    public int hashCode() {
        return this.height + j0.c(this.width, j0.e(j0.e(j0.c(this.fileSize, j0.e(this.seq * 0x1F, 0x1F, this.name), 0x1F), 0x1F, this.mimeType), 0x1F, this.imageUrl), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("ImageFileFromDraft(seq=", this.seq, ", name=", this.name, ", fileSize=");
        j0.y(this.fileSize, ", mimeType=", this.mimeType, ", imageUrl=", stringBuilder0);
        a.A(this.width, this.imageUrl, ", width=", ", height=", stringBuilder0);
        return e.l(this.height, ")", stringBuilder0);
    }
}

