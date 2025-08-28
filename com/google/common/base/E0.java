package com.google.common.base;

import java.util.Iterator;

public final class e0 extends b {
    public final Iterator d;

    public e0(f0 f00) {
        super();
        this.d = (Iterator)j0.checkNotNull(f00.b.iterator());
    }

    @Override  // com.google.common.base.b
    public final Object a() {
        while(true) {
            Iterator iterator0 = this.d;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            Optional optional0 = (Optional)object0;
            if(optional0.isPresent()) {
                return optional0.get();
            }
        }
        this.b = AbstractIterator.State.DONE;
        return null;
    }
}

