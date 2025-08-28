package com.google.common.hash;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.io.Serializable;

class Funnels.SequentialFunnel implements Funnel, Serializable {
    private final Funnel elementFunnel;

    public Funnels.SequentialFunnel(Funnel funnel0) {
        super();
        this.elementFunnel = (Funnel)j0.checkNotNull(funnel0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Funnels.SequentialFunnel ? this.elementFunnel.equals(((Funnels.SequentialFunnel)object0).elementFunnel) : false;
    }

    public void funnel(Iterable iterable0, U u0) {
        for(Object object0: iterable0) {
            this.elementFunnel.funnel(object0, u0);
        }
    }

    @Override  // com.google.common.hash.Funnel
    public void funnel(Object object0, U u0) {
        this.funnel(((Iterable)object0), u0);
    }

    @Override
    public int hashCode() {
        return Funnels.SequentialFunnel.class.hashCode() ^ this.elementFunnel.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.elementFunnel);
        return a.i(s.length() + 26, "Funnels.sequentialFunnel(", s, ")");
    }
}

