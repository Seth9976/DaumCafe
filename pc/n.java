package pc;

import B.e;
import java.io.File;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.uploader.UploadContentType;
import net.daum.android.cafe.uploader.UploadErrorCodes;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;
import v7.N;

public abstract class n implements o {
    public final RetrofitManager a;
    public final b b;
    public final UploadContentType c;
    public final String d;
    public i e;
    public File f;
    public boolean g;

    public n(UploadContentType uploadContentType0, String s) {
        super();
        this.g = false;
        this.a = new RetrofitManager();
        this.b = v.getFileUploadApi();
        this.e = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.c = uploadContentType0;
        this.d = s;
    }

    public final void a(UploadErrorCodes uploadErrorCodes0, String s) {
        this.e.onError(uploadErrorCodes0.getCode());
        this.d(uploadErrorCodes0.getCode(), s);
    }

    public void b(Tenth2UploadResultDTO tenth2UploadResultDTO0) {
        this.e.onSuccess(new l(this, tenth2UploadResultDTO0));
    }

    public void c(Tenth2UploadResultDTO tenth2UploadResultDTO0) {
        this.b(tenth2UploadResultDTO0);
    }

    @Override  // pc.o
    public void cancel() {
        this.g = true;
    }

    public void d(int v, String s) {
        StringBuilder stringBuilder0 = e.w("", v, "|path=", s, "|size=");
        stringBuilder0.append(V.getFileSize(s));
        AppStateSender.sendUploadError(stringBuilder0.toString());
    }

    @Override  // pc.o
    public void setUploadListener(i i0) {
        this.e = i0;
    }

    @Override  // pc.o
    public void uploadFile(String s) {
        N n0;
        if(s != null && !z.isUrlPattern(s) && V.isExists(s)) {
            this.f = new File(s);
            int v = m.a[this.c.ordinal()];
            b b0 = this.b;
            if(v == 1) {
                n0 = b0.getUploadUrlForApphome();
            }
            else {
                String s1 = this.d;
                n0 = v == 2 ? b0.getUploadUrlForCafeJoin(s1) : b0.getUploadUrlForCafe(s1);
            }
            k k0 = new k(this, 0);
            k k1 = new k(this, 1);
            this.a.subscribe(n0, k0, k1);
        }
        else {
            if(s == null) {
                this.a(UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_NULL, "NULL");
                return;
            }
            if(z.isUrlPattern(s)) {
                this.a(UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_URL_PATTERN, s);
                return;
            }
            if(!V.isExists(s)) {
                this.a(UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_NOT_EXIST, s);
            }
        }
    }
}

