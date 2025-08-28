package j8;

public final class g extends c {
    public final int b;
    public final h c;

    public g(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // j8.c
    public final void b(String[] arr_s) {
        if(this.b != 0) {
            if(arr_s == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
            }
            this.c.a.f = arr_s;
            return;
        }
        if(arr_s == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
        }
        this.c.a.e = arr_s;
    }
}

