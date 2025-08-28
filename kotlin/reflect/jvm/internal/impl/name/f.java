package kotlin.reflect.jvm.internal.impl.name;

import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.b0;

public final class f {
    public final String a;
    public transient d b;
    public transient f c;
    public transient i d;
    public static final i e;
    public static final Pattern f;
    public static final e g;

    static {
        f.e = i.special("<root>");
        f.f = Pattern.compile("\\.");
        f.g = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f(String s) {
        if(s != null) {
            super();
            this.a = s;
            return;
        }
        f.a(2);
        throw null;
    }

    public f(String s, d d0) {
        if(s != null) {
            if(d0 != null) {
                super();
                this.a = s;
                this.b = d0;
                return;
            }
            f.a(1);
            throw null;
        }
        f.a(0);
        throw null;
    }

    public f(String s, f f0, i i0) {
        if(s != null) {
            super();
            this.a = s;
            this.c = f0;
            this.d = i0;
            return;
        }
        f.a(3);
        throw null;
    }

    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 17: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 17: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        if(v == 1) {
            arr_object[0] = "safe";
        }
        else {
            switch(v) {
                case 9: {
                    arr_object[0] = "name";
                    break;
                }
                case 15: {
                    arr_object[0] = "segment";
                    break;
                }
                case 16: {
                    arr_object[0] = "shortName";
                    break;
                }
                case 4: 
                case 5: 
                case 6: 
                case 7: 
                case 8: 
                case 10: 
                case 11: 
                case 12: 
                case 13: 
                case 14: 
                case 17: {
                    arr_object[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                }
                default: {
                    arr_object[0] = "fqName";
                }
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "asString";
                break;
            }
            case 5: 
            case 6: {
                arr_object[1] = "toSafe";
                break;
            }
            case 7: 
            case 8: {
                arr_object[1] = "parent";
                break;
            }
            case 10: 
            case 11: {
                arr_object[1] = "shortName";
                break;
            }
            case 12: 
            case 13: {
                arr_object[1] = "shortNameOrSpecial";
                break;
            }
            case 14: {
                arr_object[1] = "pathSegments";
                break;
            }
            case 17: {
                arr_object[1] = "toString";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
            }
        }
        switch(v) {
            case 9: {
                arr_object[2] = "child";
                break;
            }
            case 15: {
                arr_object[2] = "startsWith";
                break;
            }
            case 16: {
                arr_object[2] = "topLevel";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 17: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 17: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    public String asString() {
        String s = this.a;
        if(s != null) {
            return s;
        }
        f.a(4);
        throw null;
    }

    public final void b() {
        String s = this.a;
        int v = s.lastIndexOf(46);
        if(v >= 0) {
            this.d = i.guessByFirstCharacter(s.substring(v + 1));
            this.c = new f(s.substring(0, v));
            return;
        }
        this.d = i.guessByFirstCharacter(s);
        this.c = d.ROOT.toUnsafe();
    }

    public f child(i i0) {
        if(i0 != null) {
            return this.isRoot() ? new f(i0.asString(), this, i0) : new f(this.a + "." + i0.asString(), this, i0);
        }
        f.a(9);
        throw null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? this.a.equals(((f)object0).a) : false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isRoot() {
        return this.a.isEmpty();
    }

    public boolean isSafe() {
        return this.b != null || this.asString().indexOf(60) < 0;
    }

    public f parent() {
        f f0 = this.c;
        if(f0 != null) {
            return f0;
        }
        if(this.isRoot()) {
            throw new IllegalStateException("root");
        }
        this.b();
        f f1 = this.c;
        if(f1 != null) {
            return f1;
        }
        f.a(8);
        throw null;
    }

    public List pathSegments() {
        List list0 = this.isRoot() ? Collections.emptyList() : b0.map(f.f.split(this.a), f.g);
        if(list0 != null) {
            return list0;
        }
        f.a(14);
        throw null;
    }

    public i shortName() {
        i i0 = this.d;
        if(i0 != null) {
            return i0;
        }
        if(this.isRoot()) {
            throw new IllegalStateException("root");
        }
        this.b();
        i i1 = this.d;
        if(i1 != null) {
            return i1;
        }
        f.a(11);
        throw null;
    }

    public i shortNameOrSpecial() {
        if(this.isRoot()) {
            i i0 = f.e;
            if(i0 != null) {
                return i0;
            }
            f.a(12);
            throw null;
        }
        i i1 = this.shortName();
        if(i1 != null) {
            return i1;
        }
        f.a(13);
        throw null;
    }

    public boolean startsWith(i i0) {
        if(i0 != null) {
            if(this.isRoot()) {
                return false;
            }
            String s = this.a;
            int v = s.indexOf(46);
            String s1 = i0.asString();
            if(v == -1) {
                v = Math.max(s.length(), s1.length());
            }
            return s.regionMatches(0, s1, 0, v);
        }
        f.a(15);
        throw null;
    }

    public d toSafe() {
        d d0 = this.b;
        if(d0 != null) {
            return d0;
        }
        d d1 = new d(this);
        this.b = d1;
        return d1;
    }

    @Override
    public String toString() {
        String s = this.isRoot() ? f.e.asString() : this.a;
        if(s != null) {
            return s;
        }
        f.a(17);
        throw null;
    }

    public static f topLevel(i i0) {
        if(i0 != null) {
            return new f(i0.asString(), d.ROOT.toUnsafe(), i0);
        }
        f.a(16);
        throw null;
    }
}

