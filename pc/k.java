package pc;

import A7.g;
import G7.j;
import net.daum.android.cafe.extension.t;
import net.daum.android.cafe.model.UploadUrlInfo;
import net.daum.android.cafe.uploader.UploadContentType;
import net.daum.android.cafe.uploader.UploadErrorCodes;
import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;
import net.daum.android.cafe.v5.presentation.screen.composable.common.b;
import okhttp3.B0;
import okhttp3.n0;
import okhttp3.o0;
import y7.c;

public final class k implements g {
    public final int b;
    public final n c;

    public k(n n0, int v) {
        this.b = v;
        this.c = n0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.getClass();
                String s1 = ((UploadUrlInfo)object0).getUrl();
                B0 b00 = B0.create(o0.FORM, (m.a[this.c.c.ordinal()] == 4 ? "file" : "image"));
                B0 b01 = this.c.c == UploadContentType.CAFE_IMAGE ? B0.create(o0.FORM, "true") : null;
                n0 n00 = t.createMultipartBodyWithMainThreadHandler(this.c.f, new b(this.c, 8));
                this.c.b.upload(s1, b00, b01, n00).observeOn(c.mainThread()).subscribeOn(j.io()).subscribe(new k(this.c, 2), new k(this.c, 3));
                return;
            }
            case 1: {
                Throwable throwable1 = (Throwable)object0;
                this.c.getClass();
                String s2 = this.c.f.getPath();
                this.c.a(UploadErrorCodes.UPLOAD_FAIL, s2);
                return;
            }
            case 2: {
                n n0 = this.c;
                if(!n0.g) {
                    n0.c(((Tenth2UploadResultDTO)object0));
                }
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                this.c.getClass();
                String s = this.c.f.getPath();
                this.c.a(UploadErrorCodes.UPLOAD_FAIL, s);
            }
        }
    }
}

