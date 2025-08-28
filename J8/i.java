package j8;

import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.load.kotlin.N;
import kotlin.reflect.jvm.internal.impl.load.kotlin.P;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import o8.a;
import o8.h;

public final class i implements P {
    public int[] a;
    public String b;
    public int c;
    public String d;
    public String[] e;
    public String[] f;
    public String[] g;
    public KotlinClassHeader.Kind h;
    public String[] i;
    public static final boolean j;
    public static final HashMap k;

    static {
        i.j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        HashMap hashMap0 = new HashMap();
        i.k = hashMap0;
        hashMap0.put(c.topLevel(new d("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        hashMap0.put(c.topLevel(new d("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        hashMap0.put(c.topLevel(new d("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        hashMap0.put(c.topLevel(new d("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        hashMap0.put(c.topLevel(new d("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }

    public i() {
        super();
        this.a = null;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "source" : "classId";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        arr_object[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public b createHeader(h h0) {
        byte[] arr_b = null;
        if(this.h != null && this.a != null) {
            h h1 = new h(this.a, (this.c & 8) != 0);
            if(!h1.isCompatible(h0)) {
                this.g = this.e;
                this.e = null;
            }
            else if((this.h == KotlinClassHeader.Kind.CLASS || this.h == KotlinClassHeader.Kind.FILE_FACADE || this.h == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) && this.e == null) {
                return null;
            }
            String[] arr_s = this.i;
            if(arr_s != null) {
                arr_b = a.decodeBytes(arr_s);
            }
            return new b(this.h, h1, this.e, this.g, this.f, this.b, this.c, this.d, arr_b);
        }
        return null;
    }

    public b createHeaderWithDefaultMetadataVersion() {
        return this.createHeader(h.INSTANCE);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public N visitAnnotation(c c0, o0 o00) {
        if(c0 != null) {
            if(o00 != null) {
                d d0 = c0.asSingleFqName();
                if(d0.equals(F.METADATA_FQ_NAME)) {
                    return new e(this);
                }
                if(d0.equals(F.SERIALIZED_IR_FQ_NAME)) {
                    return new f(this);
                }
                if(i.j) {
                    return null;
                }
                if(this.h != null) {
                    return null;
                }
                KotlinClassHeader.Kind kotlinClassHeader$Kind0 = (KotlinClassHeader.Kind)i.k.get(c0);
                if(kotlinClassHeader$Kind0 != null) {
                    this.h = kotlinClassHeader$Kind0;
                    return new j8.h(this);
                }
                return null;
            }
            i.a(1);
            throw null;
        }
        i.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.P
    public void visitEnd() {
    }
}

