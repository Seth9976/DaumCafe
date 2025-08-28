package net.daum.android.cafe.extension;

import U7.l;
import java.io.File;
import kotlin.f;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.uploader.MainThreadHandlerProgressRequestBody;
import net.daum.android.cafe.model.uploader.ProgressRequestBody;
import okhttp3.B0;
import okhttp3.j0;
import okhttp3.n0;

public abstract class t {
    public static final n0 createMultipartBody(File file0, l l0) {
        A.checkNotNullParameter(file0, "<this>");
        j0 j00 = j0.Companion.parse("multipart/form-data");
        B0 b00 = B0.Companion.create(file0, j00);
        String s = file0.getName();
        ProgressRequestBody progressRequestBody0 = new ProgressRequestBody(b00, l0);
        return n0.Companion.createFormData("file", s, progressRequestBody0);
    }

    public static n0 createMultipartBody$default(File file0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        return t.createMultipartBody(file0, l0);
    }

    @f
    public static final n0 createMultipartBodyWithMainThreadHandler(File file0, l l0) {
        A.checkNotNullParameter(file0, "<this>");
        j0 j00 = j0.Companion.parse("multipart/form-data");
        B0 b00 = B0.Companion.create(file0, j00);
        String s = file0.getName();
        MainThreadHandlerProgressRequestBody mainThreadHandlerProgressRequestBody0 = new MainThreadHandlerProgressRequestBody(b00, l0);
        return n0.Companion.createFormData("file", s, mainThreadHandlerProgressRequestBody0);
    }

    public static n0 createMultipartBodyWithMainThreadHandler$default(File file0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        return t.createMultipartBodyWithMainThreadHandler(file0, l0);
    }
}

