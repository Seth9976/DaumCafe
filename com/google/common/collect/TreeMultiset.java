package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;

public final class TreeMultiset extends Q implements Serializable {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    static abstract class Aggregate extends Enum {
        private static final Aggregate[] $VALUES;
        public static final enum Aggregate DISTINCT;
        public static final enum Aggregate SIZE;

        private static Aggregate[] $values() [...] // Inlined contents

        static {
            Aggregate.SIZE = new Aggregate("SIZE", 0) {
                {
                    super(s, v, null);
                }

                @Override  // com.google.common.collect.TreeMultiset$Aggregate
                public int nodeAggregate(q7 q70) {
                    return q70.b;
                }

                @Override  // com.google.common.collect.TreeMultiset$Aggregate
                public long treeAggregate(q7 q70) {
                    return q70 == null ? 0L : q70.d;
                }
            };
            Aggregate.DISTINCT = new Aggregate("DISTINCT", 1) {
                {
                    super(s, v, null);
                }

                @Override  // com.google.common.collect.TreeMultiset$Aggregate
                public int nodeAggregate(q7 q70) {
                    return 1;
                }

                @Override  // com.google.common.collect.TreeMultiset$Aggregate
                public long treeAggregate(q7 q70) {
                    return q70 == null ? 0L : ((long)q70.c);
                }
            };
            Aggregate.$VALUES = new Aggregate[]{Aggregate.SIZE, Aggregate.DISTINCT};
        }

        private Aggregate(String s, int v) {
            super(s, v);
        }

        public Aggregate(String s, int v, m7 m70) {
            this(s, v);
        }

        public abstract int nodeAggregate(q7 arg1);

        public abstract long treeAggregate(q7 arg1);

        public static Aggregate valueOf(String s) {
            return (Aggregate)Enum.valueOf(Aggregate.class, s);
        }

        public static Aggregate[] values() {
            return (Aggregate[])Aggregate.$VALUES.clone();
        }
    }

    private final transient q7 header;
    private final transient GeneralRange range;
    private final transient r7 rootReference;
    private static final long serialVersionUID = 1L;

    public TreeMultiset(r7 r70, GeneralRange generalRange0, q7 q70) {
        super(generalRange0.comparator());
        this.rootReference = r70;
        this.range = generalRange0;
        this.header = q70;
    }

