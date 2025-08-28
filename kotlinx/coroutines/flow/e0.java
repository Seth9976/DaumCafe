package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.coroutines.d;

public interface e0 extends U {
    @Override  // kotlinx.coroutines.flow.U
    Object collect(i arg1, d arg2);

    @Override  // kotlinx.coroutines.flow.U
    List getReplayCache();

    Object getValue();
}

