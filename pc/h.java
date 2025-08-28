package pc;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.uploader.PublishRequest;
import net.daum.android.cafe.uploader.UploadContentType;
import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;

public final class h extends n {
    public static final int $stable = 8;
    public final UploadContentType h;
    public final String i;
    public final String j;
    public int k;
    public int l;
    public int m;

    public h(Context context0, UploadContentType uploadContentType0, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uploadContentType0, "type");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "target");
        super(uploadContentType0, s);
        this.h = uploadContentType0;
        this.i = s;
        this.j = s1;
    }

    @Override  // pc.n
    public final void b(Tenth2UploadResultDTO tenth2UploadResultDTO0) {
        A.checkNotNullParameter(tenth2UploadResultDTO0, "tenth2UploadResult");
        this.e.onSuccess(new g(tenth2UploadResultDTO0, this));
    }

    @Override  // pc.n
    public final void c(Tenth2UploadResultDTO tenth2UploadResultDTO0) {
        A.checkNotNullParameter(tenth2UploadResultDTO0, "tenth2UploadResult");
        if(this.h != UploadContentType.CAFE_IMAGE && this.h != UploadContentType.JOIN_PROFILE) {
            this.b(tenth2UploadResultDTO0);
            return;
        }
        PublishRequest publishRequest0 = new PublishRequest(tenth2UploadResultDTO0.getProperty().getFilename(), ((int)this.f.length()), this.i, tenth2UploadResultDTO0.getProperty().getContentType(), this.j, tenth2UploadResultDTO0.getUrl().getOriginal());
        this.b.check(publishRequest0).subscribe(new net.daum.android.cafe.external.retrofit.n(new f(this, tenth2UploadResultDTO0, 0), 9), new net.daum.android.cafe.external.retrofit.n(new f(this, tenth2UploadResultDTO0, 1), 10));
    }

    public final String getGrpCode() {
        return this.i;
    }

    public final String getTarget() {
        return this.j;
    }

    public final UploadContentType getType() {
        return this.h;
    }
}

