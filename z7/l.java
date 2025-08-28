package Z7;

import kotlin.jvm.internal.A;

public final class l implements j {
    public final Comparable b;
    public final Comparable c;

    public l(Comparable comparable0, Comparable comparable1) {
        A.checkNotNullParameter(comparable0, "start");
        A.checkNotNullParameter(comparable1, "endInclusive");
        super();
        this.b = comparable0;
        this.c = comparable1;
    }

    @Override  // Z7.j
    public boolean contains(Comparable comparable0) {
        return i.contains(this, comparable0);
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof l && (this.isEmpty() && ((l)object0).isEmpty() || A.areEqual(this.getStart(), ((l)object0).getStart()) && A.areEqual(this.getEndInclusive(), ((l)object0).getEndInclusive()));
    }

    @Override  // Z7.j
    public Comparable getEndInclusive() {
        return this.c;
    }

    @Override  // Z7.j
    public Comparable getStart() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : this.getStart().hashCode() * 0x1F + this.getEndInclusive().hashCode();
    }

    @Override  // Z7.j
    public boolean isEmpty() {
        return i.isEmpty(this);
    }

    @Override
    public String toString() {
        return this.getStart() + ".." + this.getEndInclusive();
    }
}

