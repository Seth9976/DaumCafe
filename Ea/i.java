package ea;

import java.util.LinkedList;

public abstract class i {
    public final int a;
    public final LinkedList b;

    public i(int v) {
        super();
        this.a = v;
        this.b = new LinkedList();
    }

    public abstract Object a();

    public abstract Object b(Object arg1);

    public void given(Object object0) {
        if(object0 != null) {
            LinkedList linkedList0 = this.b;
            if(linkedList0.size() < this.a) {
                linkedList0.offer(object0);
            }
        }
    }

    public Object take() {
        return this.b.size() == 0 ? this.a() : this.b(this.b.poll());
    }
}

