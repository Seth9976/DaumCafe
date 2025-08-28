package net.daum.android.cafe;

import net.daum.android.cafe.activity.photo.di.a;
import net.daum.android.cafe.activity.photo.di.c;
import net.daum.android.cafe.uploader.UploadContentType;

public final class i implements a {
    @Override  // net.daum.android.cafe.activity.photo.di.a
    public c create(String s, String s1, UploadContentType uploadContentType0) {
        return new c(s, s1, uploadContentType0);
    }
}

