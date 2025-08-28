package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0017\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003JS\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/AttachLinkInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "url", "", "title", "description", "imageUrl", "videoUrl", "siteName", "host", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getDescription", "getImageUrl", "getVideoUrl", "getSiteName", "getHost", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AttachLinkInfoModel implements a {
    public static final int $stable;
    private final String description;
    private final String host;
    private final String imageUrl;
    private final String siteName;
    private final String title;
    private final String url;
    private final String videoUrl;

    public AttachLinkInfoModel(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(s5, "siteName");
        A.checkNotNullParameter(s6, "host");
        super();
        this.url = s;
        this.title = s1;
        this.description = s2;
        this.imageUrl = s3;
        this.videoUrl = s4;
        this.siteName = s5;
        this.host = s6;
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final String component5() {
        return this.videoUrl;
    }

    public final String component6() {
        return this.siteName;
    }

    public final String component7() {
        return this.host;
    }

    public final AttachLinkInfoModel copy(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(s5, "siteName");
        A.checkNotNullParameter(s6, "host");
        return new AttachLinkInfoModel(s, s1, s2, s3, s4, s5, s6);
    }

    public static AttachLinkInfoModel copy$default(AttachLinkInfoModel attachLinkInfoModel0, String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, Object object0) {
        if((v & 1) != 0) {
            s = attachLinkInfoModel0.url;
        }
        if((v & 2) != 0) {
            s1 = attachLinkInfoModel0.title;
        }
        if((v & 4) != 0) {
            s2 = attachLinkInfoModel0.description;
        }
        if((v & 8) != 0) {
            s3 = attachLinkInfoModel0.imageUrl;
        }
        if((v & 16) != 0) {
            s4 = attachLinkInfoModel0.videoUrl;
        }
        if((v & 0x20) != 0) {
            s5 = attachLinkInfoModel0.siteName;
        }
        if((v & 0x40) != 0) {
            s6 = attachLinkInfoModel0.host;
        }
        return attachLinkInfoModel0.copy(s, s1, s2, s3, s4, s5, s6);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AttachLinkInfoModel)) {
            return false;
        }
        if(!A.areEqual(this.url, ((AttachLinkInfoModel)object0).url)) {
            return false;
        }
        if(!A.areEqual(this.title, ((AttachLinkInfoModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.description, ((AttachLinkInfoModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((AttachLinkInfoModel)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.videoUrl, ((AttachLinkInfoModel)object0).videoUrl)) {
            return false;
        }
        return A.areEqual(this.siteName, ((AttachLinkInfoModel)object0).siteName) ? A.areEqual(this.host, ((AttachLinkInfoModel)object0).host) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSiteName() {
        return this.siteName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.url.hashCode() * 0x1F, 0x1F, this.title), 0x1F, this.description);
        int v1 = 0;
        int v2 = this.imageUrl == null ? 0 : this.imageUrl.hashCode();
        String s = this.videoUrl;
        if(s != null) {
            v1 = s.hashCode();
        }
        return this.host.hashCode() + j0.e(((v + v2) * 0x1F + v1) * 0x1F, 0x1F, this.siteName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("AttachLinkInfoModel(url=", this.url, ", title=", this.title, ", description=");
        z.z(stringBuilder0, this.description, ", imageUrl=", this.imageUrl, ", videoUrl=");
        z.z(stringBuilder0, this.videoUrl, ", siteName=", this.siteName, ", host=");
        return j0.r(stringBuilder0, this.host, ")");
    }
}

