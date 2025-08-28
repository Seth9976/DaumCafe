package V5;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;

public final class d {
    public final String a;
    public final Map b;

    public d(String s, Map map0) {
        super();
        this.a = s;
        this.b = map0;
    }

    public static c builder(String s) {
        return new c(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? this.a.equals(((d)object0).a) && this.b.equals(((d)object0).b) : false;
    }

    public String getName() {
        return this.a;
    }

    public Annotation getProperty(Class class0) {
        return (Annotation)this.b.get(class0);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    public static d of(String s) {
        return new d(s, Collections.emptyMap());
    }

    @Override
    public String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + "}";
    }
}

