package net.daum.android.cafe.v5.domain.model;

import B.e;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import net.daum.android.cafe.model.uploader.MovieInfoRequestResult;
import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000B\f\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel;", "", "uploadItemIndex", "", "<init>", "(I)V", "getUploadItemIndex", "()I", "Progress", "Success", "Error", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Error;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Progress;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CafeUploadStatusModel {
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\n\u0010\u0007\u001A\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J\r\u0010\u0013\u001A\u0006\u0012\u0002\b\u00030\bHÆ\u0003J+\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\f\b\u0002\u0010\u0007\u001A\u0006\u0012\u0002\b\u00030\bHÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0004HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0015\u0010\u0007\u001A\u0006\u0012\u0002\b\u00030\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Error;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "uploadItemIndex", "", "uploadModel", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "result", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "<init>", "(ILnet/daum/android/cafe/v5/domain/model/UploadInfoModel;Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;)V", "getUploadItemIndex", "()I", "getUploadModel", "()Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "getResult", "()Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Error extends CafeUploadStatusModel implements a {
        public static final int $stable = 8;
        private final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error result;
        private final int uploadItemIndex;
        private final UploadInfoModel uploadModel;

        public Error(int v, UploadInfoModel uploadInfoModel0, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error cafeAsyncState$Error0) {
            A.checkNotNullParameter(uploadInfoModel0, "uploadModel");
            A.checkNotNullParameter(cafeAsyncState$Error0, "result");
            super(v, null);
            this.uploadItemIndex = v;
            this.uploadModel = uploadInfoModel0;
            this.result = cafeAsyncState$Error0;
        }

        public Error(int v, UploadInfoModel uploadInfoModel0, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error cafeAsyncState$Error0, int v1, s s0) {
            if((v1 & 1) != 0) {
                v = 0;
            }
            this(v, uploadInfoModel0, cafeAsyncState$Error0);
        }

        public final int component1() {
            return this.uploadItemIndex;
        }

        public final UploadInfoModel component2() {
            return this.uploadModel;
        }

        public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error component3() {
            return this.result;
        }

        public final Error copy(int v, UploadInfoModel uploadInfoModel0, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error cafeAsyncState$Error0) {
            A.checkNotNullParameter(uploadInfoModel0, "uploadModel");
            A.checkNotNullParameter(cafeAsyncState$Error0, "result");
            return new Error(v, uploadInfoModel0, cafeAsyncState$Error0);
        }

        public static Error copy$default(Error cafeUploadStatusModel$Error0, int v, UploadInfoModel uploadInfoModel0, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error cafeAsyncState$Error0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = cafeUploadStatusModel$Error0.uploadItemIndex;
            }
            if((v1 & 2) != 0) {
                uploadInfoModel0 = cafeUploadStatusModel$Error0.uploadModel;
            }
            if((v1 & 4) != 0) {
                cafeAsyncState$Error0 = cafeUploadStatusModel$Error0.result;
            }
            return cafeUploadStatusModel$Error0.copy(v, uploadInfoModel0, cafeAsyncState$Error0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Error)) {
                return false;
            }
            if(this.uploadItemIndex != ((Error)object0).uploadItemIndex) {
                return false;
            }
            return A.areEqual(this.uploadModel, ((Error)object0).uploadModel) ? A.areEqual(this.result, ((Error)object0).result) : false;
        }

        public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error getResult() {
            return this.result;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeUploadStatusModel
        public int getUploadItemIndex() {
            return this.uploadItemIndex;
        }

        public final UploadInfoModel getUploadModel() {
            return this.uploadModel;
        }

        @Override
        public int hashCode() {
            return this.result.hashCode() + (this.uploadModel.hashCode() + this.uploadItemIndex * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            return "Error(uploadItemIndex=" + this.uploadItemIndex + ", uploadModel=" + this.uploadModel + ", result=" + this.result + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001A\u00020\u000EJ\t\u0010\u000F\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0004HÆ\u0003J\u001D\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u001A\u0010\u0005\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\t\"\u0004\b\u000B\u0010\f¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Progress;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "uploadItemIndex", "", "percentage", "<init>", "(II)V", "getUploadItemIndex", "()I", "getPercentage", "setPercentage", "(I)V", "setCompleted", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Progress extends CafeUploadStatusModel implements a {
        public static final int $stable = 8;
        private int percentage;
        private final int uploadItemIndex;

        public Progress(int v, int v1) {
            super(v, null);
            this.uploadItemIndex = v;
            this.percentage = v1;
        }

        public Progress(int v, int v1, int v2, s s0) {
            if((v2 & 1) != 0) {
                v = 0;
            }
            this(v, v1);
        }

        public final int component1() {
            return this.uploadItemIndex;
        }

        public final int component2() {
            return this.percentage;
        }

        public final Progress copy(int v, int v1) {
            return new Progress(v, v1);
        }

        public static Progress copy$default(Progress cafeUploadStatusModel$Progress0, int v, int v1, int v2, Object object0) {
            if((v2 & 1) != 0) {
                v = cafeUploadStatusModel$Progress0.uploadItemIndex;
            }
            if((v2 & 2) != 0) {
                v1 = cafeUploadStatusModel$Progress0.percentage;
            }
            return cafeUploadStatusModel$Progress0.copy(v, v1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Progress)) {
                return false;
            }
            return this.uploadItemIndex == ((Progress)object0).uploadItemIndex ? this.percentage == ((Progress)object0).percentage : false;
        }

        public final int getPercentage() {
            return this.percentage;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeUploadStatusModel
        public int getUploadItemIndex() {
            return this.uploadItemIndex;
        }

        @Override
        public int hashCode() {
            return this.percentage + this.uploadItemIndex * 0x1F;
        }

        public final void setCompleted() {
            this.percentage = 100;
        }

        public final void setPercentage(int v) {
            this.percentage = v;
        }

        @Override
        public String toString() {
            return "Progress(uploadItemIndex=" + this.uploadItemIndex + ", percentage=" + this.percentage + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\r\u000E\u000FB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "uploadItemIndex", "", "src", "", "<init>", "(ILjava/lang/String;)V", "getUploadItemIndex", "()I", "getSrc", "()Ljava/lang/String;", "File", "Image", "Video", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success$File;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success$Image;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success$Video;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static abstract class Success extends CafeUploadStatusModel implements a {
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success$File;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success;", "uploadItemIndex", "", "result", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "<init>", "(ILnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;)V", "getUploadItemIndex", "()I", "getResult", "()Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class File extends Success {
            public static final int $stable = 8;
            private final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success result;
            private final int uploadItemIndex;

            public File(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0) {
                A.checkNotNullParameter(cafeAsyncState$Success0, "result");
                super(v, N.replace$default(((Tenth2UploadResultDTO)cafeAsyncState$Success0.getData()).getHttps().getDownload(), "?download", "", false, 4, null), null);
                this.uploadItemIndex = v;
                this.result = cafeAsyncState$Success0;
            }

            public File(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0, int v1, s s0) {
                if((v1 & 1) != 0) {
                    v = 0;
                }
                this(v, cafeAsyncState$Success0);
            }

            public final int component1() {
                return this.uploadItemIndex;
            }

            public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success component2() {
                return this.result;
            }

            public final File copy(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0) {
                A.checkNotNullParameter(cafeAsyncState$Success0, "result");
                return new File(v, cafeAsyncState$Success0);
            }

            public static File copy$default(File cafeUploadStatusModel$Success$File0, int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0, int v1, Object object0) {
                if((v1 & 1) != 0) {
                    v = cafeUploadStatusModel$Success$File0.uploadItemIndex;
                }
                if((v1 & 2) != 0) {
                    cafeAsyncState$Success0 = cafeUploadStatusModel$Success$File0.result;
                }
                return cafeUploadStatusModel$Success$File0.copy(v, cafeAsyncState$Success0);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof File)) {
                    return false;
                }
                return this.uploadItemIndex == ((File)object0).uploadItemIndex ? A.areEqual(this.result, ((File)object0).result) : false;
            }

            public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success getResult() {
                return this.result;
            }

            @Override  // net.daum.android.cafe.v5.domain.model.CafeUploadStatusModel$Success
            public int getUploadItemIndex() {
                return this.uploadItemIndex;
            }

            @Override
            public int hashCode() {
                return this.result.hashCode() + this.uploadItemIndex * 0x1F;
            }

            @Override
            public String toString() {
                return "File(uploadItemIndex=" + this.uploadItemIndex + ", result=" + this.result + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success$Image;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success;", "uploadItemIndex", "", "result", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "<init>", "(ILnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;)V", "getUploadItemIndex", "()I", "getResult", "()Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Image extends Success {
            public static final int $stable = 8;
            private final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success result;
            private final int uploadItemIndex;

            public Image(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0) {
                A.checkNotNullParameter(cafeAsyncState$Success0, "result");
                super(v, ((Tenth2UploadResultDTO)cafeAsyncState$Success0.getData()).getHttps().getImage(), null);
                this.uploadItemIndex = v;
                this.result = cafeAsyncState$Success0;
            }

            public Image(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0, int v1, s s0) {
                if((v1 & 1) != 0) {
                    v = 0;
                }
                this(v, cafeAsyncState$Success0);
            }

            public final int component1() {
                return this.uploadItemIndex;
            }

            public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success component2() {
                return this.result;
            }

            public final Image copy(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0) {
                A.checkNotNullParameter(cafeAsyncState$Success0, "result");
                return new Image(v, cafeAsyncState$Success0);
            }

            public static Image copy$default(Image cafeUploadStatusModel$Success$Image0, int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0, int v1, Object object0) {
                if((v1 & 1) != 0) {
                    v = cafeUploadStatusModel$Success$Image0.uploadItemIndex;
                }
                if((v1 & 2) != 0) {
                    cafeAsyncState$Success0 = cafeUploadStatusModel$Success$Image0.result;
                }
                return cafeUploadStatusModel$Success$Image0.copy(v, cafeAsyncState$Success0);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof Image)) {
                    return false;
                }
                return this.uploadItemIndex == ((Image)object0).uploadItemIndex ? A.areEqual(this.result, ((Image)object0).result) : false;
            }

            public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success getResult() {
                return this.result;
            }

            @Override  // net.daum.android.cafe.v5.domain.model.CafeUploadStatusModel$Success
            public int getUploadItemIndex() {
                return this.uploadItemIndex;
            }

            @Override
            public int hashCode() {
                return this.result.hashCode() + this.uploadItemIndex * 0x1F;
            }

            @Override
            public String toString() {
                return "Image(uploadItemIndex=" + this.uploadItemIndex + ", result=" + this.result + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success$Video;", "Lnet/daum/android/cafe/v5/domain/model/CafeUploadStatusModel$Success;", "uploadItemIndex", "", "uploadInfo", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "Lnet/daum/android/cafe/model/uploader/MovieInfoRequestResult;", "<init>", "(ILnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;)V", "getUploadItemIndex", "()I", "getUploadInfo", "()Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Video extends Success {
            public static final int $stable = 8;
            private final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success uploadInfo;
            private final int uploadItemIndex;

            public Video(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0) {
                A.checkNotNullParameter(cafeAsyncState$Success0, "uploadInfo");
                super(v, e.o("https://kakaotv.daum.net/embed/player/cliplink/", ((MovieInfoRequestResult)cafeAsyncState$Success0.getData()).getMovieInfo().getVid(), "@my?service=daum_cafe"), null);
                this.uploadItemIndex = v;
                this.uploadInfo = cafeAsyncState$Success0;
            }

            public Video(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0, int v1, s s0) {
                if((v1 & 1) != 0) {
                    v = 0;
                }
                this(v, cafeAsyncState$Success0);
            }

            public final int component1() {
                return this.uploadItemIndex;
            }

            public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success component2() {
                return this.uploadInfo;
            }

            public final Video copy(int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0) {
                A.checkNotNullParameter(cafeAsyncState$Success0, "uploadInfo");
                return new Video(v, cafeAsyncState$Success0);
            }

            public static Video copy$default(Video cafeUploadStatusModel$Success$Video0, int v, net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success cafeAsyncState$Success0, int v1, Object object0) {
                if((v1 & 1) != 0) {
                    v = cafeUploadStatusModel$Success$Video0.uploadItemIndex;
                }
                if((v1 & 2) != 0) {
                    cafeAsyncState$Success0 = cafeUploadStatusModel$Success$Video0.uploadInfo;
                }
                return cafeUploadStatusModel$Success$Video0.copy(v, cafeAsyncState$Success0);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof Video)) {
                    return false;
                }
                return this.uploadItemIndex == ((Video)object0).uploadItemIndex ? A.areEqual(this.uploadInfo, ((Video)object0).uploadInfo) : false;
            }

            public final net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success getUploadInfo() {
                return this.uploadInfo;
            }

            @Override  // net.daum.android.cafe.v5.domain.model.CafeUploadStatusModel$Success
            public int getUploadItemIndex() {
                return this.uploadItemIndex;
            }

            @Override
            public int hashCode() {
                return this.uploadInfo.hashCode() + this.uploadItemIndex * 0x1F;
            }

            @Override
            public String toString() {
                return "Video(uploadItemIndex=" + this.uploadItemIndex + ", uploadInfo=" + this.uploadInfo + ")";
            }
        }

        public static final int $stable;
        private final String src;
        private final int uploadItemIndex;

        private Success(int v, String s) {
            super(v, null);
            this.uploadItemIndex = v;
            this.src = s;
        }

        public Success(int v, String s, s s1) {
            this(v, s);
        }

        public String getSrc() {
            return this.src;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeUploadStatusModel
        public int getUploadItemIndex() {
            return this.uploadItemIndex;
        }
    }

    public static final int $stable;
    private final int uploadItemIndex;

    private CafeUploadStatusModel(int v) {
        super();
        this.uploadItemIndex = v;
    }

    public CafeUploadStatusModel(int v, s s0) {
        this(v);
    }

    public int getUploadItemIndex() {
        return this.uploadItemIndex;
    }
}

