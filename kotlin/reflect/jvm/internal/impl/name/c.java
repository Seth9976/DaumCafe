package kotlin.reflect.jvm.internal.impl.name;

public final class c {
    public final d a;
    public final d b;
    public final boolean c;

    public c(d d0, d d1, boolean z) {
        if(d0 != null) {
            if(d1 != null) {
                super();
                this.a = d0;
                this.b = d1;
                this.c = z;
                return;
            }
            c.a(2);
            throw null;
        }
        c.a(1);
        throw null;
    }

    public c(d d0, i i0) {
        if(d0 != null) {
            if(i0 != null) {
                this(d0, d.topLevel(i0), false);
                return;
            }
            c.a(4);
            throw null;
        }
        c.a(3);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 5 || v == 6 || v == 7 || v == 9 || (v == 13 || v == 14 || v == 15 || v == 16) ? 2 : 3)];
        switch(v) {
            case 2: {
                arr_object[0] = "relativeClassName";
                break;
            }
            case 1: 
            case 3: {
                arr_object[0] = "packageFqName";
                break;
            }
            case 4: {
                arr_object[0] = "topLevelName";
                break;
            }
            case 8: {
                arr_object[0] = "name";
                break;
            }
            case 10: {
                arr_object[0] = "segment";
                break;
            }
            case 11: 
            case 12: {
                arr_object[0] = "string";
                break;
            }
            case 5: 
            case 6: 
            case 7: 
            case 9: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            }
            default: {
                arr_object[0] = "topLevelFqName";
            }
        }
        switch(v) {
            case 5: {
                arr_object[1] = "getPackageFqName";
                break;
            }
            case 6: {
                arr_object[1] = "getRelativeClassName";
                break;
            }
            case 7: {
                arr_object[1] = "getShortClassName";
                break;
            }
            case 9: {
                arr_object[1] = "asSingleFqName";
                break;
            }
            case 13: 
            case 14: {
                arr_object[1] = "asString";
                break;
            }
            case 15: 
            case 16: {
                arr_object[1] = "asFqNameString";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
            }
        }
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                arr_object[2] = "<init>";
                break;
            }
            case 8: {
                arr_object[2] = "createNestedClassId";
                break;
            }
            case 10: {
                arr_object[2] = "startsWith";
                break;
            }
            case 11: 
            case 12: {
                arr_object[2] = "fromString";
                break;
            }
            case 5: 
            case 6: 
            case 7: 
            case 9: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                break;
            }
            default: {
                arr_object[2] = "topLevel";
            }
        }
        String s = String.format((v == 5 || v == 6 || v == 7 || v == 9 || (v == 13 || v == 14 || v == 15 || v == 16) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 5 || v == 6 || v == 7 || v == 9 || (v == 13 || v == 14 || v == 15 || v == 16) ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public d asSingleFqName() {
        d d0 = this.a;
        d d1 = this.b;
        if(d0.isRoot()) {
            if(d1 != null) {
                return d1;
            }
            c.a(9);
            throw null;
        }
        return new d(d0.asString() + "." + d1.asString());
    }

    public String asString() {
        d d0 = this.a;
        d d1 = this.b;
        if(d0.isRoot()) {
            String s = d1.asString();
            if(s != null) {
                return s;
            }
            c.a(13);
            throw null;
        }
        String s1 = d0.asString().replace('.', '/') + "/" + d1.asString();
        if(s1 != null) {
            return s1;
        }
        c.a(14);
        throw null;
    }

    public c createNestedClassId(i i0) {
        if(i0 != null) {
            return new c(this.getPackageFqName(), this.b.child(i0), this.c);
        }
        c.a(8);
        throw null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return c.class == class0 && (this.a.equals(((c)object0).a) && this.b.equals(((c)object0).b) && this.c == ((c)object0).c);
        }
        return false;
    }

    public static c fromString(String s) [...] // Inlined contents

    public static c fromString(String s, boolean z) {
        if(s != null) {
            int v = s.lastIndexOf("/");
            return v == -1 ? new c(new d(""), new d(s), z) : new c(new d(s.substring(0, v).replace('/', '.')), new d(s.substring(v + 1)), z);
        }
        c.a(12);
        throw null;
    }

    public c getOuterClassId() {
        d d0 = this.b.parent();
        return d0.isRoot() ? null : new c(this.getPackageFqName(), d0, this.c);
    }

    public d getPackageFqName() {
        d d0 = this.a;
        if(d0 != null) {
            return d0;
        }
        c.a(5);
        throw null;
    }

    public d getRelativeClassName() {
        d d0 = this.b;
        if(d0 != null) {
            return d0;
        }
        c.a(6);
        throw null;
    }

    public i getShortClassName() {
        i i0 = this.b.shortName();
        if(i0 != null) {
            return i0;
        }
        c.a(7);
        throw null;
    }

    @Override
    public int hashCode() {
        return Boolean.valueOf(this.c).hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    public boolean isLocal() {
        return this.c;
    }

    public boolean isNestedClass() {
        return !this.b.parent().isRoot();
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return this.a.isRoot() ? "/" + this.asString() : this.asString();
    }

    public static c topLevel(d d0) {
        if(d0 != null) {
            return new c(d0.parent(), d0.shortName());
        }
        c.a(0);
        throw null;
    }
}

