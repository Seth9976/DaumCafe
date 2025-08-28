package L5;

import android.content.Context;
import android.content.Intent;
import com.airbnb.lottie.i;
import com.airbnb.lottie.parser.moshi.b;
import com.airbnb.lottie.r;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import k6.C;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.ocafe.j;
import net.daum.android.cafe.model.mynotice.NoticeCafeActionDeleteResult;
import net.daum.android.cafe.model.mynotice.NoticeOcafeAction;
import org.json.JSONObject;
import retrofit2.d0;
import retrofit2.h;

public final class t implements Callable {
    public final int b;
    public final Object c;
    public final Object d;

    public t(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override
    public final Object call() {
        switch(this.b) {
            case 0: {
                ((v)this.c).a.writeRolloutState(((v)this.c).c, ((List)this.d));
                return null;
            }
            case 1: {
                i i0 = (i)this.c;
                boolean z = i0.k;
                String s = (String)this.d;
                return z ? r.fromAssetSync(i0.getContext(), s) : r.fromAssetSync(i0.getContext(), s, null);
            }
            case 2: {
                return r.fromJsonInputStreamSync(((InputStream)this.c), ((String)this.d));
            }
            case 3: {
                return r.fromJsonSync(((JSONObject)this.c), ((String)this.d));
            }
            case 4: {
                return r.fromJsonReaderSync(((b)this.c), ((String)this.d));
            }
            case 5: {
                return C.a().startMessagingService(((Context)this.c), ((Intent)this.d));
            }
            default: {
                j j0 = (j)this.c;
                j0.getClass();
                Object object0 = new ArrayList();
                for(Object object1: ((List)this.d)) {
                    NoticeOcafeAction noticeOcafeAction0 = (NoticeOcafeAction)object1;
                    try {
                        h h0 = j0.b.deleteNoticeOcafeAction(noticeOcafeAction0.getId());
                        A.checkNotNullExpressionValue(h0, "deleteNoticeOcafeAction(...)");
                        d0 d00 = h0.execute();
                        if(!d00.isSuccessful()) {
                            continue;
                        }
                        NoticeCafeActionDeleteResult noticeCafeActionDeleteResult0 = (NoticeCafeActionDeleteResult)d00.body();
                        if(noticeCafeActionDeleteResult0 == null || !noticeCafeActionDeleteResult0.isResultOk()) {
                            continue;
                        }
                        ((ArrayList)object0).add(noticeOcafeAction0);
                    }
                    catch(IOException unused_ex) {
                    }
                }
                return object0;
            }
        }
    }
}

