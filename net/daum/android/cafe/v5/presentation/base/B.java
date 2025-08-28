package net.daum.android.cafe.v5.presentation.base;

import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.usecase.block.d;

public interface b {
    Object from(a arg1, net.daum.android.cafe.v5.domain.usecase.block.b arg2);

    static Object from$default(b b0, a a0, net.daum.android.cafe.v5.domain.usecase.block.b b1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: from");
        }
        if((v & 2) != 0) {
            b1 = d.INSTANCE;
        }
        return b0.from(a0, b1);
    }
}

