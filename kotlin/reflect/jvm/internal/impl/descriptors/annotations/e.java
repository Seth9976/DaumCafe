package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class e implements d {
    public final L a;
    public final Map b;
    public final o0 c;

    public e(L l0, Map map0, o0 o00) {
        if(l0 != null) {
            if(map0 != null) {
                if(o00 != null) {
                    super();
                    this.a = l0;
                    this.b = map0;
                    this.c = o00;
                    return;
                }
                e.a(2);
                throw null;
            }
            e.a(1);
            throw null;
        }
        e.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 3 || v == 4 || v == 5 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "valueArguments";
                break;
            }
            case 2: {
                arr_object[0] = "source";
                break;
            }
            case 3: 
            case 4: 
            case 5: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "annotationType";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "getType";
                break;
            }
            case 4: {
                arr_object[1] = "getAllValueArguments";
                break;
            }
            case 5: {
                arr_object[1] = "getSource";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
            }
        }
        if(v != 3 && v != 4 && v != 5) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 3 || v == 4 || v == 5 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 3 || v == 4 || v == 5 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public Map getAllValueArguments() {
        Map map0 = this.b;
        if(map0 != null) {
            return map0;
        }
        e.a(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public kotlin.reflect.jvm.internal.impl.name.d getFqName() {
        return c.getFqName(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public o0 getSource() {
        o0 o00 = this.c;
        if(o00 != null) {
            return o00;
        }
        e.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    public L getType() {
        L l0 = this.a;
        if(l0 != null) {
            return l0;
        }
        e.a(3);
        throw null;
    }

    @Override
    public String toString() {
        return i.FQ_NAMES_IN_TYPES.renderAnnotation(this, null);
    }
}

