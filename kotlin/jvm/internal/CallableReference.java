package kotlin.jvm.internal;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.A;
import kotlin.reflect.KVisibility;
import kotlin.reflect.c;
import kotlin.reflect.g;

public abstract class CallableReference implements Serializable, c {
    static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE;

        static {
            NoReceiver.INSTANCE = new NoReceiver();
        }

        private NoReceiver() {
            super();
        }

        public static NoReceiver access$000() {
            return NoReceiver.INSTANCE;
        }

        private Object readResolve() {
            return NoReceiver.INSTANCE;
        }
    }

    public static final Object NO_RECEIVER;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient c reflected;
    private final String signature;

    static {
        CallableReference.NO_RECEIVER = NoReceiver.access$000();
    }

    public CallableReference() {
        this(CallableReference.NO_RECEIVER);
    }

    public CallableReference(Object object0) {
        this(object0, null, null, null, false);
    }

    public CallableReference(Object object0, Class class0, String s, String s1, boolean z) {
        super();
        this.receiver = object0;
        this.owner = class0;
        this.name = s;
        this.signature = s1;
        this.isTopLevel = z;
    }

    @Override  // kotlin.reflect.c
    public Object call(Object[] arr_object) {
        return this.getReflected().call(arr_object);
    }

    @Override  // kotlin.reflect.c
    public Object callBy(Map map0) {
        return this.getReflected().callBy(map0);
    }

    public c compute() {
        c c0 = this.reflected;
        if(c0 == null) {
            c0 = this.computeReflected();
            this.reflected = c0;
        }
        return c0;
    }

    public abstract c computeReflected();

    @Override  // kotlin.reflect.c
    public List getAnnotations() {
        return this.getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override  // kotlin.reflect.c
    public String getName() {
        return this.name;
    }

    public g getOwner() {
        Class class0 = this.owner;
        if(class0 == null) {
            return null;
        }
        return this.isTopLevel ? G.getOrCreateKotlinPackage(class0) : G.getOrCreateKotlinClass(class0);
    }

    @Override  // kotlin.reflect.c
    public List getParameters() {
        return this.getReflected().getParameters();
    }

    public c getReflected() {
        c c0 = this.compute();
        if(c0 == this) {
            throw new KotlinReflectionNotSupportedError();
        }
        return c0;
    }

    @Override  // kotlin.reflect.c
    public A getReturnType() {
        return this.getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override  // kotlin.reflect.c
    public List getTypeParameters() {
        return this.getReflected().getTypeParameters();
    }

    @Override  // kotlin.reflect.c
    public KVisibility getVisibility() {
        return this.getReflected().getVisibility();
    }

    @Override  // kotlin.reflect.c
    public boolean isAbstract() {
        return this.getReflected().isAbstract();
    }

    @Override  // kotlin.reflect.c
    public boolean isFinal() {
        return this.getReflected().isFinal();
    }

    @Override  // kotlin.reflect.c
    public boolean isOpen() {
        return this.getReflected().isOpen();
    }

    @Override  // kotlin.reflect.c
    public boolean isSuspend() {
        return this.getReflected().isSuspend();
    }
}

