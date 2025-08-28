package net.daum.android.cafe.activity.photo;

import Kd.d;
import U7.a;
import android.os.Bundle;
import kotlin.NoWhenBranchMatchedException;
import net.daum.android.cafe.h;
import net.daum.android.cafe.i;
import net.daum.android.cafe.uploader.UploadContentType;

public final class p implements a {
    public final int b;
    public final w c;

    public p(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            w w0 = this.c;
            H h0 = w0.b;
            if(h0 instanceof F) {
                Bundle bundle0 = ((F)h0).getBundle();
                net.daum.android.cafe.activity.photo.di.a a0 = w0.getCafePickPhotoUploaderFactory();
                String s = bundle0.getString("grpCode");
                String s1 = "";
                if(s == null) {
                    s = "";
                }
                String s2 = bundle0.getString("target");
                if(s2 != null) {
                    s1 = s2;
                }
                String s3 = bundle0.getString("uploadType");
                if(s3 == null) {
                    s3 = B.Companion.getDEFAULT_CONTENT_TYPE().name();
                }
                return ((i)a0).create(s, s1, UploadContentType.valueOf(s3));
            }
            if(!(h0 instanceof G)) {
                throw new NoWhenBranchMatchedException();
            }
            return ((h)w0.getPhotoUploaderFactory()).create(((G)w0.b).getUrlTypeModel());
        }
        return new d(this.c.a);
    }
}

