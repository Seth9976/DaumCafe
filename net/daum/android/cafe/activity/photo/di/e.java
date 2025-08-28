package net.daum.android.cafe.activity.photo.di;

import G7.j;
import U7.l;
import android.content.Context;
import androidx.work.impl.r;
import io.reactivex.disposables.b;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import v7.N;
import y7.c;

public interface e {
    static b access$resizeImage$jd(e e0, vb.b b0, String s, l l0, l l1) {
        return e0.super.resizeImage(b0, s, l0, l1);
    }

    float getCropRatio();

    boolean getNeedResize();

    boolean getNeedUpload();

    int getRemainCount();

    int getTotalCount();

    default b resizeImage(vb.b b0, String s, l l0, l l1) {
        A.checkNotNullParameter(b0, "bitmapUtil");
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        b b1 = N.fromCallable(new r(s, b0, this)).subscribeOn(j.io()).observeOn(c.mainThread()).subscribe(new Pa.e(l0, 18), new Pa.e(l1, 19));
        A.checkNotNullExpressionValue(b1, "subscribe(...)");
        return b1;
    }

    void setCropRatio(float arg1);

    void setNeedResize(boolean arg1);

    void setRemainCount(int arg1);

    void setTotalCount(int arg1);

    Object uploadImage(Context arg1, String arg2, d arg3);
}

