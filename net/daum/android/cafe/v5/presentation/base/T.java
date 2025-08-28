package net.daum.android.cafe.v5.presentation.base;

import java.util.List;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;

public interface t extends e0 {
    @Override  // kotlinx.coroutines.flow.e0
    Object collect(i arg1, d arg2);

    @Override  // kotlinx.coroutines.flow.e0
    List getReplayCache();

    @Override  // kotlinx.coroutines.flow.e0
    Object getValue();
}

