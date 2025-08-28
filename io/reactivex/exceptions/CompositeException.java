package io.reactivex.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

public final class CompositeException extends RuntimeException {
    static final class CompositeExceptionCausalChain extends RuntimeException {
        static final String MESSAGE = "Chain of Causes for CompositeException In Order Received =>";
        private static final long serialVersionUID = 3875212506787802066L;

        @Override
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    private Throwable cause;
    private final List exceptions;
    private final String message;
    private static final long serialVersionUID = 0x29FFCC6947B49592L;

    public CompositeException(Iterable iterable0) {
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        ArrayList arrayList0 = new ArrayList();
        if(iterable0 == null) {
            linkedHashSet0.add(new NullPointerException("errors was null"));
        }
        else {
            for(Object object0: iterable0) {
                Throwable throwable0 = (Throwable)object0;
                if(throwable0 instanceof CompositeException) {
                    linkedHashSet0.addAll(((CompositeException)throwable0).getExceptions());
                }
                else if(throwable0 == null) {
                    linkedHashSet0.add(new NullPointerException("Throwable was null!"));
                }
                else {
                    linkedHashSet0.add(throwable0);
                }
            }
        }
        if(linkedHashSet0.isEmpty()) {
            throw new IllegalArgumentException("errors is empty");
        }
        arrayList0.addAll(linkedHashSet0);
        List list0 = Collections.unmodifiableList(arrayList0);
        this.exceptions = list0;
        this.message = list0.size() + " exceptions occurred. ";
    }

    public CompositeException(Throwable[] arr_throwable) {
        this((arr_throwable == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(arr_throwable)));
    }

    private void appendStackTrace(StringBuilder stringBuilder0, Throwable throwable0, String s) {
        stringBuilder0.append(s);
        stringBuilder0.append(throwable0);
        stringBuilder0.append('\n');
        StackTraceElement[] arr_stackTraceElement = throwable0.getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v];
            stringBuilder0.append("\t\tat ");
            stringBuilder0.append(stackTraceElement0);
            stringBuilder0.append('\n');
        }
        if(throwable0.getCause() != null) {
            stringBuilder0.append("\tCaused by: ");
            this.appendStackTrace(stringBuilder0, throwable0.getCause(), "");
        }
    }

    @Override
    public Throwable getCause() {
        __monitor_enter(this);
        try {
            if(this.cause == null) {
                CompositeExceptionCausalChain compositeException$CompositeExceptionCausalChain0 = new CompositeExceptionCausalChain();
                HashSet hashSet0 = new HashSet();
                Throwable throwable1 = compositeException$CompositeExceptionCausalChain0;
                for(Object object0: this.exceptions) {
                    Throwable throwable2 = (Throwable)object0;
                    if(!hashSet0.contains(throwable2)) {
                        hashSet0.add(throwable2);
                        for(Object object1: this.getListOfCauses(throwable2)) {
                            Throwable throwable3 = (Throwable)object1;
                            if(hashSet0.contains(throwable3)) {
                                throwable2 = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            }
                            else {
                                hashSet0.add(throwable3);
                            }
                        }
                        try {
                            throwable1.initCause(throwable2);
                        }
                        catch(Throwable unused_ex) {
                        }
                        throwable1 = this.getRootCause(throwable1);
                    }
                }
                this.cause = compositeException$CompositeExceptionCausalChain0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.cause;
    }

    public List getExceptions() {
        return this.exceptions;
    }

    private List getListOfCauses(Throwable throwable0) {
        List list0 = new ArrayList();
        Throwable throwable1 = throwable0.getCause();
        if(throwable1 != null && throwable1 != throwable0) {
            while(true) {
                ((ArrayList)list0).add(throwable1);
                Throwable throwable2 = throwable1.getCause();
                if(throwable2 == null || throwable2 == throwable1) {
                    break;
                }
                throwable1 = throwable2;
            }
        }
        return list0;
    }

    @Override
    public String getMessage() {
        return this.message;
    }

    public Throwable getRootCause(Throwable throwable0) {
        Throwable throwable1 = throwable0.getCause();
        if(throwable1 != null && throwable0 != throwable1) {
            while(true) {
                Throwable throwable2 = throwable1.getCause();
                if(throwable2 == null || throwable2 == throwable1) {
                    break;
                }
                throwable1 = throwable2;
            }
            return throwable1;
        }
        return throwable0;
    }

    private void printStackTrace(a a0) {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        stringBuilder0.append(this);
        stringBuilder0.append('\n');
        StackTraceElement[] arr_stackTraceElement = this.getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v];
            stringBuilder0.append("\tat ");
            stringBuilder0.append(stackTraceElement0);
            stringBuilder0.append('\n');
        }
        int v1 = 1;
        for(Object object0: this.exceptions) {
            stringBuilder0.append("  ComposedException ");
            stringBuilder0.append(v1);
            stringBuilder0.append(" :\n");
            this.appendStackTrace(stringBuilder0, ((Throwable)object0), "\t");
            ++v1;
        }
        a0.a(stringBuilder0.toString());
    }

    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }

    @Override
    public void printStackTrace(PrintStream printStream0) {
        this.printStackTrace(new b(printStream0, 0));
    }

    @Override
    public void printStackTrace(PrintWriter printWriter0) {
        this.printStackTrace(new b(printWriter0, 1));
    }

    public int size() {
        return this.exceptions.size();
    }
}

