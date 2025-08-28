package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.h;

public class FunctionReference extends CallableReference implements w, h {
    private final int arity;
    private final int flags;

    public FunctionReference(int v) {
        this(v, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    public FunctionReference(int v, Object object0) {
        this(v, object0, null, null, null, 0);
    }

    public FunctionReference(int v, Object object0, Class class0, String s, String s1, int v1) {
        super(object0, class0, s, s1, (v1 & 1) == 1);
        this.arity = v;
        this.flags = v1 >> 1;
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return G.function(this);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof FunctionReference) {
            return this.getName().equals(((FunctionReference)object0).getName()) && this.getSignature().equals(((FunctionReference)object0).getSignature()) && this.flags == ((FunctionReference)object0).flags && this.arity == ((FunctionReference)object0).arity && A.areEqual(this.getBoundReceiver(), ((FunctionReference)object0).getBoundReceiver()) && A.areEqual(this.getOwner(), ((FunctionReference)object0).getOwner());
        }
        return object0 instanceof h ? object0.equals(this.compute()) : false;
    }

    @Override  // kotlin.jvm.internal.w
    public int getArity() {
        return this.arity;
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public c getReflected() {
        return this.getReflected();
    }

    public h getReflected() {
        return (h)super.getReflected();
    }

    @Override
    public int hashCode() {
        int v = this.getOwner() == null ? 0 : this.getOwner().hashCode() * 0x1F;
        int v1 = this.getName().hashCode();
        return this.getSignature().hashCode() + (v1 + v) * 0x1F;
    }

    @Override  // kotlin.reflect.h
    public boolean isExternal() {
        return this.getReflected().isExternal();
    }

    @Override  // kotlin.reflect.h
    public boolean isInfix() {
        return this.getReflected().isInfix();
    }

    @Override  // kotlin.reflect.h
    public boolean isInline() {
        return this.getReflected().isInline();
    }

    @Override  // kotlin.reflect.h
    public boolean isOperator() {
        return this.getReflected().isOperator();
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
    public boolean isSuspend() {
        return this.getReflected().isSuspend();
    }

    @Override
    public String toString() {
        c c0 = this.compute();
        if(c0 != this) {
            return c0.toString();
        }
        return "<init>".equals(this.getName()) ? "constructor (Kotlin reflection is not available)" : "function " + this.getName() + " (Kotlin reflection is not available)";
    }
}

