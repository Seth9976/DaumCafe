package kotlin.reflect.jvm.internal.impl.name;

import androidx.compose.animation.j0;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;

public abstract class m {
    static {
        A.checkNotNullExpressionValue(new d("java.lang").child(i.identifier("annotation")), "JAVA_LANG_PACKAGE.child(…identifier(\"annotation\"))");
    }

    public static final c access$annotationId(String s) {
        return new c(l.INSTANCE.getBASE_ANNOTATION_PACKAGE(), i.identifier(s));
    }

    public static final c access$baseId(String s) {
        return new c(l.INSTANCE.getBASE_KOTLIN_PACKAGE(), i.identifier(s));
    }

    public static final c access$collectionsId(String s) {
        return new c(l.INSTANCE.getBASE_COLLECTIONS_PACKAGE(), i.identifier(s));
    }

    public static final c access$coroutinesId(String s) {
        return new c(l.INSTANCE.getBASE_COROUTINES_PACKAGE(), i.identifier(s));
    }

    public static final c access$enumsId(String s) {
        return new c(l.INSTANCE.getBASE_ENUMS_PACKAGE(), i.identifier(s));
    }

    public static final Map access$inverseMap(Map map0) {
        Iterable iterable0 = map0.entrySet();
        Map map1 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            Object object1 = ((Map.Entry)object0).getKey();
            Pair pair0 = t.to(((Map.Entry)object0).getValue(), object1);
            map1.put(pair0.getFirst(), pair0.getSecond());
        }
        return map1;
    }

    public static final c access$primitiveArrayId(i i0) {
        return new c(l.INSTANCE.getArray().getPackageFqName(), i.identifier((i0.getIdentifier() + l.INSTANCE.getArray().getShortClassName().getIdentifier())));
    }

    public static final c access$rangesId(String s) {
        return new c(l.INSTANCE.getBASE_RANGES_PACKAGE(), i.identifier(s));
    }

    public static final c access$reflectId(String s) {
        return new c(l.INSTANCE.getBASE_REFLECT_PACKAGE(), i.identifier(s));
    }

    public static final c access$unsignedId(c c0) {
        i i0 = i.identifier(("U" + c0.getShortClassName().getIdentifier()));
        return new c(l.INSTANCE.getBASE_KOTLIN_PACKAGE(), i0);
    }
}

