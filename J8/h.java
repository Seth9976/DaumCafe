package j8;

import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.O;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;

public final class h implements N {
    public final i a;

    public h(i i0) {
        super();
        this.a = i0;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "enumClassId";
                break;
            }
            case 2: {
                arr_object[0] = "enumEntryName";
                break;
            }
            case 3: {
                arr_object[0] = "classId";
                break;
            }
            default: {
                arr_object[0] = "classLiteralValue";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "visitEnum";
                break;
            }
            case 3: {
                arr_object[2] = "visitAnnotation";
                break;
            }
            default: {
                arr_object[2] = "visitClassLiteral";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visit(kotlin.reflect.jvm.internal.impl.name.i i0, Object object0) {
        if(i0 == null) {
            return;
        }
        String s = i0.asString();
        i i1 = this.a;
        if("version".equals(s)) {
            if(object0 instanceof int[]) {
                i1.a = (int[])object0;
            }
        }
        else if("multifileClassName".equals(s)) {
            i1.b = object0 instanceof String ? ((String)object0) : null;
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public N visitAnnotation(kotlin.reflect.jvm.internal.impl.name.i i0, c c0) {
        if(c0 != null) {
            return null;
        }
        h.a(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public O visitArray(kotlin.reflect.jvm.internal.impl.name.i i0) {
        String s = i0 == null ? null : i0.asString();
        if(!"data".equals(s) && !"filePartClassNames".equals(s)) {
            return "strings".equals(s) ? new g(this, 1) : null;
        }
        return new g(this, 0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitClassLiteral(kotlin.reflect.jvm.internal.impl.name.i i0, f f0) {
        if(f0 != null) {
            return;
        }
        h.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitEnd() {
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitEnum(kotlin.reflect.jvm.internal.impl.name.i i0, c c0, kotlin.reflect.jvm.internal.impl.name.i i1) {
        if(c0 != null) {
            if(i1 != null) {
                return;
            }
            h.a(2);
            throw null;
        }
        h.a(1);
        throw null;
    }
}

