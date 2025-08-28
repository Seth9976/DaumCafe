package kotlin.jvm.internal;

import androidx.compose.animation.j0;
import java.io.Serializable;
import kotlin.reflect.g;

public class AdaptedFunctionReference implements Serializable, w {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public AdaptedFunctionReference(int v, Class class0, String s, String s1, int v1) {
        this(v, CallableReference.NO_RECEIVER, class0, s, s1, v1);
    }

    public AdaptedFunctionReference(int v, Object object0, Class class0, String s, String s1, int v1) {
        super();
        this.receiver = object0;
        this.owner = class0;
        this.name = s;
        this.signature = s1;
        this.isTopLevel = (v1 & 1) == 1;
        this.arity = v;
        this.flags = v1 >> 1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof AdaptedFunctionReference ? this.isTopLevel == ((AdaptedFunctionReference)object0).isTopLevel && this.arity == ((AdaptedFunctionReference)object0).arity && this.flags == ((AdaptedFunctionReference)object0).flags && A.areEqual(this.receiver, ((AdaptedFunctionReference)object0).receiver) && A.areEqual(this.owner, ((AdaptedFunctionReference)object0).owner) && this.name.equals(((AdaptedFunctionReference)object0).name) && this.signature.equals(((AdaptedFunctionReference)object0).signature) : false;
    }

    @Override  // kotlin.jvm.internal.w
    public int getArity() {
        return this.arity;
    }

    public g getOwner() {
        Class class0 = this.owner;
        if(class0 == null) {
            return null;
        }
        return this.isTopLevel ? G.getOrCreateKotlinPackage(class0) : G.getOrCreateKotlinClass(class0);
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.receiver == null ? 0 : this.receiver.hashCode();
        Class class0 = this.owner;
        if(class0 != null) {
            v = class0.hashCode();
        }
        int v2 = j0.e(j0.e((v1 * 0x1F + v) * 0x1F, 0x1F, this.name), 0x1F, this.signature);
        return this.isTopLevel ? ((v2 + 0x4CF) * 0x1F + this.arity) * 0x1F + this.flags : ((v2 + 0x4D5) * 0x1F + this.arity) * 0x1F + this.flags;
    }

    @Override
    public String toString() {
        return G.renderLambdaToString(this);
    }
}

