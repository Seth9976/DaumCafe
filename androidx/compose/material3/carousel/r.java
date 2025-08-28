package androidx.compose.material3.carousel;

import V7.a;
import Z7.B;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.UnaryOperator;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class r implements a, List {
    public static final int $stable;
    public static final q Companion;
    public final List b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public static final r h;

    static {
        r.Companion = new q(null);
        r.$stable = 8;
        r.h = new r(h0.emptyList());
    }

    public r(List list0) {
        super();
        int v2;
        this.b = list0;
        Iterator iterator0 = this.iterator();
        int v = 0;
        int v1;
        for(v1 = 0; true; ++v1) {
            v2 = -1;
            if(!iterator0.hasNext()) {
                v1 = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(((p)object0).isPivot()) {
                break;
            }
        }
        this.c = v1;
        int v3 = 0;
        Iterator iterator1 = this.iterator();
        while(true) {
            if(!iterator1.hasNext()) {
                v3 = -1;
                break;
            }
            Object object1 = iterator1.next();
            if(!((p)object1).isAnchor()) {
                break;
            }
            ++v3;
        }
        int v4 = -1;
        this.d = v3;
        ListIterator listIterator0 = this.listIterator(this.size());
        while(listIterator0.hasPrevious()) {
            if(!((p)listIterator0.previous()).isAnchor()) {
                v4 = listIterator0.nextIndex();
                break;
            }
        }
        this.e = v4;
        Iterator iterator2 = this.iterator();
        while(true) {
            if(!iterator2.hasNext()) {
                v = -1;
                break;
            }
            Object object2 = iterator2.next();
            if(((p)object2).isFocal()) {
                break;
            }
            ++v;
        }
        this.f = v;
        ListIterator listIterator1 = this.listIterator(this.size());
        while(listIterator1.hasPrevious()) {
            if(((p)listIterator1.previous()).isFocal()) {
                v2 = listIterator1.nextIndex();
                break;
            }
            if(false) {
                break;
            }
        }
        this.g = v2;
    }

    public static final r access$getEmpty$cp() {
        return r.h;
    }

    public void add(int v, p p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(p p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(p p0) {
        return this.b.contains(p0);
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof p ? this.contains(((p)object0)) : false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.b.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        if(this.size() != ((r)object0).size()) {
            return false;
        }
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!A.areEqual(((p)this.get(v1)), ((r)object0).get(v1))) {
                return false;
            }
        }
        return true;
    }

    public final int firstIndexAfterFocalRangeWithSize(float f) {
        int v = h0.getLastIndex(this);
        for(Object object0: new Z7.q(this.g, v)) {
            if(this.get(((Number)object0).intValue()).getSize() == f) {
                return ((Integer)object0) == null ? h0.getLastIndex(this) : ((int)(((Integer)object0)));
            }
            if(false) {
                break;
            }
        }
        return h0.getLastIndex(this);
    }

    public p get(int v) {
        return (p)this.b.get(v);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public final p getFirstFocal() {
        p p0 = (p)s0.getOrNull(this, this.f);
        if(p0 == null) {
            throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
        }
        return p0;
    }

    public final int getFirstFocalIndex() {
        return this.f;
    }

    public final p getFirstNonAnchor() {
        return this.get(this.d);
    }

    public final int getFirstNonAnchorIndex() {
        return this.d;
    }

    public final p getKeylineAfter(float f) {
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = this.get(v1);
            if(((p)object0).getUnadjustedOffset() >= f) {
                return ((p)object0) == null ? ((p)s0.last(this)) : ((p)object0);
            }
        }
        return (p)s0.last(this);
    }

    public final p getKeylineBefore(float f) {
        int v = this.size() - 1;
        if(v >= 0) {
            while(true) {
                p p0 = this.get(v);
                if(p0.getUnadjustedOffset() < f) {
                    return p0;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        return (p)s0.first(this);
    }

    public final p getLastFocal() {
        p p0 = (p)s0.getOrNull(this, this.g);
        if(p0 == null) {
            throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
        }
        return p0;
    }

    public final int getLastFocalIndex() {
        return this.g;
    }

    public final p getLastNonAnchor() {
        return this.get(this.e);
    }

    public final int getLastNonAnchorIndex() {
        return this.e;
    }

    public final p getPivot() {
        return this.get(this.c);
    }

    public final int getPivotIndex() {
        return this.c;
    }

    public int getSize() {
        return this.b.size();
    }

    @Override
    public int hashCode() {
        int v = this.size();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += ((p)this.get(v1)).hashCode() * 0x1F;
        }
        return v2;
    }

    public int indexOf(p p0) {
        return this.b.indexOf(p0);
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof p ? this.indexOf(((p)object0)) : -1;
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    public final boolean isFirstFocalItemAtStartOfContainer() {
        return this.getFirstFocal().getOffset() - this.getFirstFocal().getSize() / 2.0f >= 0.0f && A.areEqual(this.getFirstFocal(), this.getFirstNonAnchor());
    }

    public final boolean isLastFocalItemAtEndOfContainer(float f) {
        float f1 = this.getLastFocal().getOffset();
        return this.getLastFocal().getSize() / 2.0f + f1 <= f && A.areEqual(this.getLastFocal(), this.getLastNonAnchor());
    }

    @Override
    public Iterator iterator() {
        return this.b.iterator();
    }

    public final int lastIndexBeforeFocalRangeWithSize(float f) {
        for(Object object0: B.downTo(this.f - 1, 0)) {
            if(this.get(((Number)object0).intValue()).getSize() == f) {
                return ((Integer)object0) == null ? 0 : ((int)(((Integer)object0)));
            }
            if(false) {
                break;
            }
        }
        return 0;
    }

    public int lastIndexOf(p p0) {
        return this.b.lastIndexOf(p0);
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof p ? this.lastIndexOf(((p)object0)) : -1;
    }

    @Override
    public ListIterator listIterator() {
        return this.b.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.b.listIterator(v);
    }

    public p remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void replaceAll(UnaryOperator unaryOperator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public p set(int v, p p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object set(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public void sort(Comparator comparator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public List subList(int v, int v1) {
        return this.b.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return kotlin.jvm.internal.r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return kotlin.jvm.internal.r.toArray(this, arr_object);
    }
}

