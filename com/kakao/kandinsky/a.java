package com.kakao.kandinsky;

import U7.p;
import android.content.Context;
import android.widget.Toast;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

public final class a extends SuspendLambda implements p {
    public Object a;
    public final Context b;

    public a(Context context0, d d0) {
        this.b = context0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        d d1 = new a(this.b, d0);
        d1.a = object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        a a0 = new a(this.b, ((d)object1));
        a0.a = (KDPhoto)object0;
        return a0.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        r.throwOnFailure(object0);
        if(((KDPhoto)this.a).getTooLargeImage()) {
            String s = this.b.getString(string.too_large_image_toast, new Object[]{O7.a.boxInt(3000)});
            Toast.makeText(this.b, s, 0).show();
        }
        return L.INSTANCE;
    }
}

