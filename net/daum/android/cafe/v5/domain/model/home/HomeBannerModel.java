package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\nHÆ\u0003JE\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\nHÆ\u0001J\u0013\u0010\u001D\u001A\u00020\n2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeBannerModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "bannerId", "", "bgColor", "", "imageUrl", "name", "url", "visible", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBannerId", "()J", "getBgColor", "()Ljava/lang/String;", "getImageUrl", "getName", "getUrl", "getVisible", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeBannerModel implements a {
    public static final int $stable;
    private final long bannerId;
    private final String bgColor;
    private final String imageUrl;
    private final String name;
    private final String url;
    private final boolean visible;

    public HomeBannerModel(long v, String s, String s1, String s2, String s3, boolean z) {
        A.checkNotNullParameter(s, "bgColor");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "name");
        A.checkNotNullParameter(s3, "url");
        super();
        this.bannerId = v;
        this.bgColor = s;
        this.imageUrl = s1;
        this.name = s2;
        this.url = s3;
        this.visible = z;
    }

    public final long component1() {
        return this.bannerId;
    }

    public final String component2() {
        return this.bgColor;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.url;
    }

    public final boolean component6() {
        return this.visible;
    }

    public final HomeBannerModel copy(long v, String s, String s1, String s2, String s3, boolean z) {
        A.checkNotNullParameter(s, "bgColor");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "name");
        A.checkNotNullParameter(s3, "url");
        return new HomeBannerModel(v, s, s1, s2, s3, z);
    }

    public static HomeBannerModel copy$default(HomeBannerModel homeBannerModel0, long v, String s, String s1, String s2, String s3, boolean z, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : homeBannerModel0.bannerId;
        String s4 = (v1 & 2) == 0 ? s : homeBannerModel0.bgColor;
        String s5 = (v1 & 4) == 0 ? s1 : homeBannerModel0.imageUrl;
        String s6 = (v1 & 8) == 0 ? s2 : homeBannerModel0.name;
        String s7 = (v1 & 16) == 0 ? s3 : homeBannerModel0.url;
        return (v1 & 0x20) == 0 ? homeBannerModel0.copy(v2, s4, s5, s6, s7, z) : homeBannerModel0.copy(v2, s4, s5, s6, s7, homeBannerModel0.visible);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeBannerModel)) {
            return false;
        }
        if(this.bannerId != ((HomeBannerModel)object0).bannerId) {
            return false;
        }
        if(!A.areEqual(this.bgColor, ((HomeBannerModel)object0).bgColor)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((HomeBannerModel)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.name, ((HomeBannerModel)object0).name)) {
            return false;
        }
        return A.areEqual(this.url, ((HomeBannerModel)object0).url) ? this.visible == ((HomeBannerModel)object0).visible : false;
    }

    public final long getBannerId() {
        return this.bannerId;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.visible) + j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.bannerId) * 0x1F, 0x1F, this.bgColor), 0x1F, this.imageUrl), 0x1F, this.name), 0x1F, this.url);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeBannerModel(bannerId=", this.bannerId, ", bgColor=", this.bgColor);
        z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", name=", this.name);
        stringBuilder0.append(", url=");
        stringBuilder0.append(this.url);
        stringBuilder0.append(", visible=");
        stringBuilder0.append(this.visible);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

