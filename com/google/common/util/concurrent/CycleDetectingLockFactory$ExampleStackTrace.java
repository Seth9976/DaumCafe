package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;

class CycleDetectingLockFactory.ExampleStackTrace extends IllegalStateException {
    static final StackTraceElement[] EMPTY_STACK_TRACE;
    static final ImmutableSet EXCLUDED_CLASS_NAMES;

    static {
        CycleDetectingLockFactory.ExampleStackTrace.EMPTY_STACK_TRACE = new StackTraceElement[0];
        CycleDetectingLockFactory.ExampleStackTrace.EXCLUDED_CLASS_NAMES = ImmutableSet.of(G0.class.getName(), CycleDetectingLockFactory.ExampleStackTrace.class.getName(), D0.class.getName());
    }

    public CycleDetectingLockFactory.ExampleStackTrace(D0 d00, D0 d01) {
        super(d00.c + " -> " + d01.c);
        StackTraceElement[] arr_stackTraceElement = this.getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            String s = arr_stackTraceElement[v].getClassName();
            if(F0.class.getName().equals(s)) {
                this.setStackTrace(CycleDetectingLockFactory.ExampleStackTrace.EMPTY_STACK_TRACE);
                return;
            }
            String s1 = arr_stackTraceElement[v].getClassName();
            if(!CycleDetectingLockFactory.ExampleStackTrace.EXCLUDED_CLASS_NAMES.contains(s1)) {
                this.setStackTrace(((StackTraceElement[])Arrays.copyOfRange(arr_stackTraceElement, v, arr_stackTraceElement.length)));
                return;
            }
        }
    }
}

