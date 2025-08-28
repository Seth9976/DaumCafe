package kotlinx.coroutines.selects;

import U7.l;
import U7.p;
import kotlin.f;

public interface d {
    void invoke(e arg1, l arg2);

    void invoke(g arg1, p arg2);

    void invoke(i arg1, p arg2);

    void invoke(i arg1, Object arg2, p arg3);

    @f
    void onTimeout(long arg1, l arg2);
}

