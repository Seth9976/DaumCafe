package net.daum.android.cafe.activity.cafe.home;

import Hb.e;
import Pa.d;
import U7.a;
import U7.l;
import Vc.m0;
import android.content.Context;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.uploader.UploadContentType;
import pc.n;
import v7.N;

public final class r {
    public static final int $stable = 8;
    public final String a;
    public final String b;
    public final RetrofitManager c;
    public final e d;
    public n e;
    public n f;

    public r(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        super();
        this.a = s;
        this.b = s1;
        this.c = new RetrofitManager();
        this.d = v.getCafeApi();
    }

    public final void a(Context context0, net.daum.android.cafe.activity.cafe.home.n n0, l l0, l l1, l l2) {
        String s = this.a;
        switch(o.$EnumSwitchMapping$0[n0.getType().ordinal()]) {
            case 1: {
                String s1 = n0.getPath();
                n n1 = pc.e.Companion.builder(context0, s, "cafeProfile").type(UploadContentType.CAFE_IMAGE).build();
                this.e = n1;
                if(n1 != null) {
                    n1.setUploadListener(new q(l0, l1, l2));
                }
                n n2 = this.e;
                if(n2 != null) {
                    n2.uploadFile(s1);
                    return;
                }
                break;
            }
            case 2: {
                String s2 = n0.getPath();
                n n3 = pc.e.Companion.builder(context0, s, "cafeHome").type(UploadContentType.CAFE_IMAGE).build();
                this.f = n3;
                if(n3 != null) {
                    n3.setUploadListener(new p(l0, l1, l2));
                }
                n n4 = this.f;
                if(n4 != null) {
                    n4.uploadFile(s2);
                    return;
                }
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void cancelUploads() {
        n n0 = this.e;
        if(n0 != null) {
            n0.cancel();
        }
        n n1 = this.f;
        if(n1 != null) {
            n1.cancel();
        }
    }

    public final void deleteCafe(l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFailure");
        N n0 = this.d.deleteCafe(this.a);
        A.checkNotNullExpressionValue(n0, "deleteCafe(...)");
        Pa.e e0 = new Pa.e(l0, 11);
        Pa.e e1 = new Pa.e(l1, 12);
        this.c.subscribe(n0, e0, e1);
    }

    public final void loadData(l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFailure");
        N n0 = this.d.getCafeProfileInfo(this.a);
        A.checkNotNullExpressionValue(n0, "getCafeProfileInfo(...)");
        Pa.e e0 = new Pa.e(l0, 15);
        Pa.e e1 = new Pa.e(l1, 16);
        this.c.subscribe(n0, e0, e1);
    }

    public final void setFavoriteCafe(boolean z, l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFailure");
        N n0 = z ? this.d.addFavoriteCafe(this.a) : this.d.removeFavoriteCafe(this.b);
        A.checkNotNull(n0);
        Pa.e e0 = new Pa.e(l0, 13);
        Pa.e e1 = new Pa.e(l1, 14);
        this.c.subscribe(n0, e0, e1);
    }

    public final void updateCafeImages(String s, String s1, U7.r r0, a a0) {
        A.checkNotNullParameter(r0, "onSuccess");
        A.checkNotNullParameter(a0, "onFail");
        N n0 = this.d.changeCafeImage(this.a, s, s1);
        A.checkNotNullExpressionValue(n0, "changeCafeImage(...)");
        P8.n n1 = new P8.n(r0, s, s1, a0, 1);
        d d0 = new d(a0, 1);
        this.c.subscribe(n0, n1, d0);
    }

    public final void updateCountCreateShortcut(String s) {
        A.checkNotNullParameter(s, "userId");
        v7.a a0 = this.d.registShortcut(this.a, s);
        A.checkNotNullExpressionValue(a0, "registShortcut(...)");
        this.c.subscribe(a0);
    }

    public final void uploadCafeProfileImages(Context context0, List list0, a a0, U7.p p0, l l0, U7.q q0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "uploadImages");
        A.checkNotNullParameter(a0, "onStartUpload");
        A.checkNotNullParameter(p0, "onSuccess");
        A.checkNotNullParameter(l0, "onError");
        A.checkNotNullParameter(q0, "onProgress");
        if(list0.isEmpty()) {
            return;
        }
        int v = list0.size();
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
        a0.invoke();
        Object object0 = list0.get(0);
        this.a(context0, ((net.daum.android.cafe.activity.cafe.home.n)object0), new m(((net.daum.android.cafe.activity.cafe.home.n)object0), ref$ObjectRef0, ref$ObjectRef1, v, p0, list0, this, context0, l0, q0), new m0(l0, 6), new net.daum.android.cafe.activity.cafe.home.l(q0, v, 0));
    }
}

