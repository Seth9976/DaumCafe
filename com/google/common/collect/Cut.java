package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.NoSuchElementException;

abstract class Cut implements Serializable, Comparable {
    static final class AboveAll extends Cut {
        private static final AboveAll INSTANCE;
        private static final long serialVersionUID;

        static {
            AboveAll.INSTANCE = new AboveAll();
        }

        private AboveAll() {
            super("");
        }

        public static AboveAll access$100() {
            return AboveAll.INSTANCE;
        }

        @Override  // com.google.common.collect.Cut
        public int compareTo(Cut cut0) {
            return cut0 == this ? 0 : 1;
        }

        @Override  // com.google.common.collect.Cut
        public int compareTo(Object object0) {
            return this.compareTo(((Cut)object0));
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsLowerBound(StringBuilder stringBuilder0) {
            throw new AssertionError();
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsUpperBound(StringBuilder stringBuilder0) {
            stringBuilder0.append("+∞)");
        }

        @Override  // com.google.common.collect.Cut
        public Comparable endpoint() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override  // com.google.common.collect.Cut
        public Comparable greatestValueBelow(J0 j00) {
            return j00.maxValue();
        }

        @Override  // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override  // com.google.common.collect.Cut
        public boolean isLessThan(Comparable comparable0) {
            return false;
        }

        @Override  // com.google.common.collect.Cut
        public Comparable leastValueAbove(J0 j00) {
            throw new AssertionError();
        }

        private Object readResolve() {
            return AboveAll.INSTANCE;
        }

        @Override
        public String toString() {
            return "+∞";
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsLowerBound() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsUpperBound() {
            throw new IllegalStateException();
        }

        @Override  // com.google.common.collect.Cut
        public Cut withLowerBoundType(BoundType boundType0, J0 j00) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override  // com.google.common.collect.Cut
        public Cut withUpperBoundType(BoundType boundType0, J0 j00) {
            throw new IllegalStateException();
        }
    }

    static final class AboveValue extends Cut {
        private static final long serialVersionUID;

        public AboveValue(Comparable comparable0) {
            super(((Comparable)j0.checkNotNull(comparable0)));
        }

        @Override  // com.google.common.collect.Cut
        public Cut canonical(J0 j00) {
            Comparable comparable0 = this.leastValueAbove(j00);
            return comparable0 == null ? Cut.aboveAll() : Cut.belowValue(comparable0);
        }

        @Override  // com.google.common.collect.Cut
        public int compareTo(Object object0) {
            return super.compareTo(((Cut)object0));
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsLowerBound(StringBuilder stringBuilder0) {
            stringBuilder0.append('(');
            stringBuilder0.append(this.endpoint);
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsUpperBound(StringBuilder stringBuilder0) {
            stringBuilder0.append(this.endpoint);
            stringBuilder0.append(']');
        }

        @Override  // com.google.common.collect.Cut
        public Comparable greatestValueBelow(J0 j00) {
            return this.endpoint;
        }

        @Override  // com.google.common.collect.Cut
        public int hashCode() {
            return ~this.endpoint.hashCode();
        }

        @Override  // com.google.common.collect.Cut
        public boolean isLessThan(Comparable comparable0) {
            return Range.compareOrThrow(this.endpoint, comparable0) < 0;
        }

        @Override  // com.google.common.collect.Cut
        public Comparable leastValueAbove(J0 j00) {
            return j00.next(this.endpoint);
        }

        @Override
        public String toString() {
            String s = String.valueOf(this.endpoint);
            return a.i(s.length() + 2, "/", s, "\\");
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsLowerBound() {
            return BoundType.OPEN;
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsUpperBound() {
            return BoundType.CLOSED;
        }

        @Override  // com.google.common.collect.Cut
        public Cut withLowerBoundType(BoundType boundType0, J0 j00) {
            switch(E0.a[boundType0.ordinal()]) {
                case 1: {
                    Comparable comparable0 = j00.next(this.endpoint);
                    return comparable0 == null ? Cut.belowAll() : Cut.belowValue(comparable0);
                }
                case 2: {
                    return this;
                }
                default: {
                    throw new AssertionError();
                }
            }
        }

        @Override  // com.google.common.collect.Cut
        public Cut withUpperBoundType(BoundType boundType0, J0 j00) {
            switch(E0.a[boundType0.ordinal()]) {
                case 1: {
                    return this;
                }
                case 2: {
                    Comparable comparable0 = j00.next(this.endpoint);
                    return comparable0 == null ? Cut.aboveAll() : Cut.belowValue(comparable0);
                }
                default: {
                    throw new AssertionError();
                }
            }
        }
    }

    static final class BelowAll extends Cut {
        private static final BelowAll INSTANCE;
        private static final long serialVersionUID;

        static {
            BelowAll.INSTANCE = new BelowAll();
        }

        private BelowAll() {
            super("");
        }

        public static BelowAll access$000() {
            return BelowAll.INSTANCE;
        }

        @Override  // com.google.common.collect.Cut
        public Cut canonical(J0 j00) {
            try {
                return Cut.belowValue(j00.minValue());
            }
            catch(NoSuchElementException unused_ex) {
                return this;
            }
        }

        @Override  // com.google.common.collect.Cut
        public int compareTo(Cut cut0) {
            return cut0 == this ? 0 : -1;
        }

        @Override  // com.google.common.collect.Cut
        public int compareTo(Object object0) {
            return this.compareTo(((Cut)object0));
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsLowerBound(StringBuilder stringBuilder0) {
            stringBuilder0.append("(-∞");
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsUpperBound(StringBuilder stringBuilder0) {
            throw new AssertionError();
        }

        @Override  // com.google.common.collect.Cut
        public Comparable endpoint() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override  // com.google.common.collect.Cut
        public Comparable greatestValueBelow(J0 j00) {
            throw new AssertionError();
        }

        @Override  // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override  // com.google.common.collect.Cut
        public boolean isLessThan(Comparable comparable0) {
            return true;
        }

        @Override  // com.google.common.collect.Cut
        public Comparable leastValueAbove(J0 j00) {
            return j00.minValue();
        }

        private Object readResolve() {
            return BelowAll.INSTANCE;
        }

        @Override
        public String toString() {
            return "-∞";
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsLowerBound() {
            throw new IllegalStateException();
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsUpperBound() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override  // com.google.common.collect.Cut
        public Cut withLowerBoundType(BoundType boundType0, J0 j00) {
            throw new IllegalStateException();
        }

        @Override  // com.google.common.collect.Cut
        public Cut withUpperBoundType(BoundType boundType0, J0 j00) {
            throw new AssertionError("this statement should be unreachable");
        }
    }

    static final class BelowValue extends Cut {
        private static final long serialVersionUID;

        public BelowValue(Comparable comparable0) {
            super(((Comparable)j0.checkNotNull(comparable0)));
        }

        @Override  // com.google.common.collect.Cut
        public int compareTo(Object object0) {
            return super.compareTo(((Cut)object0));
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsLowerBound(StringBuilder stringBuilder0) {
            stringBuilder0.append('[');
            stringBuilder0.append(this.endpoint);
        }

        @Override  // com.google.common.collect.Cut
        public void describeAsUpperBound(StringBuilder stringBuilder0) {
            stringBuilder0.append(this.endpoint);
            stringBuilder0.append(')');
        }

        @Override  // com.google.common.collect.Cut
        public Comparable greatestValueBelow(J0 j00) {
            return j00.previous(this.endpoint);
        }

        @Override  // com.google.common.collect.Cut
        public int hashCode() {
            return this.endpoint.hashCode();
        }

        @Override  // com.google.common.collect.Cut
        public boolean isLessThan(Comparable comparable0) {
            return Range.compareOrThrow(this.endpoint, comparable0) <= 0;
        }

        @Override  // com.google.common.collect.Cut
        public Comparable leastValueAbove(J0 j00) {
            return this.endpoint;
        }

        @Override
        public String toString() {
            String s = String.valueOf(this.endpoint);
            return a.i(s.length() + 2, "\\", s, "/");
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsLowerBound() {
            return BoundType.CLOSED;
        }

        @Override  // com.google.common.collect.Cut
        public BoundType typeAsUpperBound() {
            return BoundType.OPEN;
        }

        @Override  // com.google.common.collect.Cut
        public Cut withLowerBoundType(BoundType boundType0, J0 j00) {
            switch(E0.a[boundType0.ordinal()]) {
                case 1: {
                    return this;
                }
                case 2: {
                    Comparable comparable0 = j00.previous(this.endpoint);
                    return comparable0 == null ? Cut.belowAll() : new AboveValue(comparable0);
                }
                default: {
                    throw new AssertionError();
                }
            }
        }

        @Override  // com.google.common.collect.Cut
        public Cut withUpperBoundType(BoundType boundType0, J0 j00) {
            switch(E0.a[boundType0.ordinal()]) {
                case 1: {
                    Comparable comparable0 = j00.previous(this.endpoint);
                    return comparable0 == null ? Cut.aboveAll() : new AboveValue(comparable0);
                }
                case 2: {
                    return this;
                }
                default: {
                    throw new AssertionError();
                }
            }
        }
    }

    final Comparable endpoint;
    private static final long serialVersionUID;

    public Cut(Comparable comparable0) {
        super();
        this.endpoint = comparable0;
    }

    public static Cut aboveAll() {
        return AboveAll.access$100();
    }

    public static Cut aboveValue(Comparable comparable0) {
        return new AboveValue(comparable0);
    }

    public static Cut belowAll() {
        return BelowAll.access$000();
    }

    public static Cut belowValue(Comparable comparable0) {
        return new BelowValue(comparable0);
    }

    public Cut canonical(J0 j00) {
        return this;
    }

    public int compareTo(Cut cut0) {
        if(cut0 == Cut.belowAll()) {
            return 1;
        }
        if(cut0 == Cut.aboveAll()) {
            return -1;
        }
        int v = Range.compareOrThrow(this.endpoint, cut0.endpoint);
        return v == 0 ? com.google.common.primitives.a.compare(this instanceof AboveValue, cut0 instanceof AboveValue) : v;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Cut)object0));
    }

    public abstract void describeAsLowerBound(StringBuilder arg1);

    public abstract void describeAsUpperBound(StringBuilder arg1);

    public Comparable endpoint() {
        return this.endpoint;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof Cut) {
            Cut cut0 = (Cut)object0;
            try {
                if(this.compareTo(cut0) == 0) {
                    return true;
                }
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return false;
    }

    public abstract Comparable greatestValueBelow(J0 arg1);

    @Override
    public abstract int hashCode();

    public abstract boolean isLessThan(Comparable arg1);

    public abstract Comparable leastValueAbove(J0 arg1);

    public abstract BoundType typeAsLowerBound();

    public abstract BoundType typeAsUpperBound();

    public abstract Cut withLowerBoundType(BoundType arg1, J0 arg2);

    public abstract Cut withUpperBoundType(BoundType arg1, J0 arg2);
}

