package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.I;
import net.daum.android.cafe.v5.domain.model.home.HomeBannerModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0019\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001D\u001A\u00020\u000BHÆ\u0003JE\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001F\u001A\u00020\u000B2\b\u0010 \u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001A\u00020\u0005HÖ\u0001J\t\u0010\"\u001A\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeBanner;", "", "bannerId", "", "bgColor", "", "imageUrl", "", "name", "url", "visible", "", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBannerId", "()J", "getBgColor", "()I", "getImageUrl", "()Ljava/lang/String;", "getName", "getUrl", "getVisible", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeBanner {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeBanner$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeBannerModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeBanner;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeBannerModel)a0));
        }

        public HomeBanner from(HomeBannerModel homeBannerModel0) {
            A.checkNotNullParameter(homeBannerModel0, "model");
            return new HomeBanner(homeBannerModel0.getBannerId(), I.parseColor$default(I.INSTANCE, homeBannerModel0.getBgColor(), 0, 2, null), homeBannerModel0.getImageUrl(), homeBannerModel0.getName(), homeBannerModel0.getUrl(), homeBannerModel0.getVisible());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final long bannerId;
    private final int bgColor;
    private final String imageUrl;
    private final String name;
    private final String url;
    private final boolean visible;

    static {
        HomeBanner.Companion = new Companion(null);
    }

    public HomeBanner(long v, int v1, String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(s1, "name");
        A.checkNotNullParameter(s2, "url");
        super();
        this.bannerId = v;
        this.bgColor = v1;
        this.imageUrl = s;
        this.name = s1;
        this.url = s2;
        this.visible = z;
    }

    public final long component1() {
        return this.bannerId;
    }

    public final int component2() {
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

    public final HomeBanner copy(long v, int v1, String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(s1, "name");
        A.checkNotNullParameter(s2, "url");
        return new HomeBanner(v, v1, s, s1, s2, z);
    }

    public static HomeBanner copy$default(HomeBanner homeBanner0, long v, int v1, String s, String s1, String s2, boolean z, int v2, Object object0) {
        long v3 = (v2 & 1) == 0 ? v : homeBanner0.bannerId;
        int v4 = (v2 & 2) == 0 ? v1 : homeBanner0.bgColor;
        String s3 = (v2 & 4) == 0 ? s : homeBanner0.imageUrl;
        String s4 = (v2 & 8) == 0 ? s1 : homeBanner0.name;
        String s5 = (v2 & 16) == 0 ? s2 : homeBanner0.url;
        return (v2 & 0x20) == 0 ? homeBanner0.copy(v3, v4, s3, s4, s5, z) : homeBanner0.copy(v3, v4, s3, s4, s5, homeBanner0.visible);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeBanner)) {
            return false;
        }
        if(this.bannerId != ((HomeBanner)object0).bannerId) {
            return false;
        }
        if(this.bgColor != ((HomeBanner)object0).bgColor) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((HomeBanner)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.name, ((HomeBanner)object0).name)) {
            return false;
        }
        return A.areEqual(this.url, ((HomeBanner)object0).url) ? this.visible == ((HomeBanner)object0).visible : false;
    }

    public final long getBannerId() {
        return this.bannerId;
    }

    public final int getBgColor() {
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
        return Boolean.hashCode(this.visible) + j0.e(j0.e(j0.e(j0.c(this.bgColor, Long.hashCode(this.bannerId) * 0x1F, 0x1F), 0x1F, this.imageUrl), 0x1F, this.name), 0x1F, this.url);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeBanner(bannerId=");
        stringBuilder0.append(this.bannerId);
        stringBuilder0.append(", bgColor=");
        stringBuilder0.append(this.bgColor);
        z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", name=", this.name);
        stringBuilder0.append(", url=");
        stringBuilder0.append(this.url);
        stringBuilder0.append(", visible=");
        stringBuilder0.append(this.visible);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

