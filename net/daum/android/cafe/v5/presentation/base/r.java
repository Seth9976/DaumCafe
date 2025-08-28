package net.daum.android.cafe.v5.presentation.base;

import java.util.List;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.i;

public interface r extends U {
    @Override  // kotlinx.coroutines.flow.U
    Object collect(i arg1, d arg2);

    @Override  // kotlinx.coroutines.flow.U
    List getReplayCache();
}

