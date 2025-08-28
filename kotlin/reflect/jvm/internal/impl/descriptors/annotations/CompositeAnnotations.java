package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import U7.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public final class CompositeAnnotations implements i {
    public final List b;

    public CompositeAnnotations(List list0) {
        A.checkNotNullParameter(list0, "delegates");
        super();
        this.b = list0;
    }

    public CompositeAnnotations(i[] arr_i) {
        A.checkNotNullParameter(arr_i, "delegates");
        this(b0.toList(arr_i));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public d findAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return (d)SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(s0.asSequence(this.b), new l() {
            final kotlin.reflect.jvm.internal.impl.name.d $fqName;

            {
                this.$fqName = d0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final d invoke(i i0) {
                A.checkNotNullParameter(i0, "it");
                return i0.findAnnotation(this.$fqName);
            }
        }));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean hasAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        for(Object object0: s0.asSequence(this.b)) {
            if(((i)object0).hasAnnotation(d0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean isEmpty() {
        Iterable iterable0 = this.b;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(!((i)object0).isEmpty()) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override
    public Iterator iterator() {
        return SequencesKt___SequencesKt.flatMap(s0.asSequence(this.b), kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1.INSTANCE).iterator();

        final class kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final t invoke(i i0) {
                A.checkNotNullParameter(i0, "it");
                return s0.asSequence(i0);
            }
        }

    }
}

