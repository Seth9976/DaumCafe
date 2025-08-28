package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0002\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "Content", "Unknown", "Image", "BackgroundColor", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Content;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Unknown;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface HomeTopItemModel extends HomeItemModel {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001B\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000B\u0010\n\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$BackgroundColor;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "dark", "", "light", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDark", "()Ljava/lang/String;", "getLight", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class BackgroundColor implements a {
        public static final int $stable;
        private final String dark;
        private final String light;

        public BackgroundColor(String s, String s1) {
            super();
            this.dark = s;
            this.light = s1;
        }

        public final String component1() {
            return this.dark;
        }

        public final String component2() {
            return this.light;
        }

        public final BackgroundColor copy(String s, String s1) {
            return new BackgroundColor(s, s1);
        }

        public static BackgroundColor copy$default(BackgroundColor homeTopItemModel$BackgroundColor0, String s, String s1, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeTopItemModel$BackgroundColor0.dark;
            }
            if((v & 2) != 0) {
                s1 = homeTopItemModel$BackgroundColor0.light;
            }
            return homeTopItemModel$BackgroundColor0.copy(s, s1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof BackgroundColor)) {
                return false;
            }
            return A.areEqual(this.dark, ((BackgroundColor)object0).dark) ? A.areEqual(this.light, ((BackgroundColor)object0).light) : false;
        }

        public final String getDark() {
            return this.dark;
        }

        public final String getLight() {
            return this.light;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.dark == null ? 0 : this.dark.hashCode();
            String s = this.light;
            if(s != null) {
                v = s.hashCode();
            }
            return v1 * 0x1F + v;
        }

        @Override
        public String toString() {
            return "BackgroundColor(dark=" + this.dark + ", light=" + this.light + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Content;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel;", "image", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Image;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Image;)V", "getImage", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Image;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Content implements HomeTopItemModel {
        public static final int $stable;
        private final Image image;

        public Content(Image homeTopItemModel$Image0) {
            A.checkNotNullParameter(homeTopItemModel$Image0, "image");
            super();
            this.image = homeTopItemModel$Image0;
        }

        public final Image component1() {
            return this.image;
        }

        public final Content copy(Image homeTopItemModel$Image0) {
            A.checkNotNullParameter(homeTopItemModel$Image0, "image");
            return new Content(homeTopItemModel$Image0);
        }

        public static Content copy$default(Content homeTopItemModel$Content0, Image homeTopItemModel$Image0, int v, Object object0) {
            if((v & 1) != 0) {
                homeTopItemModel$Image0 = homeTopItemModel$Content0.image;
            }
            return homeTopItemModel$Content0.copy(homeTopItemModel$Image0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Content ? A.areEqual(this.image, ((Content)object0).image) : false;
        }

        public final Image getImage() {
            return this.image;
        }

        @Override
        public int hashCode() {
            return this.image.hashCode();
        }

        @Override
        public String toString() {
            return "Content(image=" + this.image + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020 HÖ\u0001J\t\u0010!\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Image;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "fileType", "", "fileUrl", "mode", "bgColor", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$BackgroundColor;", "text", "bgAnimationUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$BackgroundColor;Ljava/lang/String;Ljava/lang/String;)V", "getFileType", "()Ljava/lang/String;", "getFileUrl", "getMode", "getBgColor", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$BackgroundColor;", "getText", "getBgAnimationUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Image implements a {
        public static final int $stable;
        private final String bgAnimationUrl;
        private final BackgroundColor bgColor;
        private final String fileType;
        private final String fileUrl;
        private final String mode;
        private final String text;

        public Image(String s, String s1, String s2, BackgroundColor homeTopItemModel$BackgroundColor0, String s3, String s4) {
            A.checkNotNullParameter(s, "fileType");
            A.checkNotNullParameter(s1, "fileUrl");
            A.checkNotNullParameter(s2, "mode");
            A.checkNotNullParameter(homeTopItemModel$BackgroundColor0, "bgColor");
            A.checkNotNullParameter(s3, "text");
            super();
            this.fileType = s;
            this.fileUrl = s1;
            this.mode = s2;
            this.bgColor = homeTopItemModel$BackgroundColor0;
            this.text = s3;
            this.bgAnimationUrl = s4;
        }

        public final String component1() {
            return this.fileType;
        }

        public final String component2() {
            return this.fileUrl;
        }

        public final String component3() {
            return this.mode;
        }

        public final BackgroundColor component4() {
            return this.bgColor;
        }

        public final String component5() {
            return this.text;
        }

        public final String component6() {
            return this.bgAnimationUrl;
        }

        public final Image copy(String s, String s1, String s2, BackgroundColor homeTopItemModel$BackgroundColor0, String s3, String s4) {
            A.checkNotNullParameter(s, "fileType");
            A.checkNotNullParameter(s1, "fileUrl");
            A.checkNotNullParameter(s2, "mode");
            A.checkNotNullParameter(homeTopItemModel$BackgroundColor0, "bgColor");
            A.checkNotNullParameter(s3, "text");
            return new Image(s, s1, s2, homeTopItemModel$BackgroundColor0, s3, s4);
        }

        public static Image copy$default(Image homeTopItemModel$Image0, String s, String s1, String s2, BackgroundColor homeTopItemModel$BackgroundColor0, String s3, String s4, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeTopItemModel$Image0.fileType;
            }
            if((v & 2) != 0) {
                s1 = homeTopItemModel$Image0.fileUrl;
            }
            if((v & 4) != 0) {
                s2 = homeTopItemModel$Image0.mode;
            }
            if((v & 8) != 0) {
                homeTopItemModel$BackgroundColor0 = homeTopItemModel$Image0.bgColor;
            }
            if((v & 16) != 0) {
                s3 = homeTopItemModel$Image0.text;
            }
            if((v & 0x20) != 0) {
                s4 = homeTopItemModel$Image0.bgAnimationUrl;
            }
            return homeTopItemModel$Image0.copy(s, s1, s2, homeTopItemModel$BackgroundColor0, s3, s4);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Image)) {
                return false;
            }
            if(!A.areEqual(this.fileType, ((Image)object0).fileType)) {
                return false;
            }
            if(!A.areEqual(this.fileUrl, ((Image)object0).fileUrl)) {
                return false;
            }
            if(!A.areEqual(this.mode, ((Image)object0).mode)) {
                return false;
            }
            if(!A.areEqual(this.bgColor, ((Image)object0).bgColor)) {
                return false;
            }
            return A.areEqual(this.text, ((Image)object0).text) ? A.areEqual(this.bgAnimationUrl, ((Image)object0).bgAnimationUrl) : false;
        }

        public final String getBgAnimationUrl() {
            return this.bgAnimationUrl;
        }

        public final BackgroundColor getBgColor() {
            return this.bgColor;
        }

        public final String getFileType() {
            return this.fileType;
        }

        public final String getFileUrl() {
            return this.fileUrl;
        }

        public final String getMode() {
            return this.mode;
        }

        public final String getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            int v = j0.e((this.bgColor.hashCode() + j0.e(j0.e(this.fileType.hashCode() * 0x1F, 0x1F, this.fileUrl), 0x1F, this.mode)) * 0x1F, 0x1F, this.text);
            return this.bgAnimationUrl == null ? v : v + this.bgAnimationUrl.hashCode();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("Image(fileType=", this.fileType, ", fileUrl=", this.fileUrl, ", mode=");
            stringBuilder0.append(this.mode);
            stringBuilder0.append(", bgColor=");
            stringBuilder0.append(this.bgColor);
            stringBuilder0.append(", text=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.text, ", bgAnimationUrl=", this.bgAnimationUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Unknown;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Unknown implements HomeTopItemModel {
        public static final int $stable;
        public static final Unknown INSTANCE;

        static {
            Unknown.INSTANCE = new Unknown();
        }

        private Unknown() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Unknown;
        }

        @Override
        public int hashCode() {
            return 0xE896C661;
        }

        @Override
        public String toString() {
            return "Unknown";
        }
    }

}

