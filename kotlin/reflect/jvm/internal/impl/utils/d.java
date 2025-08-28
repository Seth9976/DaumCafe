package kotlin.reflect.jvm.internal.impl.utils;

import java.util.LinkedList;

public abstract class d extends c {
    public final LinkedList a;

    public d(LinkedList linkedList0) {
        super();
        this.a = linkedList0;
    }

    public Iterable result() {
        Iterable iterable0 = this.a;
        if(iterable0 == null) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler", "result"));
        }
        return iterable0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public Object result() {
        return this.result();
    }
}

