package r8;

import kotlin.reflect.jvm.internal.impl.name.c;

public final class d {
    public final String a;

    public d(String s) {
        if(s != null) {
            super();
            this.a = s;
            return;
        }
        d.a(5);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 3 || v == 6 || v == 7 || v == 8 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "classId";
                break;
            }
            case 2: 
            case 4: {
                arr_object[0] = "fqName";
                break;
            }
            case 3: 
            case 6: 
            case 7: 
            case 8: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            }
            default: {
                arr_object[0] = "internalName";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "byFqNameWithoutInnerClasses";
                break;
            }
            case 6: {
                arr_object[1] = "getFqNameForClassNameWithoutDollars";
                break;
            }
            case 7: {
                arr_object[1] = "getPackageFqName";
                break;
            }
            case 8: {
                arr_object[1] = "getInternalName";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
            }
        }
        switch(v) {
            case 1: {
                arr_object[2] = "byClassId";
                break;
            }
            case 2: 
            case 4: {
                arr_object[2] = "byFqNameWithoutInnerClasses";
                break;
            }
            case 5: {
                arr_object[2] = "<init>";
                break;
            }
            case 3: 
            case 6: 
            case 7: 
            case 8: {
                break;
            }
            default: {
                arr_object[2] = "byInternalName";
            }
        }
        String s = String.format((v == 3 || v == 6 || v == 7 || v == 8 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 3 || v == 6 || v == 7 || v == 8 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static d byClassId(c c0) {
        if(c0 != null) {
            kotlin.reflect.jvm.internal.impl.name.d d0 = c0.getPackageFqName();
            String s = c0.getRelativeClassName().asString().replace('.', '$');
            return d0.isRoot() ? new d(s) : new d(d0.asString().replace('.', '/') + "/" + s);
        }
        d.a(1);
        throw null;
    }

    public static d byFqNameWithoutInnerClasses(kotlin.reflect.jvm.internal.impl.name.d d0) {
        if(d0 != null) {
            return new d(d0.asString().replace('.', '/'));
        }
        d.a(2);
        throw null;
    }

    public static d byInternalName(String s) {
        if(s != null) {
            return new d(s);
        }
        d.a(0);
        throw null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return d.class == class0 ? this.a.equals(((d)object0).a) : false;
        }
        return false;
    }

    public kotlin.reflect.jvm.internal.impl.name.d getFqNameForTopLevelClassMaybeWithDollars() {
        return new kotlin.reflect.jvm.internal.impl.name.d(this.a.replace('/', '.'));
    }

    public String getInternalName() {
        String s = this.a;
        if(s != null) {
            return s;
        }
        d.a(8);
        throw null;
    }

    public kotlin.reflect.jvm.internal.impl.name.d getPackageFqName() {
        String s = this.a;
        int v = s.lastIndexOf("/");
        if(v == -1) {
            kotlin.reflect.jvm.internal.impl.name.d d0 = kotlin.reflect.jvm.internal.impl.name.d.ROOT;
            if(d0 != null) {
                return d0;
            }
            d.a(7);
            throw null;
        }
        return new kotlin.reflect.jvm.internal.impl.name.d(s.substring(0, v).replace('/', '.'));
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return this.a;
    }
}

