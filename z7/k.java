package Z7;

import kotlin.jvm.internal.A;

public final class k implements z {
    public final Comparable b;
    public final Comparable c;

    public k(Comparable comparable0, Comparable comparable1) {
        A.checkNotNullParameter(comparable0, "start");
        A.checkNotNullParameter(comparable1, "endExclusive");
        super();
        this.b = comparable0;
        this.c = comparable1;
    }

    @Override  // Z7.z
    public boolean contains(Comparable comparable0) {
        return y.contains(this, comparable0);
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof k && (this.isEmpty() && ((k)object0).isEmpty() || A.areEqual(this.getStart(), ((k)object0).getStart()) && A.areEqual(this.getEndExclusive(), ((k)object0).getEndExclusive()));
    }

    @Override  // Z7.z
    public Comparable getEndExclusive() {
        return this.c;
    }

    @Override  // Z7.z
    public Comparable getStart() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : this.getStart().hashCode() * 0x1F + this.getEndExclusive().hashCode();
    }

    @Override  // Z7.z
    public boolean isEmpty() {
        return y.isEmpty(this);
    }

    @Override
    public String toString() {
        return this.getStart() + "..<" + this.getEndExclusive();
    }
}

