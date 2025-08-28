package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public interface p extends h {
    @Override  // kotlinx.coroutines.flow.h
    Object collect(i arg1, d arg2);

    h fuse(m arg1, int arg2, BufferOverflow arg3);
}

