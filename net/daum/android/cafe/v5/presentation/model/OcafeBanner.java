package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.I;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.BannerModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001F2\u00020\u0001:\u0001\u001FB/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\tHÆ\u0003J;\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001D\u001A\u00020\tHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeBanner;", "", "bannerId", "", "name", "", "imageUrl", "url", "bgColor", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBannerId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getUrl", "getBgColor", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeBanner {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeBanner$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$BannerModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeBanner;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((BannerModel)a0));
        }

        public OcafeBanner from(BannerModel ocafeMainHomeItemModel$BannerModel0) {
            A.checkNotNullParameter(ocafeMainHomeItemModel$BannerModel0, "model");
            return new OcafeBanner(ocafeMainHomeItemModel$BannerModel0.getBannerId(), ocafeMainHomeItemModel$BannerModel0.getName(), ocafeMainHomeItemModel$BannerModel0.getImageUrl(), ocafeMainHomeItemModel$BannerModel0.getUrl(), I.parseColor$default(I.INSTANCE, ocafeMainHomeItemModel$BannerModel0.getBgColor(), 0, 2, null));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final long bannerId;
    private final int bgColor;
    private final String imageUrl;
    private final String name;
    private final String url;

    static {
        OcafeBanner.Companion = new Companion(null);
    }

    public OcafeBanner(long v, String s, String s1, String s2, int v1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "url");
        super();
        this.bannerId = v;
        this.name = s;
        this.imageUrl = s1;
        this.url = s2;
        this.bgColor = v1;
    }

    public final long component1() {
        return this.bannerId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final String component4() {
        return this.url;
    }

    public final int component5() {
        return this.bgColor;
    }

    public final OcafeBanner copy(long v, String s, String s1, String s2, int v1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "url");
        return new OcafeBanner(v, s, s1, s2, v1);
    }

    public static OcafeBanner copy$default(OcafeBanner ocafeBanner0, long v, String s, String s1, String s2, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = ocafeBanner0.bannerId;
        }
        if((v2 & 2) != 0) {
            s = ocafeBanner0.name;
        }
        if((v2 & 4) != 0) {
            s1 = ocafeBanner0.imageUrl;
        }
        if((v2 & 8) != 0) {
            s2 = ocafeBanner0.url;
        }
        if((v2 & 16) != 0) {
            v1 = ocafeBanner0.bgColor;
        }
        return ocafeBanner0.copy(v, s, s1, s2, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeBanner)) {
            return false;
        }
        if(this.bannerId != ((OcafeBanner)object0).bannerId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OcafeBanner)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OcafeBanner)object0).imageUrl)) {
            return false;
        }
        return A.areEqual(this.url, ((OcafeBanner)object0).url) ? this.bgColor == ((OcafeBanner)object0).bgColor : false;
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

    @Override
    public int hashCode() {
        return this.bgColor + j0.e(j0.e(j0.e(Long.hashCode(this.bannerId) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl), 0x1F, this.url);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OcafeBanner(bannerId=", this.bannerId, ", name=", this.name);
        z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", url=", this.url);
        stringBuilder0.append(", bgColor=");
        stringBuilder0.append(this.bgColor);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

