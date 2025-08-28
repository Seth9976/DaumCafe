package a;

import U7.p;
import a2.a;
import android.content.Intent;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.launcher.KandinskyOutput;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.serialization.json.b;

public final class j extends SuspendLambda implements p {
    public Object a;
    public final KandinskyActivity b;

    public j(KandinskyActivity kandinskyActivity0, d d0) {
        this.b = kandinskyActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        d d1 = new j(this.b, d0);
        d1.a = object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        j j0 = new j(this.b, ((d)object1));
        j0.a = (a)object0;
        return j0.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        r.throwOnFailure(object0);
        KandinskyOutput kandinskyOutput0 = ((a)this.a).a;
        if(kandinskyOutput0 != null) {
            Intent intent0 = new Intent();
            b.Default.getSerializersModule();
            kotlinx.serialization.b b0 = KandinskyOutput.Companion.serializer();
            intent0.putExtra("EDITED_ITEMS", b.Default.encodeToString(b0, kandinskyOutput0));
            this.b.setResult(-1, intent0);
        }
        this.b.finish();
        return L.INSTANCE;
    }
}

