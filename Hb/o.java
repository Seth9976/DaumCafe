package Hb;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import retrofit2.g0;
import retrofit2.r;
import retrofit2.s;

public final class o extends r {
    public o() {
        super();
    }

    @Override  // retrofit2.r
    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1, g0 g00) {
        if(!(type0 instanceof Class)) {
            return null;
        }
        return !WriteArticleEntity.class.isAssignableFrom(((Class)type0)) ? null : new p();
    }
}

