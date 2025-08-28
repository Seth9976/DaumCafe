package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000B\f\r\u000E\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "<init>", "()V", "Unknown", "Image", "Video", "OpenGraph", "OpenGraphVideo", "Poll", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Image;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$OpenGraph;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$OpenGraphVideo;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Poll;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Unknown;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Video;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafePostThumbnailModel implements a {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0006HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0004HÆ\u0003J/\u0010\u0013\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Image;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "imageThumbnailUrls", "", "", "count", "", "representationImageUrl", "<init>", "(Ljava/util/List;ILjava/lang/String;)V", "getImageThumbnailUrls", "()Ljava/util/List;", "getCount", "()I", "getRepresentationImageUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Image extends OcafePostThumbnailModel {
        public static final int $stable = 8;
        private final int count;
        private final List imageThumbnailUrls;
        private final String representationImageUrl;

        public Image(List list0, int v, String s) {
            A.checkNotNullParameter(list0, "imageThumbnailUrls");
            super(null);
            this.imageThumbnailUrls = list0;
            this.count = v;
            this.representationImageUrl = s;
        }

        public final List component1() {
            return this.imageThumbnailUrls;
        }

        public final int component2() {
            return this.count;
        }

        public final String component3() {
            return this.representationImageUrl;
        }

        public final Image copy(List list0, int v, String s) {
            A.checkNotNullParameter(list0, "imageThumbnailUrls");
            return new Image(list0, v, s);
        }

        public static Image copy$default(Image ocafePostThumbnailModel$Image0, List list0, int v, String s, int v1, Object object0) {
            if((v1 & 1) != 0) {
                list0 = ocafePostThumbnailModel$Image0.imageThumbnailUrls;
            }
            if((v1 & 2) != 0) {
                v = ocafePostThumbnailModel$Image0.count;
            }
            if((v1 & 4) != 0) {
                s = ocafePostThumbnailModel$Image0.representationImageUrl;
            }
            return ocafePostThumbnailModel$Image0.copy(list0, v, s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Image)) {
                return false;
            }
            if(!A.areEqual(this.imageThumbnailUrls, ((Image)object0).imageThumbnailUrls)) {
                return false;
            }
            return this.count == ((Image)object0).count ? A.areEqual(this.representationImageUrl, ((Image)object0).representationImageUrl) : false;
        }

        public final int getCount() {
            return this.count;
        }

        public final List getImageThumbnailUrls() {
            return this.imageThumbnailUrls;
        }

        public final String getRepresentationImageUrl() {
            return this.representationImageUrl;
        }

        @Override
        public int hashCode() {
            int v = j0.c(this.count, this.imageThumbnailUrls.hashCode() * 0x1F, 0x1F);
            return this.representationImageUrl == null ? v : v + this.representationImageUrl.hashCode();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Image(imageThumbnailUrls=");
            stringBuilder0.append(this.imageThumbnailUrls);
            stringBuilder0.append(", count=");
            stringBuilder0.append(this.count);
            stringBuilder0.append(", representationImageUrl=");
            return j0.r(stringBuilder0, this.representationImageUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J;\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000BR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000B¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$OpenGraph;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "title", "", "description", "image", "url", "sourceUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getImage", "getUrl", "getSourceUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class OpenGraph extends OcafePostThumbnailModel {
        public static final int $stable;
        private final String description;
        private final String image;
        private final String sourceUrl;
        private final String title;
        private final String url;

        public OpenGraph(String s, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "image");
            A.checkNotNullParameter(s3, "url");
            A.checkNotNullParameter(s4, "sourceUrl");
            super(null);
            this.title = s;
            this.description = s1;
            this.image = s2;
            this.url = s3;
            this.sourceUrl = s4;
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.description;
        }

        public final String component3() {
            return this.image;
        }

        public final String component4() {
            return this.url;
        }

        public final String component5() {
            return this.sourceUrl;
        }

        public final OpenGraph copy(String s, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "image");
            A.checkNotNullParameter(s3, "url");
            A.checkNotNullParameter(s4, "sourceUrl");
            return new OpenGraph(s, s1, s2, s3, s4);
        }

        public static OpenGraph copy$default(OpenGraph ocafePostThumbnailModel$OpenGraph0, String s, String s1, String s2, String s3, String s4, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafePostThumbnailModel$OpenGraph0.title;
            }
            if((v & 2) != 0) {
                s1 = ocafePostThumbnailModel$OpenGraph0.description;
            }
            if((v & 4) != 0) {
                s2 = ocafePostThumbnailModel$OpenGraph0.image;
            }
            if((v & 8) != 0) {
                s3 = ocafePostThumbnailModel$OpenGraph0.url;
            }
            if((v & 16) != 0) {
                s4 = ocafePostThumbnailModel$OpenGraph0.sourceUrl;
            }
            return ocafePostThumbnailModel$OpenGraph0.copy(s, s1, s2, s3, s4);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof OpenGraph)) {
                return false;
            }
            if(!A.areEqual(this.title, ((OpenGraph)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.description, ((OpenGraph)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.image, ((OpenGraph)object0).image)) {
                return false;
            }
            return A.areEqual(this.url, ((OpenGraph)object0).url) ? A.areEqual(this.sourceUrl, ((OpenGraph)object0).sourceUrl) : false;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getSourceUrl() {
            return this.sourceUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return this.sourceUrl.hashCode() + j0.e(j0.e(j0.e(this.title.hashCode() * 0x1F, 0x1F, this.description), 0x1F, this.image), 0x1F, this.url);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OpenGraph(title=", this.title, ", description=", this.description, ", image=");
            z.z(stringBuilder0, this.image, ", url=", this.url, ", sourceUrl=");
            return j0.r(stringBuilder0, this.sourceUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$OpenGraphVideo;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "videoThumbnailUrl", "", "<init>", "(Ljava/lang/String;)V", "getVideoThumbnailUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class OpenGraphVideo extends OcafePostThumbnailModel {
        public static final int $stable;
        private final String videoThumbnailUrl;

        public OpenGraphVideo(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            super(null);
            this.videoThumbnailUrl = s;
        }

        public final String component1() {
            return this.videoThumbnailUrl;
        }

        public final OpenGraphVideo copy(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            return new OpenGraphVideo(s);
        }

        public static OpenGraphVideo copy$default(OpenGraphVideo ocafePostThumbnailModel$OpenGraphVideo0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafePostThumbnailModel$OpenGraphVideo0.videoThumbnailUrl;
            }
            return ocafePostThumbnailModel$OpenGraphVideo0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof OpenGraphVideo ? A.areEqual(this.videoThumbnailUrl, ((OpenGraphVideo)object0).videoThumbnailUrl) : false;
        }

        public final String getVideoThumbnailUrl() {
            return this.videoThumbnailUrl;
        }

        @Override
        public int hashCode() {
            return this.videoThumbnailUrl.hashCode();
        }

        @Override
        public String toString() {
            return "OpenGraphVideo(videoThumbnailUrl=" + this.videoThumbnailUrl + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Poll;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "title", "", "startDate", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getStartDate", "getEndDate", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Poll extends OcafePostThumbnailModel {
        public static final int $stable;
        private final String endDate;
        private final String startDate;
        private final String title;

        public Poll(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "startDate");
            A.checkNotNullParameter(s2, "endDate");
            super(null);
            this.title = s;
            this.startDate = s1;
            this.endDate = s2;
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.startDate;
        }

        public final String component3() {
            return this.endDate;
        }

        public final Poll copy(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "startDate");
            A.checkNotNullParameter(s2, "endDate");
            return new Poll(s, s1, s2);
        }

        public static Poll copy$default(Poll ocafePostThumbnailModel$Poll0, String s, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafePostThumbnailModel$Poll0.title;
            }
            if((v & 2) != 0) {
                s1 = ocafePostThumbnailModel$Poll0.startDate;
            }
            if((v & 4) != 0) {
                s2 = ocafePostThumbnailModel$Poll0.endDate;
            }
            return ocafePostThumbnailModel$Poll0.copy(s, s1, s2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Poll)) {
                return false;
            }
            if(!A.areEqual(this.title, ((Poll)object0).title)) {
                return false;
            }
            return A.areEqual(this.startDate, ((Poll)object0).startDate) ? A.areEqual(this.endDate, ((Poll)object0).endDate) : false;
        }

        public final String getEndDate() {
            return this.endDate;
        }

        public final String getStartDate() {
            return this.startDate;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.endDate.hashCode() + j0.e(this.title.hashCode() * 0x1F, 0x1F, this.startDate);
        }

        @Override
        public String toString() {
            return j0.r(androidx.compose.ui.contentcapture.a.w("Poll(title=", this.title, ", startDate=", this.startDate, ", endDate="), this.endDate, ")");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Unknown;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Unknown extends OcafePostThumbnailModel {
        public static final int $stable;
        public static final Unknown INSTANCE;

        static {
            Unknown.INSTANCE = new Unknown();
        }

        private Unknown() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Unknown;
        }

        @Override
        public int hashCode() {
            return 0xE73CCAFB;
        }

        @Override
        public String toString() {
            return "Unknown";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Video;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "videoThumbnailUrl", "", "<init>", "(Ljava/lang/String;)V", "getVideoThumbnailUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Video extends OcafePostThumbnailModel {
        public static final int $stable;
        private final String videoThumbnailUrl;

        public Video(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            super(null);
            this.videoThumbnailUrl = s;
        }

        public final String component1() {
            return this.videoThumbnailUrl;
        }

        public final Video copy(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            return new Video(s);
        }

        public static Video copy$default(Video ocafePostThumbnailModel$Video0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafePostThumbnailModel$Video0.videoThumbnailUrl;
            }
            return ocafePostThumbnailModel$Video0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Video ? A.areEqual(this.videoThumbnailUrl, ((Video)object0).videoThumbnailUrl) : false;
        }

        public final String getVideoThumbnailUrl() {
            return this.videoThumbnailUrl;
        }

        @Override
        public int hashCode() {
            return this.videoThumbnailUrl.hashCode();
        }

        @Override
        public String toString() {
            return "Video(videoThumbnailUrl=" + this.videoThumbnailUrl + ")";
        }
    }

    public static final int $stable;

    private OcafePostThumbnailModel() {
        super();
    }

    public OcafePostThumbnailModel(s s0) {
        this();
    }
}

