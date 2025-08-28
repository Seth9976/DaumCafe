package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import U7.a;
import i8.u;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;

final class LazyJavaPackageFragmentProvider.getPackageFragment.1 extends Lambda implements a {
    final u $jPackage;

    public LazyJavaPackageFragmentProvider.getPackageFragment.1(f f0, u u0) {
        f.this = f0;
        this.$jPackage = u0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final LazyJavaPackageFragment invoke() {
        return new LazyJavaPackageFragment(f.access$getC$p(f.this), this.$jPackage);
    }
}

