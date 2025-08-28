package kotlin.reflect.jvm.internal.impl.name;

public final class i implements Comparable {
    public final String b;
    public final boolean c;

    public i(String s, boolean z) {
        if(s != null) {
            super();
            this.b = s;
            this.c = z;
            return;
        }
        i.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 || v == 3 || v == 4 ? 2 : 3)];
        arr_object[0] = v == 1 || v == 2 || v == 3 || v == 4 ? "kotlin/reflect/jvm/internal/impl/name/Name" : "name";
        switch(v) {
            case 1: {
                arr_object[1] = "asString";
                break;
            }
            case 2: {
                arr_object[1] = "getIdentifier";
                break;
            }
            case 3: 
            case 4: {
                arr_object[1] = "asStringStripSpecialMarkers";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
            }
        }
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                break;
            }
            case 5: {
                arr_object[2] = "identifier";
                break;
            }
            case 6: {
                arr_object[2] = "isValidIdentifier";
                break;
            }
            case 7: {
                arr_object[2] = "special";
                break;
            }
            case 8: {
                arr_object[2] = "guessByFirstCharacter";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 1 || v == 2 || v == 3 || v == 4 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 1 || v == 2 || v == 3 || v == 4 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public String asString() {
        String s = this.b;
        if(s != null) {
            return s;
        }
        i.a(1);
        throw null;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((i)object0));
    }

    public int compareTo(i i0) {
        return this.b.compareTo(i0.b);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return this.c == ((i)object0).c ? this.b.equals(((i)object0).b) : false;
    }

    public String getIdentifier() {
        if(this.c) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String s = this.asString();
        if(s != null) {
            return s;
        }
        i.a(2);
        throw null;
    }

    public static i guessByFirstCharacter(String s) {
        if(s != null) {
            return s.startsWith("<") ? i.special(s) : i.identifier(s);
        }
        i.a(8);
        throw null;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() * 0x1F + this.c;
    }

    public static i identifier(String s) {
        if(s != null) {
            return new i(s, false);
        }
        i.a(5);
        throw null;
    }

    public boolean isSpecial() {
        return this.c;
    }

    public static boolean isValidIdentifier(String s) {
        if(s != null) {
            if(!s.isEmpty() && !s.startsWith("<")) {
                int v = 0;
                while(v < s.length()) {
                    if(s.charAt(v) != 46 && s.charAt(v) != 0x2F && s.charAt(v) != 92) {
                        ++v;
                        continue;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        i.a(6);
        throw null;
    }

    public static i special(String s) {
        if(s != null) {
            if(!s.startsWith("<")) {
                throw new IllegalArgumentException("special name must start with \'<\': " + s);
            }
            return new i(s, true);
        }
        i.a(7);
        throw null;
    }

    @Override
    public String toString() {
        return this.b;
    }
}

