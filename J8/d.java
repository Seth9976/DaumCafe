package j8;

import kotlin.reflect.jvm.internal.impl.load.kotlin.N;

public final class d extends c {
    public final int b;
    public final N c;

    public d(N n0, int v) {
        this.b = v;
        this.c = n0;
        super();
    }

    @Override  // j8.c
    public final void b(String[] arr_s) {
        switch(this.b) {
            case 0: {
                if(arr_s == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter \'result\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                }
                ((e)this.c).a.e = arr_s;
                return;
            }
            case 1: {
                if(arr_s == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter \'result\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                }
                ((e)this.c).a.f = arr_s;
                return;
            }
            default: {
                if(arr_s == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter \'result\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                }
                ((f)this.c).a.i = arr_s;
            }
        }
    }
}

