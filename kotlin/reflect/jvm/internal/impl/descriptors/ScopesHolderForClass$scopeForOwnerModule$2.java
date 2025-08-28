package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.a;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

final class ScopesHolderForClass.scopeForOwnerModule.2 extends Lambda implements a {
    public ScopesHolderForClass.scopeForOwnerModule.2(ScopesHolderForClass scopesHolderForClass0) {
        ScopesHolderForClass.this = scopesHolderForClass0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final o invoke() {
        return (o)ScopesHolderForClass.access$getScopeFactory$p(ScopesHolderForClass.this).invoke(ScopesHolderForClass.access$getKotlinTypeRefinerForOwnerModule$p(ScopesHolderForClass.this));
    }
}

