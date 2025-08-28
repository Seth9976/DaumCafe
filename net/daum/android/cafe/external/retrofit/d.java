package net.daum.android.cafe.external.retrofit;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.A;
import retrofit2.g0;
import retrofit2.i;
import retrofit2.j;
import se.a;

public final class d extends i {
    public static final int $stable = 8;
    public final a a;

    public d() {
        super();
        this.a = new a();
    }

    @Override  // retrofit2.i
    public j get(Type type0, Annotation[] arr_annotation, g0 g00) {
        A.checkNotNullParameter(type0, "returnType");
        A.checkNotNullParameter(arr_annotation, "annotations");
        A.checkNotNullParameter(g00, "retrofit");
        j j0 = this.a.get(type0, arr_annotation, g00);
        if(j0 == null) {
            j0 = null;
        }
        return j0 != null ? new ResponseCallAdapter(j0) : null;
    }

    public final a getFactory() {
        return this.a;
    }
}

