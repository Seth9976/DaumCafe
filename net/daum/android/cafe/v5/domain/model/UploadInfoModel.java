package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000E\u000F\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001A\u00020\u0005X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001A\u00020\u0005X¦\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "", "<init>", "()V", "filePath", "", "getFilePath", "()Ljava/lang/String;", "uploadTypeString", "getUploadTypeString", "itemIndex", "", "getItemIndex", "()I", "File", "Image", "Video", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel$File;", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel$Image;", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel$Video;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class UploadInfoModel {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000F\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\r\u001A\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\n¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel$File;", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "filePath", "", "itemIndex", "", "<init>", "(Ljava/lang/String;I)V", "getFilePath", "()Ljava/lang/String;", "getItemIndex", "()I", "uploadTypeString", "getUploadTypeString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class File extends UploadInfoModel implements a {
        public static final int $stable;
        private final String filePath;
        private final int itemIndex;
        private final String uploadTypeString;

        public File(String s, int v) {
            A.checkNotNullParameter(s, "filePath");
            super(null);
            this.filePath = s;
            this.itemIndex = v;
            this.uploadTypeString = "file";
        }

        public File(String s, int v, int v1, s s1) {
            if((v1 & 2) != 0) {
                v = 0;
            }
            this(s, v);
        }

        public final String component1() {
            return this.filePath;
        }

        public final int component2() {
            return this.itemIndex;
        }

        public final File copy(String s, int v) {
            A.checkNotNullParameter(s, "filePath");
            return new File(s, v);
        }

        public static File copy$default(File uploadInfoModel$File0, String s, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = uploadInfoModel$File0.filePath;
            }
            if((v1 & 2) != 0) {
                v = uploadInfoModel$File0.itemIndex;
            }
            return uploadInfoModel$File0.copy(s, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof File)) {
                return false;
            }
            return A.areEqual(this.filePath, ((File)object0).filePath) ? this.itemIndex == ((File)object0).itemIndex : false;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public String getFilePath() {
            return this.filePath;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public int getItemIndex() {
            return this.itemIndex;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public String getUploadTypeString() {
            return this.uploadTypeString;
        }

        @Override
        public int hashCode() {
            return this.itemIndex + this.filePath.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "File(filePath=" + this.filePath + ", itemIndex=" + this.itemIndex + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000F\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\r\u001A\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\n¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel$Image;", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "filePath", "", "itemIndex", "", "<init>", "(Ljava/lang/String;I)V", "getFilePath", "()Ljava/lang/String;", "getItemIndex", "()I", "uploadTypeString", "getUploadTypeString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Image extends UploadInfoModel implements a {
        public static final int $stable;
        private final String filePath;
        private final int itemIndex;
        private final String uploadTypeString;

        public Image(String s, int v) {
            A.checkNotNullParameter(s, "filePath");
            super(null);
            this.filePath = s;
            this.itemIndex = v;
            this.uploadTypeString = "image";
        }

        public Image(String s, int v, int v1, s s1) {
            if((v1 & 2) != 0) {
                v = 0;
            }
            this(s, v);
        }

        public final String component1() {
            return this.filePath;
        }

        public final int component2() {
            return this.itemIndex;
        }

        public final Image copy(String s, int v) {
            A.checkNotNullParameter(s, "filePath");
            return new Image(s, v);
        }

        public static Image copy$default(Image uploadInfoModel$Image0, String s, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = uploadInfoModel$Image0.filePath;
            }
            if((v1 & 2) != 0) {
                v = uploadInfoModel$Image0.itemIndex;
            }
            return uploadInfoModel$Image0.copy(s, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Image)) {
                return false;
            }
            return A.areEqual(this.filePath, ((Image)object0).filePath) ? this.itemIndex == ((Image)object0).itemIndex : false;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public String getFilePath() {
            return this.filePath;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public int getItemIndex() {
            return this.itemIndex;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public String getUploadTypeString() {
            return this.uploadTypeString;
        }

        @Override
        public int hashCode() {
            return this.itemIndex + this.filePath.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "Image(filePath=" + this.filePath + ", itemIndex=" + this.itemIndex + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000F\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\r\u001A\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\n¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel$Video;", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "filePath", "", "itemIndex", "", "<init>", "(Ljava/lang/String;I)V", "getFilePath", "()Ljava/lang/String;", "getItemIndex", "()I", "uploadTypeString", "getUploadTypeString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Video extends UploadInfoModel implements a {
        public static final int $stable;
        private final String filePath;
        private final int itemIndex;
        private final String uploadTypeString;

        public Video(String s, int v) {
            A.checkNotNullParameter(s, "filePath");
            super(null);
            this.filePath = s;
            this.itemIndex = v;
            this.uploadTypeString = "video";
        }

        public Video(String s, int v, int v1, s s1) {
            if((v1 & 2) != 0) {
                v = 0;
            }
            this(s, v);
        }

        public final String component1() {
            return this.filePath;
        }

        public final int component2() {
            return this.itemIndex;
        }

        public final Video copy(String s, int v) {
            A.checkNotNullParameter(s, "filePath");
            return new Video(s, v);
        }

        public static Video copy$default(Video uploadInfoModel$Video0, String s, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = uploadInfoModel$Video0.filePath;
            }
            if((v1 & 2) != 0) {
                v = uploadInfoModel$Video0.itemIndex;
            }
            return uploadInfoModel$Video0.copy(s, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Video)) {
                return false;
            }
            return A.areEqual(this.filePath, ((Video)object0).filePath) ? this.itemIndex == ((Video)object0).itemIndex : false;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public String getFilePath() {
            return this.filePath;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public int getItemIndex() {
            return this.itemIndex;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.UploadInfoModel
        public String getUploadTypeString() {
            return this.uploadTypeString;
        }

        @Override
        public int hashCode() {
            return this.itemIndex + this.filePath.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "Video(filePath=" + this.filePath + ", itemIndex=" + this.itemIndex + ")";
        }
    }

    public static final int $stable;
    private final int itemIndex;

    private UploadInfoModel() {
        super();
    }

    public UploadInfoModel(s s0) {
        this();
    }

    public abstract String getFilePath();

    public int getItemIndex() {
        return this.itemIndex;
    }

    public abstract String getUploadTypeString();
}

