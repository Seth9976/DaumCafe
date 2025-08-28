package androidx.recyclerview.widget;

public final class b {
    public int a;
    public int b;
    public Object c;
    public int d;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        int v = this.a;
        if(v != ((b)object0).a) {
            return false;
        }
        if(v == 8 && Math.abs(this.d - this.b) == 1 && this.d == ((b)object0).b && this.b == ((b)object0).d) {
            return true;
        }
        if(this.d != ((b)object0).d) {
            return false;
        }
        if(this.b != ((b)object0).b) {
            return false;
        }
        return this.c == null ? ((b)object0).c == null : this.c.equals(((b)object0).c);
    }

    @Override
    public int hashCode() {
        return (this.a * 0x1F + this.b) * 0x1F + this.d;
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append("[");
        switch(this.a) {
            case 1: {
                s = "add";
                break;
            }
            case 2: {
                s = "rm";
                break;
            }
            case 4: {
                s = "up";
                break;
            }
            case 8: {
                s = "mv";
                break;
            }
            default: {
                s = "??";
            }
        }
        stringBuilder0.append(s);
        stringBuilder0.append(",s:");
        stringBuilder0.append(this.b);
        stringBuilder0.append("c:");
        stringBuilder0.append(this.d);
        stringBuilder0.append(",p:");
        stringBuilder0.append(this.c);
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

