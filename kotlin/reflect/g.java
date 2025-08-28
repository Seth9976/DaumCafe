package kotlin.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import kotlin.NotImplementedError;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;

public final class G implements TypeVariable, F {
    public final B b;

    public G(B b0) {
        A.checkNotNullParameter(b0, "typeParameter");
        super();
        this.b = b0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof TypeVariable && A.areEqual(this.getName(), ((TypeVariable)object0).getName()) && A.areEqual(this.getGenericDeclaration(), ((TypeVariable)object0).getGenericDeclaration());
    }

    public final Annotation getAnnotation(Class class0) {
        A.checkNotNullParameter(class0, "annotationClass");
        return null;
    }

    public final Annotation[] getAnnotations() {
        return new Annotation[0];
    }

    @Override
    public Type[] getBounds() {
        Iterable iterable0 = this.b.getUpperBounds();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(I.access$computeJavaType(((kotlin.reflect.A)object0), true));
        }
        return (Type[])arrayList0.toArray(new Type[0]);
    }

    public final Annotation[] getDeclaredAnnotations() {
        return new Annotation[0];
    }

    @Override
    public GenericDeclaration getGenericDeclaration() {
        throw new NotImplementedError("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.b));
    }

    @Override
    public String getName() {
        return this.b.getName();
    }

    @Override  // kotlin.reflect.F
    public String getTypeName() {
        return this.getName();
    }

    @Override
    public int hashCode() {
        return this.getName().hashCode() ^ this.getGenericDeclaration().hashCode();
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}

