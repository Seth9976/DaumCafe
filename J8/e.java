package j8;

import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.O;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;

public final class e implements N {
    public final i a;

    public e(i i0) {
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
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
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
        if("k".equals(s)) {
            if(object0 instanceof Integer) {
                i1.h = KotlinClassHeader.Kind.getById(((int)(((Integer)object0))));
            }
        }
        else if("mv".equals(s)) {
            if(object0 instanceof int[]) {
                i1.a = (int[])object0;
            }
        }
        else if("xs".equals(s)) {
            if(object0 instanceof String && !((String)object0).isEmpty()) {
                i1.b = (String)object0;
            }
        }
        else if("xi".equals(s)) {
            if(object0 instanceof Integer) {
                i1.c = (int)(((Integer)object0));
            }
        }
        else if("pn".equals(s) && object0 instanceof String && !((String)object0).isEmpty()) {
            i1.d = (String)object0;
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public N visitAnnotation(kotlin.reflect.jvm.internal.impl.name.i i0, c c0) {
        if(c0 != null) {
            return null;
        }
        e.a(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public O visitArray(kotlin.reflect.jvm.internal.impl.name.i i0) {
        String s = i0 == null ? null : i0.asString();
        if("d1".equals(s)) {
            return new d(this, 0);
        }
        return "d2".equals(s) ? new d(this, 1) : null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitClassLiteral(kotlin.reflect.jvm.internal.impl.name.i i0, f f0) {
        if(f0 != null) {
            return;
        }
        e.a(0);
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
            e.a(2);
            throw null;
        }
        e.a(1);
        throw null;
    }
}

