package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.s;
import kotlin.reflect.z;

public abstract class PropertyReference extends CallableReference implements z {
    private final boolean syntheticJavaProperty;

    public PropertyReference() {
        super();
        this.syntheticJavaProperty = false;
    }

    public PropertyReference(Object object0) {
        super(object0);
        this.syntheticJavaProperty = false;
    }

    public PropertyReference(Object object0, Class class0, String s, String s1, int v) {
        boolean z = false;
        super(object0, class0, s, s1, (v & 1) == 1);
        if((v & 2) == 2) {
            z = true;
        }
        this.syntheticJavaProperty = z;
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof PropertyReference) {
            return this.getOwner().equals(((PropertyReference)object0).getOwner()) && this.getName().equals(((PropertyReference)object0).getName()) && this.getSignature().equals(((PropertyReference)object0).getSignature()) && A.areEqual(this.getBoundReceiver(), ((PropertyReference)object0).getBoundReceiver());
        }
        return object0 instanceof z ? object0.equals(this.compute()) : false;
    }

    @Override  // kotlin.reflect.z
    public abstract s getGetter();

    @Override  // kotlin.jvm.internal.CallableReference
    public c getReflected() {
        return this.getReflected();
    }

    public z getReflected() {
        if(this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (z)super.getReflected();
    }

    @Override
    public int hashCode() {
        int v = this.getOwner().hashCode();
        int v1 = this.getName().hashCode();
        return this.getSignature().hashCode() + (v1 + v * 0x1F) * 0x1F;
    }

    @Override  // kotlin.reflect.z
    public boolean isConst() {
        return this.getReflected().isConst();
    }

    @Override  // kotlin.reflect.z
    public boolean isLateinit() {
        return this.getReflected().isLateinit();
    }

    @Override
    public String toString() {
        c c0 = this.compute();
        return c0 == this ? "property " + this.getName() + " (Kotlin reflection is not available)" : c0.toString();
    }
}