    public TreeMultiset(Comparator comparator0) {
        super(comparator0);
        this.range = GeneralRange.all(comparator0);
        q7 q70 = new q7();
        this.header = q70;
        TreeMultiset.successor(q70, q70);
        this.rootReference = new r7();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.collect.K, com.google.common.collect.s6
    public int add(Object object0, int v) {
        V6.f(v, "occurrences");
        if(v == 0) {
            return this.count(object0);
        }
        j0.checkArgument(this.range.contains(object0));
        q7 q70 = (q7)this.rootReference.get();
        if(q70 == null) {
            this.comparator().compare(object0, object0);
            q7 q71 = new q7(object0, v);
            TreeMultiset.successor(this.header, q71, this.header);
            this.rootReference.checkAndSet(null, q71);
            return 0;
        }
        int[] arr_v = new int[1];
        q7 q72 = q70.a(this.comparator(), object0, v, arr_v);
        this.rootReference.checkAndSet(q70, q72);
        return arr_v[0];
    }

    private long aggregateAboveRange(Aggregate treeMultiset$Aggregate0, q7 q70) {
        if(q70 == null) {
            return 0L;
        }
        int v = this.comparator().compare(this.range.getUpperEndpoint(), q70.a);
        if(v > 0) {
            return this.aggregateAboveRange(treeMultiset$Aggregate0, q70.g);
        }
        if(v == 0) {
            switch(p7.a[this.range.getUpperBoundType().ordinal()]) {
                case 1: {
                    return ((long)treeMultiset$Aggregate0.nodeAggregate(q70)) + treeMultiset$Aggregate0.treeAggregate(q70.g);
                }
                case 2: {
                    return treeMultiset$Aggregate0.treeAggregate(q70.g);
                }
                default: {
                    throw new AssertionError();
                }
            }
        }
        return treeMultiset$Aggregate0.treeAggregate(q70.g) + ((long)treeMultiset$Aggregate0.nodeAggregate(q70)) + this.aggregateAboveRange(treeMultiset$Aggregate0, q70.f);
    }

    private long aggregateBelowRange(Aggregate treeMultiset$Aggregate0, q7 q70) {
        if(q70 == null) {
            return 0L;
        }
        int v = this.comparator().compare(this.range.getLowerEndpoint(), q70.a);
        if(v < 0) {
            return this.aggregateBelowRange(treeMultiset$Aggregate0, q70.f);
        }
        if(v == 0) {
            switch(p7.a[this.range.getLowerBoundType().ordinal()]) {
                case 1: {
                    return ((long)treeMultiset$Aggregate0.nodeAggregate(q70)) + treeMultiset$Aggregate0.treeAggregate(q70.f);
                }
                case 2: {
                    return treeMultiset$Aggregate0.treeAggregate(q70.f);
                }
                default: {
                    throw new AssertionError();
                }
            }
        }
        return treeMultiset$Aggregate0.treeAggregate(q70.f) + ((long)treeMultiset$Aggregate0.nodeAggregate(q70)) + this.aggregateBelowRange(treeMultiset$Aggregate0, q70.g);
    }

    private long aggregateForEntries(Aggregate treeMultiset$Aggregate0) {
        q7 q70 = (q7)this.rootReference.get();
        long v = treeMultiset$Aggregate0.treeAggregate(q70);
        if(this.range.hasLowerBound()) {
            v -= this.aggregateBelowRange(treeMultiset$Aggregate0, q70);
        }
        return this.range.hasUpperBound() ? v - this.aggregateAboveRange(treeMultiset$Aggregate0, q70) : v;
    }

    @Override  // com.google.common.collect.K
    public void clear() {
        q7 q71;
        if(!this.range.hasLowerBound() && !this.range.hasUpperBound()) {
            q7 q70 = this.header.i;
            Objects.requireNonNull(q70);
            while(true) {
                q71 = this.header;
                if(q70 == q71) {
                    break;
                }
                q7 q72 = q70.i;
                Objects.requireNonNull(q72);
                q70.b = 0;
                q70.f = null;
                q70.g = null;
                q70.h = null;
                q70.i = null;
                q70 = q72;
            }
            TreeMultiset.successor(q71, q71);
            this.rootReference.a = null;
            return;
        }
        S2.b(this.entryIterator());
    }

    @Override  // com.google.common.collect.Q
    public Comparator comparator() {
        return super.comparator();
    }

    @Override  // com.google.common.collect.K, com.google.common.collect.s6
    public boolean contains(Object object0) {
        return super.contains(object0);
    }

    @Override  // com.google.common.collect.Q
    public int count(Object object0) {
        try {
            q7 q70 = (q7)this.rootReference.get();
            return !this.range.contains(object0) || q70 == null ? 0 : q70.e(this.comparator(), object0);
        }
        catch(ClassCastException | NullPointerException unused_ex) {
        }
        return 0;
    }

    public static TreeMultiset create() {
        return new TreeMultiset(H5.natural());
    }

    public static TreeMultiset create(Iterable iterable0) {
        TreeMultiset treeMultiset0 = TreeMultiset.create();
        D2.addAll(treeMultiset0, iterable0);
        return treeMultiset0;
    }

    public static TreeMultiset create(Comparator comparator0) {
        return comparator0 == null ? new TreeMultiset(H5.natural()) : new TreeMultiset(comparator0);
    }

    @Override  // com.google.common.collect.Q
    public Iterator descendingEntryIterator() {
        return new o7(this);
    }

    @Override  // com.google.common.collect.Q
    public s6 descendingMultiset() {
        return super.descendingMultiset();
    }

    public static int distinctElements(q7 q70) {
        return q70 == null ? 0 : q70.c;
    }

    @Override  // com.google.common.collect.K
    public int distinctElements() {
        return l.saturatedCast(this.aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override  // com.google.common.collect.K
    public Iterator elementIterator() {
        return new S(this.entryIterator(), 3);
    }

    @Override  // com.google.common.collect.Q
    public NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override  // com.google.common.collect.K
    public Iterator entryIterator() {
        return new n7(this);
    }

    @Override  // com.google.common.collect.K, com.google.common.collect.s6
    public Set entrySet() {
        return super.entrySet();
    }

    @Override  // com.google.common.collect.Q
    public i5 firstEntry() {
        return super.firstEntry();
    }

    private q7 firstNode() {
        q7 q71;
        q7 q70 = (q7)this.rootReference.get();
        if(q70 == null) {
            return null;
        }
        if(this.range.hasLowerBound()) {
            Object object0 = this.range.getLowerEndpoint();
            q71 = q70.d(this.comparator(), object0);
            if(q71 == null) {
                return null;
            }
            if(this.range.getLowerBoundType() == BoundType.OPEN && this.comparator().compare(object0, q71.a) == 0) {
                q71 = q71.i;
                Objects.requireNonNull(q71);
                return q71 == this.header || !this.range.contains(q71.a) ? null : q71;
            }
        }
        else {
            q71 = this.header.i;
            Objects.requireNonNull(q71);
        }
        return q71 == this.header || !this.range.contains(q71.a) ? null : q71;
    }

    @Override  // com.google.common.collect.Q
    public s6 headMultiset(Object object0, BoundType boundType0) {
        GeneralRange generalRange0 = GeneralRange.upTo(this.comparator(), object0, boundType0);
        GeneralRange generalRange1 = this.range.intersect(generalRange0);
        return new TreeMultiset(this.rootReference, generalRange1, this.header);
    }

    @Override  // com.google.common.collect.K
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.s6, com.google.common.collect.j5
    public Iterator iterator() {
        return y5.c(this);
    }

    @Override  // com.google.common.collect.Q
    public i5 lastEntry() {
        return super.lastEntry();
    }

    private q7 lastNode() {
        q7 q71;
        q7 q70 = (q7)this.rootReference.get();
        if(q70 == null) {
            return null;
        }
        if(this.range.hasUpperBound()) {
            Object object0 = this.range.getUpperEndpoint();
            q71 = q70.g(this.comparator(), object0);
            if(q71 == null) {
                return null;
            }
            if(this.range.getUpperBoundType() == BoundType.OPEN && this.comparator().compare(object0, q71.a) == 0) {
                q71 = q71.h;
                Objects.requireNonNull(q71);
                return q71 == this.header || !this.range.contains(q71.a) ? null : q71;
            }
        }
        else {
            q71 = this.header.h;
            Objects.requireNonNull(q71);
        }
        return q71 == this.header || !this.range.contains(q71.a) ? null : q71;
    }

    @Override  // com.google.common.collect.Q
    public i5 pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override  // com.google.common.collect.Q
    public i5 pollLastEntry() {
        return super.pollLastEntry();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        Comparator comparator0 = (Comparator)objectInputStream0.readObject();
        V6.l(Q.class, "comparator").d(this, comparator0);
        V6.l(TreeMultiset.class, "range").d(this, GeneralRange.all(comparator0));
        V6.l(TreeMultiset.class, "rootReference").d(this, new r7());  // 初始化器: Ljava/lang/Object;-><init>()V
        q7 q70 = new q7();
        V6.l(TreeMultiset.class, "header").d(this, q70);
        TreeMultiset.successor(q70, q70);
        V6.r(this, objectInputStream0, objectInputStream0.readInt());
    }

    @Override  // com.google.common.collect.K, com.google.common.collect.s6
    public int remove(Object object0, int v) {
        q7 q71;
        V6.f(v, "occurrences");
        if(v == 0) {
            return this.count(object0);
        }
        q7 q70 = (q7)this.rootReference.get();
        int[] arr_v = new int[1];
        try {
            if(this.range.contains(object0) && q70 != null) {
                q71 = q70.k(this.comparator(), object0, v, arr_v);
                goto label_9;
            }
        }
        catch(ClassCastException | NullPointerException unused_ex) {
        }
        return 0;
    label_9:
        this.rootReference.checkAndSet(q70, q71);
        return arr_v[0];
    }

    @Override  // com.google.common.collect.K, com.google.common.collect.s6
    public int setCount(Object object0, int v) {
        V6.f(v, "count");
        boolean z = true;
        if(!this.range.contains(object0)) {
            if(v != 0) {
                z = false;
            }
            j0.checkArgument(z);
            return 0;
        }
        q7 q70 = (q7)this.rootReference.get();
        if(q70 == null) {
            if(v > 0) {
                this.add(object0, v);
            }
            return 0;
        }
        int[] arr_v = new int[1];
        q7 q71 = q70.q(this.comparator(), object0, v, arr_v);
        this.rootReference.checkAndSet(q70, q71);
        return arr_v[0];
    }

    @Override  // com.google.common.collect.K, com.google.common.collect.s6
    public boolean setCount(Object object0, int v, int v1) {
        V6.f(v1, "newCount");
        V6.f(v, "oldCount");
        j0.checkArgument(this.range.contains(object0));
        q7 q70 = (q7)this.rootReference.get();
        if(q70 == null) {
            if(v == 0) {
                if(v1 > 0) {
                    this.add(object0, v1);
                }
                return true;
            }
            return false;
        }
        int[] arr_v = new int[1];
        q7 q71 = q70.p(this.comparator(), object0, v, v1, arr_v);
        this.rootReference.checkAndSet(q70, q71);
        return arr_v[0] == v;
    }

    @Override  // com.google.common.collect.s6, com.google.common.collect.j5
    public int size() {
        return l.saturatedCast(this.aggregateForEntries(Aggregate.SIZE));
    }

    @Override  // com.google.common.collect.Q
    public s6 subMultiset(Object object0, BoundType boundType0, Object object1, BoundType boundType1) {
        return super.subMultiset(object0, boundType0, object1, boundType1);
    }

    private static void successor(q7 q70, q7 q71) {
        q70.i = q71;
        q71.h = q70;
    }

    private static void successor(q7 q70, q7 q71, q7 q72) {
        TreeMultiset.successor(q70, q71);
        TreeMultiset.successor(q71, q72);
    }

    @Override  // com.google.common.collect.Q
    public s6 tailMultiset(Object object0, BoundType boundType0) {
        GeneralRange generalRange0 = GeneralRange.downTo(this.comparator(), object0, boundType0);
        GeneralRange generalRange1 = this.range.intersect(generalRange0);
        return new TreeMultiset(this.rootReference, generalRange1, this.header);
    }

    private i5 wrapEntry(q7 q70) {
        return new m7(this, q70);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.elementSet().comparator());
        V6.A(this, objectOutputStream0);
    }
}

