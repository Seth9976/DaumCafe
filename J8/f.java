package j8;

import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.O;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class f implements N {
    public final i a;

    public f(i i0) {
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
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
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
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public N visitAnnotation(kotlin.reflect.jvm.internal.impl.name.i i0, c c0) {
        if(c0 != null) {
            return null;
        }
        f.a(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public O visitArray(kotlin.reflect.jvm.internal.impl.name.i i0) {
        return "b".equals((i0 == null ? null : i0.asString())) ? new d(this, 2) : null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitClassLiteral(kotlin.reflect.jvm.internal.impl.name.i i0, kotlin.reflect.jvm.internal.impl.resolve.constants.f f0) {
        if(f0 != null) {
            return;
        }
        f.a(0);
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
            f.a(2);
            throw null;
        }
        f.a(1);
        throw null;
    }
}

