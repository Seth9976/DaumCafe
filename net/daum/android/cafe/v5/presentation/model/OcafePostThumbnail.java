package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Image;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.OpenGraph;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.OpenGraphVideo;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Poll;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Unknown;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Video;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \b2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\t\n\u000B\f¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "", "<init>", "()V", "Media", "Poll", "OpenGraph", "Unknown", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Media;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$OpenGraph;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Poll;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Unknown;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafePostThumbnail {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J&\u0010\u0006\u001A\u0004\u0018\u00010\u00032\b\u0010\b\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "<init>", "()V", "from", "model", "image", "", "imageCount", "", "isVideo", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OcafePostThumbnailModel)a0));
        }

        public final OcafePostThumbnail from(String s, int v, boolean z) {
            return s != null && s.length() != 0 ? new Media(f0.listOf(new OcafeImage(s)), v, z) : null;
        }

        public OcafePostThumbnail from(OcafePostThumbnailModel ocafePostThumbnailModel0) {
            A.checkNotNullParameter(ocafePostThumbnailModel0, "model");
            if(ocafePostThumbnailModel0 instanceof Image) {
                List list0 = f0.createListBuilder();
                String s = ((Image)ocafePostThumbnailModel0).getRepresentationImageUrl();
                if(s != null && s.length() > 0) {
                    list0.add(new OcafeImage(((Image)ocafePostThumbnailModel0).getRepresentationImageUrl()));
                    return new Media(f0.build(list0), ((Image)ocafePostThumbnailModel0).getCount(), false, 4, null);
                }
                Iterable iterable0 = ((Image)ocafePostThumbnailModel0).getImageThumbnailUrls();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(new OcafeImage(((String)object0)));
                }
                list0.addAll(arrayList0);
                return new Media(f0.build(list0), ((Image)ocafePostThumbnailModel0).getCount(), false, 4, null);
            }
            if(ocafePostThumbnailModel0 instanceof Video) {
                return new Media(f0.listOf(new OcafeImage(((Video)ocafePostThumbnailModel0).getVideoThumbnailUrl())), 0, true, 2, null);
            }
            if(ocafePostThumbnailModel0 instanceof OpenGraph) {
                return new net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph(new OcafeImage(((OpenGraph)ocafePostThumbnailModel0).getImage()), ((OpenGraph)ocafePostThumbnailModel0).getTitle(), ((OpenGraph)ocafePostThumbnailModel0).getUrl());
            }
            if(ocafePostThumbnailModel0 instanceof OpenGraphVideo) {
                return new Media(f0.listOf(new OcafeImage(((OpenGraphVideo)ocafePostThumbnailModel0).getVideoThumbnailUrl())), 0, true, 2, null);
            }
            if(ocafePostThumbnailModel0 instanceof Poll) {
                return new net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll(((Poll)ocafePostThumbnailModel0).getTitle(), ((Poll)ocafePostThumbnailModel0).getStartDate(), ((Poll)ocafePostThumbnailModel0).getEndDate());
            }
            if(!A.areEqual(ocafePostThumbnailModel0, Unknown.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown.INSTANCE;
        }

        public static OcafePostThumbnail from$default(Companion ocafePostThumbnail$Companion0, String s, int v, boolean z, int v1, Object object0) {
            if((v1 & 2) != 0) {
                v = 1;
            }
            if((v1 & 4) != 0) {
                z = false;
            }
            return ocafePostThumbnail$Companion0.from(s, v, z);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001A\u00020\bHÆ\u0003J-\u0010\u0013\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001A\u00020\b2\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u000F¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Media;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "images", "", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "count", "", "isVideo", "", "<init>", "(Ljava/util/List;IZ)V", "getImages", "()Ljava/util/List;", "getCount", "()I", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Media extends OcafePostThumbnail {
        public static final int $stable = 8;
        private final int count;
        private final List images;
        private final boolean isVideo;

        public Media(List list0, int v, boolean z) {
            A.checkNotNullParameter(list0, "images");
            super(null);
            this.images = list0;
            this.count = v;
            this.isVideo = z;
        }

        public Media(List list0, int v, boolean z, int v1, s s0) {
            if((v1 & 2) != 0) {
                v = 1;
            }
            if((v1 & 4) != 0) {
                z = false;
            }
            this(list0, v, z);
        }

        public final List component1() {
            return this.images;
        }

        public final int component2() {
            return this.count;
        }

        public final boolean component3() {
            return this.isVideo;
        }

        public final Media copy(List list0, int v, boolean z) {
            A.checkNotNullParameter(list0, "images");
            return new Media(list0, v, z);
        }

        public static Media copy$default(Media ocafePostThumbnail$Media0, List list0, int v, boolean z, int v1, Object object0) {
            if((v1 & 1) != 0) {
                list0 = ocafePostThumbnail$Media0.images;
            }
            if((v1 & 2) != 0) {
                v = ocafePostThumbnail$Media0.count;
            }
            if((v1 & 4) != 0) {
                z = ocafePostThumbnail$Media0.isVideo;
            }
            return ocafePostThumbnail$Media0.copy(list0, v, z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Media)) {
                return false;
            }
            if(!A.areEqual(this.images, ((Media)object0).images)) {
                return false;
            }
            return this.count == ((Media)object0).count ? this.isVideo == ((Media)object0).isVideo : false;
        }

        public final int getCount() {
            return this.count;
        }

        public final List getImages() {
            return this.images;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isVideo) + j0.c(this.count, this.images.hashCode() * 0x1F, 0x1F);
        }

        public final boolean isVideo() {
            return this.isVideo;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Media(images=");
            stringBuilder0.append(this.images);
            stringBuilder0.append(", count=");
            stringBuilder0.append(this.count);
            stringBuilder0.append(", isVideo=");
            return z.l(stringBuilder0, this.isVideo, ")");
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$OpenGraph;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "title", "", "url", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTitle", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph extends OcafePostThumbnail {
        public static final int $stable = 8;
        private final OcafeImage image;
        private final String title;
        private final String url;

        public net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph(OcafeImage ocafeImage0, String s, String s1) {
            A.checkNotNullParameter(ocafeImage0, "image");
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "url");
            super(null);
            this.image = ocafeImage0;
            this.title = s;
            this.url = s1;
        }

        public final OcafeImage component1() {
            return this.image;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.url;
        }

        public final net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph copy(OcafeImage ocafeImage0, String s, String s1) {
            A.checkNotNullParameter(ocafeImage0, "image");
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "url");
            return new net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph(ocafeImage0, s, s1);
        }

        public static net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph copy$default(net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph ocafePostThumbnail$OpenGraph0, OcafeImage ocafeImage0, String s, String s1, int v, Object object0) {
            if((v & 1) != 0) {
                ocafeImage0 = ocafePostThumbnail$OpenGraph0.image;
            }
            if((v & 2) != 0) {
                s = ocafePostThumbnail$OpenGraph0.title;
            }
            if((v & 4) != 0) {
                s1 = ocafePostThumbnail$OpenGraph0.url;
            }
            return ocafePostThumbnail$OpenGraph0.copy(ocafeImage0, s, s1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph)) {
                return false;
            }
            if(!A.areEqual(this.image, ((net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph)object0).image)) {
                return false;
            }
            return A.areEqual(this.title, ((net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph)object0).title) ? A.areEqual(this.url, ((net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph)object0).url) : false;
        }

        public final OcafeImage getImage() {
            return this.image;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return this.url.hashCode() + j0.e(this.image.hashCode() * 0x1F, 0x1F, this.title);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("OpenGraph(image=");
            stringBuilder0.append(this.image);
            stringBuilder0.append(", title=");
            stringBuilder0.append(this.title);
            stringBuilder0.append(", url=");
            return j0.r(stringBuilder0, this.url, ")");
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Poll;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "title", "", "startDate", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getStartDate", "getEndDate", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll extends OcafePostThumbnail {
        public static final int $stable;
        private final String endDate;
        private final String startDate;
        private final String title;

        public net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll(String s, String s1, String s2) {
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

        public final net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll copy(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "startDate");
            A.checkNotNullParameter(s2, "endDate");
            return new net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll(s, s1, s2);
        }

        public static net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll copy$default(net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll ocafePostThumbnail$Poll0, String s, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafePostThumbnail$Poll0.title;
            }
            if((v & 2) != 0) {
                s1 = ocafePostThumbnail$Poll0.startDate;
            }
            if((v & 4) != 0) {
                s2 = ocafePostThumbnail$Poll0.endDate;
            }
            return ocafePostThumbnail$Poll0.copy(s, s1, s2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll)) {
                return false;
            }
            if(!A.areEqual(this.title, ((net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll)object0).title)) {
                return false;
            }
            return A.areEqual(this.startDate, ((net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll)object0).startDate) ? A.areEqual(this.endDate, ((net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll)object0).endDate) : false;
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

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail$Unknown;", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown extends OcafePostThumbnail {
        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown INSTANCE;

        static {
            net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown.INSTANCE = new net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown();
        }

        private net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown;
        }

        @Override
        public int hashCode() {
            return 0xC6C8DF0;
        }

        @Override
        public String toString() {
            return "Unknown";
        }
    }

    public static final int $stable;
    public static final Companion Companion;

    static {
        OcafePostThumbnail.Companion = new Companion(null);
    }

    private OcafePostThumbnail() {
        super();
    }

    public OcafePostThumbnail(s s0) {
        this();
    }
}

