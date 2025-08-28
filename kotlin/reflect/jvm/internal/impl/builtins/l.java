package kotlin.reflect.jvm.internal.impl.builtins;

import U7.a;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;

public final class l implements a {
    public final ModuleDescriptorImpl b;
    public final n c;

    public l(n n0, ModuleDescriptorImpl moduleDescriptorImpl0) {
        super();
        this.c = n0;
        this.b = moduleDescriptorImpl0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public Void invoke() {
        n n0 = this.c;
        ModuleDescriptorImpl moduleDescriptorImpl0 = this.b;
        if(n0.a != null) {
            throw new AssertionError("Built-ins module is already set: " + n0.a + " (attempting to reset to " + moduleDescriptorImpl0 + ")");
        }
        n0.a = moduleDescriptorImpl0;
        return null;
    }
}

