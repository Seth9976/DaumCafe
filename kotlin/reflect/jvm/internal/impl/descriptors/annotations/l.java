package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class l implements i {
    public final i b;
    public final boolean c;
    public final U7.l d;

    public l(i i0, U7.l l0) {
        A.checkNotNullParameter(i0, "delegate");
        A.checkNotNullParameter(l0, "fqNameFilter");
        this(i0, false, l0);
    }

    public l(i i0, boolean z, U7.l l0) {
        A.checkNotNullParameter(i0, "delegate");
        A.checkNotNullParameter(l0, "fqNameFilter");
        super();
        this.b = i0;
        this.c = z;
        this.d = l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public d findAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return ((Boolean)this.d.invoke(d0)).booleanValue() ? this.b.findAnnotation(d0) : null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean hasAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return ((Boolean)this.d.invoke(d0)).booleanValue() ? this.b.hasAnnotation(d0) : false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean isEmpty() {
        i i0 = this.b;
        if(!(i0 instanceof Collection) || !((Collection)i0).isEmpty()) {
            for(Object object0: i0) {
                kotlin.reflect.jvm.internal.impl.name.d d0 = ((d)object0).getFqName();
                if(d0 != null && ((Boolean)this.d.invoke(d0)).booleanValue()) {
                    return !this.c;
                }
                if(false) {
                    break;
                }
            }
        }
        return this.c;
    }

    @Override
    public Iterator iterator() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.b) {
            kotlin.reflect.jvm.internal.impl.name.d d0 = ((d)object0).getFqName();
            if(d0 != null && ((Boolean)this.d.invoke(d0)).booleanValue()) {
                arrayList0.add(object0);
            }
        }
        return arrayList0.iterator();
    }
}

