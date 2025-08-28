package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000B\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000E\u000F\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "<init>", "()V", "RecommendTablesItemModel", "LabelItemModel", "PopularTableModel", "LatestPostModel", "NativeAdModel", "NativeAdPlaceholderModel", "UnknownTableItemModel", "BannerModel", "GuidanceModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$BannerModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$GuidanceModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LabelItemModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LatestPostModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$NativeAdModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$NativeAdPlaceholderModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$PopularTableModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$RecommendTablesItemModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$UnknownTableItemModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeMainHomeItemModel implements a {
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\nHÆ\u0003JE\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\nHÆ\u0001J\u0013\u0010\u001D\u001A\u00020\n2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$BannerModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "bannerId", "", "name", "", "imageUrl", "url", "bgColor", "visible", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBannerId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getUrl", "getBgColor", "getVisible", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class BannerModel extends OcafeMainHomeItemModel {
        public static final int $stable;
        private final long bannerId;
        private final String bgColor;
        private final String imageUrl;
        private final String name;
        private final String url;
        private final boolean visible;

        public BannerModel(long v, String s, String s1, String s2, String s3, boolean z) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "imageUrl");
            A.checkNotNullParameter(s2, "url");
            A.checkNotNullParameter(s3, "bgColor");
            super(null);
            this.bannerId = v;
            this.name = s;
            this.imageUrl = s1;
            this.url = s2;
            this.bgColor = s3;
            this.visible = z;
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

        public final String component5() {
            return this.bgColor;
        }

        public final boolean component6() {
            return this.visible;
        }

        public final BannerModel copy(long v, String s, String s1, String s2, String s3, boolean z) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "imageUrl");
            A.checkNotNullParameter(s2, "url");
            A.checkNotNullParameter(s3, "bgColor");
            return new BannerModel(v, s, s1, s2, s3, z);
        }

        public static BannerModel copy$default(BannerModel ocafeMainHomeItemModel$BannerModel0, long v, String s, String s1, String s2, String s3, boolean z, int v1, Object object0) {
            long v2 = (v1 & 1) == 0 ? v : ocafeMainHomeItemModel$BannerModel0.bannerId;
            String s4 = (v1 & 2) == 0 ? s : ocafeMainHomeItemModel$BannerModel0.name;
            String s5 = (v1 & 4) == 0 ? s1 : ocafeMainHomeItemModel$BannerModel0.imageUrl;
            String s6 = (v1 & 8) == 0 ? s2 : ocafeMainHomeItemModel$BannerModel0.url;
            String s7 = (v1 & 16) == 0 ? s3 : ocafeMainHomeItemModel$BannerModel0.bgColor;
            return (v1 & 0x20) == 0 ? ocafeMainHomeItemModel$BannerModel0.copy(v2, s4, s5, s6, s7, z) : ocafeMainHomeItemModel$BannerModel0.copy(v2, s4, s5, s6, s7, ocafeMainHomeItemModel$BannerModel0.visible);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof BannerModel)) {
                return false;
            }
            if(this.bannerId != ((BannerModel)object0).bannerId) {
                return false;
            }
            if(!A.areEqual(this.name, ((BannerModel)object0).name)) {
                return false;
            }
            if(!A.areEqual(this.imageUrl, ((BannerModel)object0).imageUrl)) {
                return false;
            }
            if(!A.areEqual(this.url, ((BannerModel)object0).url)) {
                return false;
            }
            return A.areEqual(this.bgColor, ((BannerModel)object0).bgColor) ? this.visible == ((BannerModel)object0).visible : false;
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
            return Boolean.hashCode(this.visible) + j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.bannerId) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl), 0x1F, this.url), 0x1F, this.bgColor);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = z.n("BannerModel(bannerId=", this.bannerId, ", name=", this.name);
            z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", url=", this.url);
            stringBuilder0.append(", bgColor=");
            stringBuilder0.append(this.bgColor);
            stringBuilder0.append(", visible=");
            stringBuilder0.append(this.visible);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$GuidanceModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class GuidanceModel extends OcafeMainHomeItemModel {
        public static final int $stable;
        private final String text;

        public GuidanceModel(String s) {
            A.checkNotNullParameter(s, "text");
            super(null);
            this.text = s;
        }

        public final String component1() {
            return this.text;
        }

        public final GuidanceModel copy(String s) {
            A.checkNotNullParameter(s, "text");
            return new GuidanceModel(s);
        }

        public static GuidanceModel copy$default(GuidanceModel ocafeMainHomeItemModel$GuidanceModel0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafeMainHomeItemModel$GuidanceModel0.text;
            }
            return ocafeMainHomeItemModel$GuidanceModel0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof GuidanceModel ? A.areEqual(this.text, ((GuidanceModel)object0).text) : false;
        }

        public final String getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            return this.text.hashCode();
        }

        @Override
        public String toString() {
            return "GuidanceModel(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LabelItemModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "name", "", "dataType", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDataType", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LabelItemModel extends OcafeMainHomeItemModel {
        public static final int $stable;
        private final String dataType;
        private final String name;
        private final String url;

        public LabelItemModel(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "dataType");
            A.checkNotNullParameter(s2, "url");
            super(null);
            this.name = s;
            this.dataType = s1;
            this.url = s2;
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.dataType;
        }

        public final String component3() {
            return this.url;
        }

        public final LabelItemModel copy(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "dataType");
            A.checkNotNullParameter(s2, "url");
            return new LabelItemModel(s, s1, s2);
        }

        public static LabelItemModel copy$default(LabelItemModel ocafeMainHomeItemModel$LabelItemModel0, String s, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafeMainHomeItemModel$LabelItemModel0.name;
            }
            if((v & 2) != 0) {
                s1 = ocafeMainHomeItemModel$LabelItemModel0.dataType;
            }
            if((v & 4) != 0) {
                s2 = ocafeMainHomeItemModel$LabelItemModel0.url;
            }
            return ocafeMainHomeItemModel$LabelItemModel0.copy(s, s1, s2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof LabelItemModel)) {
                return false;
            }
            if(!A.areEqual(this.name, ((LabelItemModel)object0).name)) {
                return false;
            }
            return A.areEqual(this.dataType, ((LabelItemModel)object0).dataType) ? A.areEqual(this.url, ((LabelItemModel)object0).url) : false;
        }

        public final String getDataType() {
            return this.dataType;
        }

        public final String getName() {
            return this.name;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return this.url.hashCode() + j0.e(this.name.hashCode() * 0x1F, 0x1F, this.dataType);
        }

        @Override
        public String toString() {
            return j0.r(androidx.compose.ui.contentcapture.a.w("LabelItemModel(name=", this.name, ", dataType=", this.dataType, ", url="), this.url, ")");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LatestPostModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "data", "Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/PostForListModel;)V", "getData", "()Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LatestPostModel extends OcafeMainHomeItemModel {
        public static final int $stable = 8;
        private final PostForListModel data;

        public LatestPostModel(PostForListModel postForListModel0) {
            A.checkNotNullParameter(postForListModel0, "data");
            super(null);
            this.data = postForListModel0;
        }

        public final PostForListModel component1() {
            return this.data;
        }

        public final LatestPostModel copy(PostForListModel postForListModel0) {
            A.checkNotNullParameter(postForListModel0, "data");
            return new LatestPostModel(postForListModel0);
        }

        public static LatestPostModel copy$default(LatestPostModel ocafeMainHomeItemModel$LatestPostModel0, PostForListModel postForListModel0, int v, Object object0) {
            if((v & 1) != 0) {
                postForListModel0 = ocafeMainHomeItemModel$LatestPostModel0.data;
            }
            return ocafeMainHomeItemModel$LatestPostModel0.copy(postForListModel0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof LatestPostModel ? A.areEqual(this.data, ((LatestPostModel)object0).data) : false;
        }

        public final PostForListModel getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override
        public String toString() {
            return "LatestPostModel(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$NativeAdModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "nativeAdBinder", "Lcom/kakao/adfit/ads/media/NativeAdBinder;", "id", "", "<init>", "(Lcom/kakao/adfit/ads/media/NativeAdBinder;J)V", "getNativeAdBinder", "()Lcom/kakao/adfit/ads/media/NativeAdBinder;", "getId", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NativeAdModel extends OcafeMainHomeItemModel {
        public static final int $stable = 8;
        private final long id;
        private final NativeAdBinder nativeAdBinder;

        public NativeAdModel(NativeAdBinder nativeAdBinder0, long v) {
            A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
            super(null);
            this.nativeAdBinder = nativeAdBinder0;
            this.id = v;
        }

        public NativeAdModel(NativeAdBinder nativeAdBinder0, long v, int v1, s s0) {
            if((v1 & 2) != 0) {
                v = System.nanoTime();
            }
            this(nativeAdBinder0, v);
        }

        public final NativeAdBinder component1() {
            return this.nativeAdBinder;
        }

        public final long component2() {
            return this.id;
        }

        public final NativeAdModel copy(NativeAdBinder nativeAdBinder0, long v) {
            A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
            return new NativeAdModel(nativeAdBinder0, v);
        }

        public static NativeAdModel copy$default(NativeAdModel ocafeMainHomeItemModel$NativeAdModel0, NativeAdBinder nativeAdBinder0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                nativeAdBinder0 = ocafeMainHomeItemModel$NativeAdModel0.nativeAdBinder;
            }
            if((v1 & 2) != 0) {
                v = ocafeMainHomeItemModel$NativeAdModel0.id;
            }
            return ocafeMainHomeItemModel$NativeAdModel0.copy(nativeAdBinder0, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof NativeAdModel)) {
                return false;
            }
            return A.areEqual(this.nativeAdBinder, ((NativeAdModel)object0).nativeAdBinder) ? this.id == ((NativeAdModel)object0).id : false;
        }

        public final long getId() {
            return this.id;
        }

        public final NativeAdBinder getNativeAdBinder() {
            return this.nativeAdBinder;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(this.id) + this.nativeAdBinder.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "NativeAdModel(nativeAdBinder=" + this.nativeAdBinder + ", id=" + this.id + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$NativeAdPlaceholderModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "id", "", "<init>", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NativeAdPlaceholderModel extends OcafeMainHomeItemModel {
        public static final int $stable;
        private final long id;

        public NativeAdPlaceholderModel() {
            this(0L, 1, null);
        }

        public NativeAdPlaceholderModel(long v) {
            super(null);
            this.id = v;
        }

        public NativeAdPlaceholderModel(long v, int v1, s s0) {
            if((v1 & 1) != 0) {
                v = System.nanoTime();
            }
            this(v);
        }

        public final long component1() {
            return this.id;
        }

        public final NativeAdPlaceholderModel copy(long v) {
            return new NativeAdPlaceholderModel(v);
        }

        public static NativeAdPlaceholderModel copy$default(NativeAdPlaceholderModel ocafeMainHomeItemModel$NativeAdPlaceholderModel0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = ocafeMainHomeItemModel$NativeAdPlaceholderModel0.id;
            }
            return ocafeMainHomeItemModel$NativeAdPlaceholderModel0.copy(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof NativeAdPlaceholderModel ? this.id == ((NativeAdPlaceholderModel)object0).id : false;
        }

        public final long getId() {
            return this.id;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(this.id);
        }

        @Override
        public String toString() {
            return androidx.compose.ui.contentcapture.a.j(this.id, "NativeAdPlaceholderModel(id=", ")");
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\b\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\b\u0010\u0019\u001A\u0004\u0018\u00010\u001A\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0006H\u00C6\u0003J\t\u00108\u001A\u00020\bH\u00C6\u0003J\t\u00109\u001A\u00020\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\u0003H\u00C6\u0003J\t\u0010;\u001A\u00020\bH\u00C6\u0003J\t\u0010<\u001A\u00020\rH\u00C6\u0003J\t\u0010=\u001A\u00020\rH\u00C6\u0003J\t\u0010>\u001A\u00020\rH\u00C6\u0003J\t\u0010?\u001A\u00020\u0011H\u00C6\u0003J\t\u0010@\u001A\u00020\u0013H\u00C6\u0003J\t\u0010A\u001A\u00020\u0015H\u00C6\u0003J\u000F\u0010B\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017H\u00C6\u0003J\u000B\u0010C\u001A\u0004\u0018\u00010\u001AH\u00C6\u0003J\u00A7\u0001\u0010D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\b2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00152\u000E\b\u0002\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u00172\n\b\u0002\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u00C6\u0001J\u0013\u0010E\u001A\u00020\u00132\b\u0010F\u001A\u0004\u0018\u00010GH\u00D6\u0003J\t\u0010H\u001A\u00020\u0003H\u00D6\u0001J\t\u0010I\u001A\u00020\rH\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001ER\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001ER\u0011\u0010\u000B\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010#R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0011\u0010\u000E\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010(R\u0011\u0010\u000F\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010(R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010-R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0017\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0013\u0010\u0019\u001A\u0004\u0018\u00010\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0011\u00104\u001A\u00020\u00138F\u00A2\u0006\u0006\u001A\u0004\b4\u0010-\u00A8\u0006J"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$PopularTableModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "rank", "", "previousRank", "score", "", "tableId", "", "favoriteCount", "guestCount", "postCount", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "isHot", "", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "posts", "", "Lnet/daum/android/cafe/v5/domain/model/TableExploreNewPostItemModel;", "categoryPopularTableType", "Lnet/daum/android/cafe/v5/domain/model/CategoryPopularTableType;", "<init>", "(IIDJIIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;ZLnet/daum/android/cafe/favorite/FavoriteState;Ljava/util/List;Lnet/daum/android/cafe/v5/domain/model/CategoryPopularTableType;)V", "getRank", "()I", "getPreviousRank", "getScore", "()D", "getTableId", "()J", "getFavoriteCount", "getGuestCount", "getPostCount", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "()Z", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "getPosts", "()Ljava/util/List;", "getCategoryPopularTableType", "()Lnet/daum/android/cafe/v5/domain/model/CategoryPopularTableType;", "isCategoryType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PopularTableModel extends OcafeMainHomeItemModel {
        public static final int $stable = 8;
        private final CategoryPopularTableType categoryPopularTableType;
        private final String description;
        private final int favoriteCount;
        private final FavoriteState favoriteState;
        private final int guestCount;
        private final String imageUrl;
        private final boolean isHot;
        private final String name;
        private final long postCount;
        private final List posts;
        private final int previousRank;
        private final int rank;
        private final double score;
        private final long tableId;
        private final TableTypeModel tableType;

        public PopularTableModel(int v, int v1, double f, long v2, int v3, int v4, long v5, String s, String s1, String s2, TableTypeModel tableTypeModel0, boolean z, FavoriteState favoriteState0, List list0, CategoryPopularTableType categoryPopularTableType0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "imageUrl");
            A.checkNotNullParameter(tableTypeModel0, "tableType");
            A.checkNotNullParameter(favoriteState0, "favoriteState");
            A.checkNotNullParameter(list0, "posts");
            super(null);
            this.rank = v;
            this.previousRank = v1;
            this.score = f;
            this.tableId = v2;
            this.favoriteCount = v3;
            this.guestCount = v4;
            this.postCount = v5;
            this.name = s;
            this.description = s1;
            this.imageUrl = s2;
            this.tableType = tableTypeModel0;
            this.isHot = z;
            this.favoriteState = favoriteState0;
            this.posts = list0;
            this.categoryPopularTableType = categoryPopularTableType0;
        }

        public final int component1() {
            return this.rank;
        }

        public final String component10() {
            return this.imageUrl;
        }

        public final TableTypeModel component11() {
            return this.tableType;
        }

        public final boolean component12() {
            return this.isHot;
        }

        public final FavoriteState component13() {
            return this.favoriteState;
        }

        public final List component14() {
            return this.posts;
        }

        public final CategoryPopularTableType component15() {
            return this.categoryPopularTableType;
        }

        public final int component2() {
            return this.previousRank;
        }

        public final double component3() {
            return this.score;
        }

        public final long component4() {
            return this.tableId;
        }

        public final int component5() {
            return this.favoriteCount;
        }

        public final int component6() {
            return this.guestCount;
        }

        public final long component7() {
            return this.postCount;
        }

        public final String component8() {
            return this.name;
        }

        public final String component9() {
            return this.description;
        }

        public final PopularTableModel copy(int v, int v1, double f, long v2, int v3, int v4, long v5, String s, String s1, String s2, TableTypeModel tableTypeModel0, boolean z, FavoriteState favoriteState0, List list0, CategoryPopularTableType categoryPopularTableType0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "imageUrl");
            A.checkNotNullParameter(tableTypeModel0, "tableType");
            A.checkNotNullParameter(favoriteState0, "favoriteState");
            A.checkNotNullParameter(list0, "posts");
            return new PopularTableModel(v, v1, f, v2, v3, v4, v5, s, s1, s2, tableTypeModel0, z, favoriteState0, list0, categoryPopularTableType0);
        }

        public static PopularTableModel copy$default(PopularTableModel ocafeMainHomeItemModel$PopularTableModel0, int v, int v1, double f, long v2, int v3, int v4, long v5, String s, String s1, String s2, TableTypeModel tableTypeModel0, boolean z, FavoriteState favoriteState0, List list0, CategoryPopularTableType categoryPopularTableType0, int v6, Object object0) {
            int v7 = (v6 & 1) == 0 ? v : ocafeMainHomeItemModel$PopularTableModel0.rank;
            int v8 = (v6 & 2) == 0 ? v1 : ocafeMainHomeItemModel$PopularTableModel0.previousRank;
            double f1 = (v6 & 4) == 0 ? f : ocafeMainHomeItemModel$PopularTableModel0.score;
            long v9 = (v6 & 8) == 0 ? v2 : ocafeMainHomeItemModel$PopularTableModel0.tableId;
            int v10 = (v6 & 16) == 0 ? v3 : ocafeMainHomeItemModel$PopularTableModel0.favoriteCount;
            int v11 = (v6 & 0x20) == 0 ? v4 : ocafeMainHomeItemModel$PopularTableModel0.guestCount;
            long v12 = (v6 & 0x40) == 0 ? v5 : ocafeMainHomeItemModel$PopularTableModel0.postCount;
            String s3 = (v6 & 0x80) == 0 ? s : ocafeMainHomeItemModel$PopularTableModel0.name;
            String s4 = (v6 & 0x100) == 0 ? s1 : ocafeMainHomeItemModel$PopularTableModel0.description;
            String s5 = (v6 & 0x200) == 0 ? s2 : ocafeMainHomeItemModel$PopularTableModel0.imageUrl;
            TableTypeModel tableTypeModel1 = (v6 & 0x400) == 0 ? tableTypeModel0 : ocafeMainHomeItemModel$PopularTableModel0.tableType;
            boolean z1 = (v6 & 0x800) == 0 ? z : ocafeMainHomeItemModel$PopularTableModel0.isHot;
            FavoriteState favoriteState1 = (v6 & 0x1000) == 0 ? favoriteState0 : ocafeMainHomeItemModel$PopularTableModel0.favoriteState;
            List list1 = (v6 & 0x2000) == 0 ? list0 : ocafeMainHomeItemModel$PopularTableModel0.posts;
            return (v6 & 0x4000) == 0 ? ocafeMainHomeItemModel$PopularTableModel0.copy(v7, v8, f1, v9, v10, v11, v12, s3, s4, s5, tableTypeModel1, z1, favoriteState1, list1, categoryPopularTableType0) : ocafeMainHomeItemModel$PopularTableModel0.copy(v7, v8, f1, v9, v10, v11, v12, s3, s4, s5, tableTypeModel1, z1, favoriteState1, list1, ocafeMainHomeItemModel$PopularTableModel0.categoryPopularTableType);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof PopularTableModel)) {
                return false;
            }
            if(this.rank != ((PopularTableModel)object0).rank) {
                return false;
            }
            if(this.previousRank != ((PopularTableModel)object0).previousRank) {
                return false;
            }
            if(Double.compare(this.score, ((PopularTableModel)object0).score) != 0) {
                return false;
            }
            if(this.tableId != ((PopularTableModel)object0).tableId) {
                return false;
            }
            if(this.favoriteCount != ((PopularTableModel)object0).favoriteCount) {
                return false;
            }
            if(this.guestCount != ((PopularTableModel)object0).guestCount) {
                return false;
            }
            if(this.postCount != ((PopularTableModel)object0).postCount) {
                return false;
            }
            if(!A.areEqual(this.name, ((PopularTableModel)object0).name)) {
                return false;
            }
            if(!A.areEqual(this.description, ((PopularTableModel)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.imageUrl, ((PopularTableModel)object0).imageUrl)) {
                return false;
            }
            if(this.tableType != ((PopularTableModel)object0).tableType) {
                return false;
            }
            if(this.isHot != ((PopularTableModel)object0).isHot) {
                return false;
            }
            if(!A.areEqual(this.favoriteState, ((PopularTableModel)object0).favoriteState)) {
                return false;
            }
            return A.areEqual(this.posts, ((PopularTableModel)object0).posts) ? this.categoryPopularTableType == ((PopularTableModel)object0).categoryPopularTableType : false;
        }

        public final CategoryPopularTableType getCategoryPopularTableType() {
            return this.categoryPopularTableType;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getFavoriteCount() {
            return this.favoriteCount;
        }

        public final FavoriteState getFavoriteState() {
            return this.favoriteState;
        }

        public final int getGuestCount() {
            return this.guestCount;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final long getPostCount() {
            return this.postCount;
        }

        public final List getPosts() {
            return this.posts;
        }

        public final int getPreviousRank() {
            return this.previousRank;
        }

        public final int getRank() {
            return this.rank;
        }

        public final double getScore() {
            return this.score;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final TableTypeModel getTableType() {
            return this.tableType;
        }

        @Override
        public int hashCode() {
            int v = j0.i(this.posts, (this.favoriteState.hashCode() + j0.f((this.tableType.hashCode() + j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.c(this.guestCount, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c((Double.hashCode(this.score) + j0.c(this.previousRank, this.rank * 0x1F, 0x1F)) * 0x1F, 0x1F, this.tableId), 0x1F), 0x1F), 0x1F, this.postCount), 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl)) * 0x1F, 0x1F, this.isHot)) * 0x1F, 0x1F);
            return this.categoryPopularTableType == null ? v : v + this.categoryPopularTableType.hashCode();
        }

        public final boolean isCategoryType() {
            return this.categoryPopularTableType == CategoryPopularTableType.Category;
        }

        public final boolean isHot() {
            return this.isHot;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = e.t(this.rank, this.previousRank, "PopularTableModel(rank=", ", previousRank=", ", score=");
            stringBuilder0.append(this.score);
            stringBuilder0.append(", tableId=");
            stringBuilder0.append(this.tableId);
            stringBuilder0.append(", favoriteCount=");
            e.D(stringBuilder0, this.favoriteCount, ", guestCount=", this.guestCount, ", postCount=");
            stringBuilder0.append(this.postCount);
            stringBuilder0.append(", name=");
            stringBuilder0.append(this.name);
            z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
            stringBuilder0.append(", tableType=");
            stringBuilder0.append(this.tableType);
            stringBuilder0.append(", isHot=");
            stringBuilder0.append(this.isHot);
            stringBuilder0.append(", favoriteState=");
            stringBuilder0.append(this.favoriteState);
            stringBuilder0.append(", posts=");
            stringBuilder0.append(this.posts);
            stringBuilder0.append(", categoryPopularTableType=");
            stringBuilder0.append(this.categoryPopularTableType);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$RecommendTablesItemModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "recommendTables", "", "Lnet/daum/android/cafe/v5/domain/model/RecommendTableItemModel;", "<init>", "(Ljava/util/List;)V", "getRecommendTables", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class RecommendTablesItemModel extends OcafeMainHomeItemModel {
        public static final int $stable = 8;
        private final List recommendTables;

        public RecommendTablesItemModel(List list0) {
            A.checkNotNullParameter(list0, "recommendTables");
            super(null);
            this.recommendTables = list0;
        }

        public final List component1() {
            return this.recommendTables;
        }

        public final RecommendTablesItemModel copy(List list0) {
            A.checkNotNullParameter(list0, "recommendTables");
            return new RecommendTablesItemModel(list0);
        }

        public static RecommendTablesItemModel copy$default(RecommendTablesItemModel ocafeMainHomeItemModel$RecommendTablesItemModel0, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = ocafeMainHomeItemModel$RecommendTablesItemModel0.recommendTables;
            }
            return ocafeMainHomeItemModel$RecommendTablesItemModel0.copy(list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof RecommendTablesItemModel ? A.areEqual(this.recommendTables, ((RecommendTablesItemModel)object0).recommendTables) : false;
        }

        public final List getRecommendTables() {
            return this.recommendTables;
        }

        @Override
        public int hashCode() {
            return this.recommendTables.hashCode();
        }

        @Override
        public String toString() {
            return "RecommendTablesItemModel(recommendTables=" + this.recommendTables + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$UnknownTableItemModel;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UnknownTableItemModel extends OcafeMainHomeItemModel {
        public static final int $stable;
        public static final UnknownTableItemModel INSTANCE;

        static {
            UnknownTableItemModel.INSTANCE = new UnknownTableItemModel();
        }

        private UnknownTableItemModel() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UnknownTableItemModel;
        }

        @Override
        public int hashCode() {
            return 0x4B36E2E0;
        }

        @Override
        public String toString() {
            return "UnknownTableItemModel";
        }
    }

    public static final int $stable;

    private OcafeMainHomeItemModel() {
        super();
    }

    public OcafeMainHomeItemModel(s s0) {
        this();
    }
}

