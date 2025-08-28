package f7;

import com.squareup.moshi.C;
import com.squareup.moshi.G;
import com.squareup.moshi.H;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.Q;
import e7.f;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KParameterImpl;
import kotlin.reflect.q;

public final class c extends C {
    public final h a;
    public final List b;
    public final List c;
    public final G d;

    public c(h h0, List list0, List list1, G g0) {
        A.checkNotNullParameter(h0, "constructor");
        A.checkNotNullParameter(list0, "allBindings");
        A.checkNotNullParameter(list1, "nonTransientBindings");
        A.checkNotNullParameter(g0, "options");
        super();
        this.a = h0;
        this.b = list0;
        this.c = list1;
        this.d = g0;
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        A.checkNotNullParameter(h0, "reader");
        h h1 = this.a;
        int v = h1.getParameters().size();
        List list0 = this.b;
        int v1 = list0.size();
        Object[] arr_object = new Object[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_object[v2] = e.access$getABSENT_VALUE$p();
        }
        h0.beginObject();
        while(h0.hasNext()) {
            int v3 = h0.selectName(this.d);
            if(v3 == -1) {
                h0.skipName();
                h0.skipValue();
                continue;
            }
            a a0 = (a)this.c.get(v3);
            int v4 = a0.getPropertyIndex();
            if(arr_object[v4] != e.access$getABSENT_VALUE$p()) {
                throw new JsonDataException("Multiple values for \'" + a0.getProperty().getName() + "\' at " + h0.getPath());
            }
            Object object0 = a0.getAdapter().fromJson(h0);
            arr_object[v4] = object0;
            if(object0 != null || a0.getProperty().getReturnType().isMarkedNullable()) {
                continue;
            }
            JsonDataException jsonDataException0 = f.unexpectedNull(a0.getProperty().getName(), a0.getJsonName(), h0);
            A.checkNotNullExpressionValue(jsonDataException0, "Util.unexpectedNull(\n   …         reader\n        )");
            throw jsonDataException0;
        }
        h0.endObject();
        boolean z = list0.size() == v;
        for(int v5 = 0; true; ++v5) {
            String s = null;
            if(v5 >= v) {
                break;
            }
            if(arr_object[v5] == e.access$getABSENT_VALUE$p()) {
                if(((KParameterImpl)(((q)h1.getParameters().get(v5)))).isOptional()) {
                    z = false;
                }
                else {
                    if(((KParameterImpl)(((q)h1.getParameters().get(v5)))).getType().isMarkedNullable()) {
                        arr_object[v5] = null;
                        continue;
                    }
                    String s1 = ((KParameterImpl)(((q)h1.getParameters().get(v5)))).getName();
                    a a1 = (a)list0.get(v5);
                    if(a1 != null) {
                        s = a1.getJsonName();
                    }
                    JsonDataException jsonDataException1 = f.missingProperty(s1, s, h0);
                    A.checkNotNullExpressionValue(jsonDataException1, "Util.missingProperty(\n  …       reader\n          )");
                    throw jsonDataException1;
                }
            }
        }
        Object object1 = z ? h1.call(Arrays.copyOf(arr_object, v1)) : h1.callBy(new b(h1.getParameters(), arr_object));
        int v6 = list0.size();
        while(v < v6) {
            Object object2 = list0.get(v);
            A.checkNotNull(object2);
            ((a)object2).set(object1, arr_object[v]);
            ++v;
        }
        return object1;
    }

    public final List getAllBindings() {
        return this.b;
    }

    public final h getConstructor() {
        return this.a;
    }

    public final List getNonTransientBindings() {
        return this.c;
    }

    public final G getOptions() {
        return this.d;
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        A.checkNotNullParameter(q0, "writer");
        if(object0 == null) {
            throw new NullPointerException("value == null");
        }
        q0.beginObject();
        for(Object object1: this.b) {
            a a0 = (a)object1;
            if(a0 != null) {
                q0.name(a0.getName());
                a0.getAdapter().toJson(q0, a0.get(object0));
            }
        }
        q0.endObject();
    }

    @Override
    public String toString() {
        return "KotlinJsonAdapter(" + this.a.getReturnType() + ')';
    }
}

