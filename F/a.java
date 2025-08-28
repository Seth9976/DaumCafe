package f;

import U7.p;
import android.content.ContentResolver;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.OutputStream;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.c;
import kotlin.r;
import kotlinx.coroutines.V;

public final class a extends SuspendLambda implements p {
    public final ContentResolver a;
    public final Uri b;
    public final Bitmap c;
    public final Bitmap.CompressFormat d;

    public a(ContentResolver contentResolver0, Bitmap.CompressFormat bitmap$CompressFormat0, Bitmap bitmap0, Uri uri0, d d0) {
        this.a = contentResolver0;
        this.b = uri0;
        this.c = bitmap0;
        this.d = bitmap$CompressFormat0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new a(this.a, this.d, this.c, this.b, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((a)this.create(((V)object0), ((d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Boolean boolean0;
        r.throwOnFailure(object0);
        OutputStream outputStream0 = this.a.openOutputStream(this.b);
        if(outputStream0 != null) {
            try {
                boolean0 = O7.a.boxBoolean(this.c.compress(this.d, 100, outputStream0));
            }
            catch(Throwable throwable0) {
                c.closeFinally(outputStream0, throwable0);
                throw throwable0;
            }
            c.closeFinally(outputStream0, null);
            return boolean0;
        }
        return null;
    }
}

