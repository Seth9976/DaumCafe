package pc;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.uploader.Check;
import net.daum.android.cafe.model.uploader.PublishCheck;
import net.daum.android.cafe.model.uploader.Recheck;
import net.daum.android.cafe.uploader.UploadErrorCodes;
import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;
import retrofit2.d0;

public final class f implements l {
    public final int b;
    public final h c;
    public final Tenth2UploadResultDTO d;

    public f(h h0, Tenth2UploadResultDTO tenth2UploadResultDTO0, int v) {
        this.b = v;
        this.c = h0;
        this.d = tenth2UploadResultDTO0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                boolean z = ((PublishCheck)object0).isResultOk();
                h h1 = this.c;
                Tenth2UploadResultDTO tenth2UploadResultDTO1 = this.d;
                if(z) {
                    if(h1.g) {
                        return L.INSTANCE;
                    }
                    Check check0 = ((PublishCheck)object0).getCheck();
                    if(A.areEqual((check0 == null ? null : check0.getResult()), "ok")) {
                        h1.b(tenth2UploadResultDTO1);
                        return L.INSTANCE;
                    }
                    Check check1 = ((PublishCheck)object0).getCheck();
                    if(check1 == null) {
                        h1.b(tenth2UploadResultDTO1);
                        return L.INSTANCE;
                    }
                    Recheck recheck0 = check1.getRecheck();
                    if(recheck0 == null) {
                        h1.b(tenth2UploadResultDTO1);
                        return L.INSTANCE;
                    }
                    h1.k = recheck0.getCount();
                    h1.m = recheck0.getInterval();
                    h1.l = 0;
                    long v = recheck0.getKey();
                    f f0 = new f(h1, tenth2UploadResultDTO1, 2);
                    String s1 = "";
                    while(true) {
                        int v1 = h1.l;
                        h1.l = v1 + 1;
                        if(v1 >= h1.k) {
                            break;
                        }
                        Thread.sleep(h1.m);
                        d0 d00 = h1.b.recheck(h1.i, v).execute();
                        if(d00.isSuccessful()) {
                            Object object1 = d00.body();
                            A.checkNotNull(object1);
                            if(((PublishCheck)object1).isResultOk() && ((PublishCheck)object1).getCheck() != null) {
                                if(h1.g) {
                                    return L.INSTANCE;
                                }
                                Object object2 = d00.body();
                                A.checkNotNull(object2);
                                Check check2 = ((PublishCheck)object2).getCheck();
                                A.checkNotNull(check2);
                                s1 = check2.getResult();
                                if(A.areEqual(s1, "ok")) {
                                    f0.invoke(Boolean.TRUE);
                                    h1.l = h1.k;
                                }
                                else if(A.areEqual(s1, "fail")) {
                                    f0.invoke(Boolean.FALSE);
                                    h1.l = h1.k;
                                }
                            }
                        }
                    }
                    if(A.areEqual(s1, "checking") && h1.l >= h1.k) {
                        f0.invoke(Boolean.TRUE);
                        return L.INSTANCE;
                    }
                }
                else {
                    h1.b(tenth2UploadResultDTO1);
                }
                return L.INSTANCE;
            }
            case 1: {
                Throwable throwable0 = (Throwable)object0;
                this.c.b(this.d);
                return L.INSTANCE;
            }
            default: {
                h h0 = this.c;
                Tenth2UploadResultDTO tenth2UploadResultDTO0 = this.d;
                if(((Boolean)object0).booleanValue()) {
                    h0.b(tenth2UploadResultDTO0);
                    return L.INSTANCE;
                }
                String s = tenth2UploadResultDTO0.getUrl().getOriginal();
                h0.a(UploadErrorCodes.UPLOAD_FAIL_IMAGE_IS_ILLEGAL, s);
                return L.INSTANCE;
            }
        }
    }
}

