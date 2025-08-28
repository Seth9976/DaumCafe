package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/RepresentationThumbnailModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "url", "", "type", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;)V", "getUrl", "()Ljava/lang/String;", "getType", "()Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RepresentationThumbnailModel implements a {
    public static final int $stable;
    private final AttachmentTypeModel type;
    private final String url;

    public RepresentationThumbnailModel(String s, AttachmentTypeModel attachmentTypeModel0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(attachmentTypeModel0, "type");
        super();
        this.url = s;
        this.type = attachmentTypeModel0;
    }

    public final AttachmentTypeModel getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }
}

