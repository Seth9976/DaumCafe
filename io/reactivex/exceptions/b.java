package io.reactivex.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;

public final class b extends a {
    public final int a;
    public final Object b;

    public b(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // io.reactivex.exceptions.a
    public final void a(String s) {
        if(this.a != 0) {
            ((PrintWriter)this.b).println(s);
            return;
        }
        ((PrintStream)this.b).println(s);
    }
}

