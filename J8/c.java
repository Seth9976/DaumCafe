package j8;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.O;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;

public abstract class c implements O {
    public final ArrayList a;

    public c() {
        super();
        this.a = new ArrayList();
    }

    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "enumEntryName";
                break;
            }
            case 2: {
                arr_object[0] = "classLiteralValue";
                break;
            }
            case 3: {
                arr_object[0] = "classId";
                break;
            }
            default: {
                arr_object[0] = "enumClassId";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
        switch(v) {
            case 2: {
                arr_object[2] = "visitClassLiteral";
                break;
            }
            case 3: {
                arr_object[2] = "visitAnnotation";
                break;
            }
            default: {
                arr_object[2] = "visitEnum";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public abstract void b(String[] arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visit(Object object0) {
        if(object0 instanceof String) {
            this.a.add(((String)object0));
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public N visitAnnotation(kotlin.reflect.jvm.internal.impl.name.c c0) {
        if(c0 != null) {
            return null;
        }
        c.a(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visitClassLiteral(f f0) {
        if(f0 != null) {
            return;
        }
        c.a(2);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visitEnd() {
        this.b(((String[])this.a.toArray(new String[0])));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visitEnum(kotlin.reflect.jvm.internal.impl.name.c c0, i i0) {
        if(c0 != null) {
            if(i0 != null) {
                return;
            }
            c.a(1);
            throw null;
        }
        c.a(0);
        throw null;
    }
}

