package net.daum.android.cafe.activity.photo.di;

import O7.f;
import U7.l;
import android.content.Context;
import io.reactivex.disposables.b;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;
import net.daum.android.cafe.uploader.UploadContentType;
import pc.n;

public final class c implements e {
    public static final int $stable = 8;
    public final String a;
    public final String b;
    public final UploadContentType c;
    public int d;
    public int e;
    public boolean f;
    public final boolean g;
    public float h;

    public c(String s, String s1, UploadContentType uploadContentType0) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "target");
        A.checkNotNullParameter(uploadContentType0, "uploadContentType");
        super();
        this.a = s;
        this.b = s1;
        this.c = uploadContentType0;
        this.g = uploadContentType0 != UploadContentType.NO_UPLOAD;
        this.h = -1.0f;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public float getCropRatio() {
        return this.h;
    }

    public final String getGrpCode() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public boolean getNeedResize() {
        return this.f;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public boolean getNeedUpload() {
        return this.g;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public int getRemainCount() {
        return this.d;
    }

    public final String getTarget() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public int getTotalCount() {
        return this.e;
    }

    public final UploadContentType getUploadContentType() {
        return this.c;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public b resizeImage(vb.b b0, String s, l l0, l l1) {
        return e.super.resizeImage(b0, s, l0, l1);
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setCropRatio(float f) {
        this.h = f;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setNeedResize(boolean z) {
        this.f = z;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setRemainCount(int v) {
        this.d = v;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public void setTotalCount(int v) {
        this.e = v;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.e
    public Object uploadImage(Context context0, String s, d d0) {
        s s1 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s1.initCancellability();
        n n0 = pc.e.Companion.builder(context0, this.getGrpCode(), this.getTarget()).type(this.getUploadContentType()).build();
        n0.setUploadListener(new net.daum.android.cafe.activity.photo.di.b(s1));
        n0.uploadFile(s);
        Object object0 = s1.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

