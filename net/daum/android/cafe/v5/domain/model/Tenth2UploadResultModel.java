package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001A\u00020\tHÆ\u0003J1\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020 HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/Tenth2UploadResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "fileSize", "Lnet/daum/android/cafe/v5/domain/model/FilesizeModel;", "url", "Lnet/daum/android/cafe/v5/domain/model/UrlModel;", "https", "Lnet/daum/android/cafe/v5/domain/model/HttpsModel;", "property", "Lnet/daum/android/cafe/v5/domain/model/PropertyModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/FilesizeModel;Lnet/daum/android/cafe/v5/domain/model/UrlModel;Lnet/daum/android/cafe/v5/domain/model/HttpsModel;Lnet/daum/android/cafe/v5/domain/model/PropertyModel;)V", "getFileSize", "()Lnet/daum/android/cafe/v5/domain/model/FilesizeModel;", "getUrl", "()Lnet/daum/android/cafe/v5/domain/model/UrlModel;", "getHttps", "()Lnet/daum/android/cafe/v5/domain/model/HttpsModel;", "getProperty", "()Lnet/daum/android/cafe/v5/domain/model/PropertyModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Tenth2UploadResultModel implements a {
    public static final int $stable;
    private final FilesizeModel fileSize;
    private final HttpsModel https;
    private final PropertyModel property;
    private final UrlModel url;

    public Tenth2UploadResultModel(FilesizeModel filesizeModel0, UrlModel urlModel0, HttpsModel httpsModel0, PropertyModel propertyModel0) {
        A.checkNotNullParameter(filesizeModel0, "fileSize");
        A.checkNotNullParameter(urlModel0, "url");
        A.checkNotNullParameter(httpsModel0, "https");
        A.checkNotNullParameter(propertyModel0, "property");
        super();
        this.fileSize = filesizeModel0;
        this.url = urlModel0;
        this.https = httpsModel0;
        this.property = propertyModel0;
    }

    public final FilesizeModel component1() {
        return this.fileSize;
    }

    public final UrlModel component2() {
        return this.url;
    }

    public final HttpsModel component3() {
        return this.https;
    }

    public final PropertyModel component4() {
        return this.property;
    }

    public final Tenth2UploadResultModel copy(FilesizeModel filesizeModel0, UrlModel urlModel0, HttpsModel httpsModel0, PropertyModel propertyModel0) {
        A.checkNotNullParameter(filesizeModel0, "fileSize");
        A.checkNotNullParameter(urlModel0, "url");
        A.checkNotNullParameter(httpsModel0, "https");
        A.checkNotNullParameter(propertyModel0, "property");
        return new Tenth2UploadResultModel(filesizeModel0, urlModel0, httpsModel0, propertyModel0);
    }

    public static Tenth2UploadResultModel copy$default(Tenth2UploadResultModel tenth2UploadResultModel0, FilesizeModel filesizeModel0, UrlModel urlModel0, HttpsModel httpsModel0, PropertyModel propertyModel0, int v, Object object0) {
        if((v & 1) != 0) {
            filesizeModel0 = tenth2UploadResultModel0.fileSize;
        }
        if((v & 2) != 0) {
            urlModel0 = tenth2UploadResultModel0.url;
        }
        if((v & 4) != 0) {
            httpsModel0 = tenth2UploadResultModel0.https;
        }
        if((v & 8) != 0) {
            propertyModel0 = tenth2UploadResultModel0.property;
        }
        return tenth2UploadResultModel0.copy(filesizeModel0, urlModel0, httpsModel0, propertyModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Tenth2UploadResultModel)) {
            return false;
        }
        if(!A.areEqual(this.fileSize, ((Tenth2UploadResultModel)object0).fileSize)) {
            return false;
        }
        if(!A.areEqual(this.url, ((Tenth2UploadResultModel)object0).url)) {
            return false;
        }
        return A.areEqual(this.https, ((Tenth2UploadResultModel)object0).https) ? A.areEqual(this.property, ((Tenth2UploadResultModel)object0).property) : false;
    }

    public final FilesizeModel getFileSize() {
        return this.fileSize;
    }

    public final HttpsModel getHttps() {
        return this.https;
    }

    public final PropertyModel getProperty() {
        return this.property;
    }

    public final UrlModel getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.property.hashCode() + (this.https.hashCode() + (this.url.hashCode() + this.fileSize.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "Tenth2UploadResultModel(fileSize=" + this.fileSize + ", url=" + this.url + ", https=" + this.https + ", property=" + this.property + ")";
    }
}

