package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000BJ\b\u0010\b\u001A\u0004\u0018\u00010\u0003J\u0006\u0010\u0014\u001A\u00020\u0005J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u00052\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u0007HÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "content", "", "hasMoreContent", "", "imageCount", "", "representationImage", "video", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getHasMoreContent", "()Z", "getImageCount", "()I", "getRepresentationImage", "getVideo", "isVideo", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ContentSummaryModel implements a {
    public static final int $stable;
    private final String content;
    private final boolean hasMoreContent;
    private final int imageCount;
    private final String representationImage;
    private final String video;

    public ContentSummaryModel(String s, boolean z, int v, String s1, String s2) {
        A.checkNotNullParameter(s, "content");
        super();
        this.content = s;
        this.hasMoreContent = z;
        this.imageCount = v;
        this.representationImage = s1;
        this.video = s2;
    }

    public final String component1() {
        return this.content;
    }

    public final boolean component2() {
        return this.hasMoreContent;
    }

    public final int component3() {
        return this.imageCount;
    }

    public final String component4() {
        return this.representationImage;
    }

    public final String component5() {
        return this.video;
    }

    public final ContentSummaryModel copy(String s, boolean z, int v, String s1, String s2) {
        A.checkNotNullParameter(s, "content");
        return new ContentSummaryModel(s, z, v, s1, s2);
    }

    public static ContentSummaryModel copy$default(ContentSummaryModel contentSummaryModel0, String s, boolean z, int v, String s1, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = contentSummaryModel0.content;
        }
        if((v1 & 2) != 0) {
            z = contentSummaryModel0.hasMoreContent;
        }
        if((v1 & 4) != 0) {
            v = contentSummaryModel0.imageCount;
        }
        if((v1 & 8) != 0) {
            s1 = contentSummaryModel0.representationImage;
        }
        if((v1 & 16) != 0) {
            s2 = contentSummaryModel0.video;
        }
        return contentSummaryModel0.copy(s, z, v, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ContentSummaryModel)) {
            return false;
        }
        if(!A.areEqual(this.content, ((ContentSummaryModel)object0).content)) {
            return false;
        }
        if(this.hasMoreContent != ((ContentSummaryModel)object0).hasMoreContent) {
            return false;
        }
        if(this.imageCount != ((ContentSummaryModel)object0).imageCount) {
            return false;
        }
        return A.areEqual(this.representationImage, ((ContentSummaryModel)object0).representationImage) ? A.areEqual(this.video, ((ContentSummaryModel)object0).video) : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getHasMoreContent() {
        return this.hasMoreContent;
    }

    public final int getImageCount() {
        return this.imageCount;
    }

    public final String getRepresentationImage() {
        return this.representationImage;
    }

    public final String getVideo() {
        return this.video;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.imageCount, j0.f(this.content.hashCode() * 0x1F, 0x1F, this.hasMoreContent), 0x1F);
        int v1 = 0;
        int v2 = this.representationImage == null ? 0 : this.representationImage.hashCode();
        String s = this.video;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    public final boolean isVideo() {
        return this.imageCount == 0 && (this.video != null && this.video.length() > 0);
    }

    public final String representationImage() {
        return this.representationImage == null ? this.video : this.representationImage;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ContentSummaryModel(content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", hasMoreContent=");
        stringBuilder0.append(this.hasMoreContent);
        stringBuilder0.append(", imageCount=");
        j0.y(this.imageCount, ", representationImage=", this.representationImage, ", video=", stringBuilder0);
        return j0.r(stringBuilder0, this.video, ")");
    }
}

