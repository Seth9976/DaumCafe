package io.reactivex.observers;

import A7.q;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.internal.util.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import net.daum.android.cafe.widget.errorlayout.d;
import v7.y;

public abstract class b implements io.reactivex.disposables.b {
    public final CountDownLatch b;
    public final VolatileSizeArrayList c;
    public final VolatileSizeArrayList d;
    public long e;
    public Thread f;
    public boolean g;
    public CharSequence h;
    public boolean i;

    public b() {
        super();
        this.c = new VolatileSizeArrayList();
        this.d = new VolatileSizeArrayList();
        this.b = new CountDownLatch(1);
    }

    public final AssertionError a(String s) {
        StringBuilder stringBuilder0 = new StringBuilder(s.length() + 0x40);
        stringBuilder0.append(s);
        stringBuilder0.append(" (latch = ");
        stringBuilder0.append(this.b.getCount());
        stringBuilder0.append(", values = ");
        stringBuilder0.append(this.c.size());
        stringBuilder0.append(", errors = ");
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        stringBuilder0.append(volatileSizeArrayList0.size());
        stringBuilder0.append(", completions = ");
        stringBuilder0.append(this.e);
        if(this.i) {
            stringBuilder0.append(", timeout!");
        }
        if(this.isDisposed()) {
            stringBuilder0.append(", disposed!");
        }
        CharSequence charSequence0 = this.h;
        if(charSequence0 != null) {
            stringBuilder0.append(", tag = ");
            stringBuilder0.append(charSequence0);
        }
        stringBuilder0.append(')');
        AssertionError assertionError0 = new AssertionError(stringBuilder0.toString());
        if(!volatileSizeArrayList0.isEmpty()) {
            if(volatileSizeArrayList0.size() == 1) {
                assertionError0.initCause(((Throwable)volatileSizeArrayList0.get(0)));
                return assertionError0;
            }
            assertionError0.initCause(new CompositeException(volatileSizeArrayList0));
        }
        return assertionError0;
    }

    public final b assertComplete() {
        long v = this.e;
        if(v == 0L) {
            throw this.a("Not completed");
        }
        if(v > 1L) {
            throw this.a("Multiple completions: " + v);
        }
        return this;
    }

    public final b assertEmpty() {
        return this.assertSubscribed().assertNoValues().assertNoErrors().assertNotComplete();
    }

    public final b assertError(q q0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        int v = volatileSizeArrayList0.size();
        if(v == 0) {
            throw this.a("No errors");
        }
        for(Object object0: volatileSizeArrayList0) {
            Throwable throwable0 = (Throwable)object0;
            try {
                if(q0.test(throwable0)) {
                    goto label_11;
                }
                goto label_14;
            }
            catch(Exception exception0) {
                throw h.wrapOrThrow(exception0);
            }
        label_11:
            if(v != 1) {
                throw this.a("Error present but other errors as well");
            }
            return this;
        label_14:
            if(false) {
                break;
            }
        }
        throw this.a("Error not present");
    }

    public final b assertError(Class class0) {
        return this.assertError(L.isInstanceOf(class0));
    }

    public final b assertError(Throwable throwable0) {
        return this.assertError(L.equalsWith(throwable0));
    }

    public final b assertErrorMessage(String s) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        switch(volatileSizeArrayList0.size()) {
            case 0: {
                throw this.a("No errors");
            }
            case 1: {
                String s1 = ((Throwable)volatileSizeArrayList0.get(0)).getMessage();
                if(!N.equals(s, s1)) {
                    throw this.a("Error message differs; exptected: " + s + " but was: " + s1);
                }
                return this;
            }
            default: {
                throw this.a("Multiple errors");
            }
        }
    }

    public final b assertFailure(q q0, Object[] arr_object) {
        return this.assertSubscribed().assertValues(arr_object).assertError(q0).assertNotComplete();
    }

    public final b assertFailure(Class class0, Object[] arr_object) {
        return this.assertSubscribed().assertValues(arr_object).assertError(class0).assertNotComplete();
    }

    public final b assertFailureAndMessage(Class class0, String s, Object[] arr_object) {
        return this.assertSubscribed().assertValues(arr_object).assertError(class0).assertErrorMessage(s).assertNotComplete();
    }

    public final b assertNever(q q0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.c;
        int v = volatileSizeArrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = volatileSizeArrayList0.get(v1);
            try {
                if(q0.test(object0)) {
                    throw this.a("Value at position " + v1 + " matches predicate " + q0.toString() + ", which was not expected.");
                }
            }
            catch(Exception exception0) {
                throw h.wrapOrThrow(exception0);
            }
        }
        return this;
    }

    public final b assertNever(Object object0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.c;
        int v = volatileSizeArrayList0.size();
        int v1 = 0;
        while(v1 < v) {
            if(!N.equals(volatileSizeArrayList0.get(v1), object0)) {
                ++v1;
                continue;
            }
            StringBuilder stringBuilder0 = d.f(v1, "Value at position ", " is equal to ");
            stringBuilder0.append(b.valueAndClass(object0));
            stringBuilder0.append("; Expected them to be different");
            throw this.a(stringBuilder0.toString());
        }
        return this;
    }

    public final b assertNoErrors() {
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(volatileSizeArrayList0.size() != 0) {
            throw this.a("Error(s) present: " + volatileSizeArrayList0);
        }
        return this;
    }

    public final b assertNoTimeout() {
        if(this.i) {
            throw this.a("Timeout?!");
        }
        return this;
    }

    public final b assertNoValues() {
        return this.assertValueCount(0);
    }

    public final b assertNotComplete() {
        long v = this.e;
        int v1 = Long.compare(v, 1L);
        if(v1 == 0) {
            throw this.a("Completed!");
        }
        if(v1 > 0) {
            throw this.a("Multiple completions: " + v);
        }
        return this;
    }

    public abstract b assertNotSubscribed();

    public final b assertNotTerminated() {
        if(this.b.getCount() == 0L) {
            throw this.a("Subscriber terminated!");
        }
        return this;
    }

    public final b assertResult(Object[] arr_object) {
        return this.assertSubscribed().assertValues(arr_object).assertNoErrors().assertComplete();
    }

    public abstract b assertSubscribed();

    public final b assertTerminated() {
        if(this.b.getCount() != 0L) {
            throw this.a("Subscriber still running!");
        }
        long v = this.e;
        if(v > 1L) {
            throw this.a("Terminated with multiple completions: " + v);
        }
        int v1 = this.d.size();
        if(v1 > 1) {
            throw this.a("Terminated with multiple errors: " + v1);
        }
        if(v != 0L && v1 != 0) {
            throw this.a("Terminated with multiple completions and errors: " + v);
        }
        return this;
    }

    public final b assertTimeout() {
        if(!this.i) {
            throw this.a("No timeout?!");
        }
        return this;
    }

    public final b assertValue(q q0) {
        this.assertValueAt(0, q0);
        if(this.c.size() > 1) {
            throw this.a("Value present but other values as well");
        }
        return this;
    }

    public final b assertValue(Object object0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.c;
        if(volatileSizeArrayList0.size() != 1) {
            throw this.a("expected: " + b.valueAndClass(object0) + " but was: " + volatileSizeArrayList0);
        }
        Object object1 = volatileSizeArrayList0.get(0);
        if(!N.equals(object0, object1)) {
            throw this.a("expected: " + b.valueAndClass(object0) + " but was: " + b.valueAndClass(object1));
        }
        return this;
    }

    public final b assertValueAt(int v, q q0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.c;
        if(volatileSizeArrayList0.size() == 0) {
            throw this.a("No values");
        }
        if(v >= volatileSizeArrayList0.size()) {
            throw this.a("Invalid index: " + v);
        }
        try {
            if(q0.test(volatileSizeArrayList0.get(v))) {
                return this;
            }
        }
        catch(Exception exception0) {
            throw h.wrapOrThrow(exception0);
        }
        throw this.a("Value not present");
    }

    public final b assertValueAt(int v, Object object0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.c;
        int v1 = volatileSizeArrayList0.size();
        if(v1 == 0) {
            throw this.a("No values");
        }
        if(v >= v1) {
            throw this.a("Invalid index: " + v);
        }
        Object object1 = volatileSizeArrayList0.get(v);
        if(!N.equals(object0, object1)) {
            throw this.a("expected: " + b.valueAndClass(object0) + " but was: " + b.valueAndClass(object1));
        }
        return this;
    }

    public final b assertValueCount(int v) {
        int v1 = this.c.size();
        if(v1 != v) {
            throw this.a("Value counts differ; expected: " + v + " but was: " + v1);
        }
        return this;
    }

    public final b assertValueSequence(Iterable iterable0) {
        Iterator iterator0 = this.c.iterator();
        Iterator iterator1 = iterable0.iterator();
        int v = 0;
        while(true) {
            boolean z = iterator1.hasNext();
            boolean z1 = iterator0.hasNext();
            if(!z1 || !z) {
                break;
            }
            Object object0 = iterator1.next();
            Object object1 = iterator0.next();
            if(N.equals(object0, object1)) {
                ++v;
                continue;
            }
            StringBuilder stringBuilder0 = d.f(v, "Values at position ", " differ; expected: ");
            stringBuilder0.append(b.valueAndClass(object0));
            stringBuilder0.append(" but was: ");
            stringBuilder0.append(b.valueAndClass(object1));
            throw this.a(stringBuilder0.toString());
        }
        if(z1) {
            throw this.a("More values received than expected (" + v + ")");
        }
        if(z) {
            throw this.a("Fewer values received than expected (" + v + ")");
        }
        return this;
    }

    public final b assertValueSequenceOnly(Iterable iterable0) {
        return this.assertSubscribed().assertValueSequence(iterable0).assertNoErrors().assertNotComplete();
    }

    public final b assertValueSet(Collection collection0) {
        if(collection0.isEmpty()) {
            this.assertNoValues();
            return this;
        }
        for(Object object0: this.c) {
            if(!collection0.contains(object0)) {
                throw this.a("Value not in the expected collection: " + b.valueAndClass(object0));
            }
            if(false) {
                break;
            }
        }
        return this;
    }

    public final b assertValueSetOnly(Collection collection0) {
        return this.assertSubscribed().assertValueSet(collection0).assertNoErrors().assertNotComplete();
    }

    public final b assertValues(Object[] arr_object) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.c;
        int v = volatileSizeArrayList0.size();
        if(v != arr_object.length) {
            throw this.a("Value count differs; expected: " + arr_object.length + " " + Arrays.toString(arr_object) + " but was: " + v + " " + volatileSizeArrayList0);
        }
        int v1 = 0;
        while(v1 < v) {
            Object object0 = volatileSizeArrayList0.get(v1);
            Object object1 = arr_object[v1];
            if(N.equals(object1, object0)) {
                ++v1;
                continue;
            }
            StringBuilder stringBuilder0 = d.f(v1, "Values at position ", " differ; expected: ");
            stringBuilder0.append(b.valueAndClass(object1));
            stringBuilder0.append(" but was: ");
            stringBuilder0.append(b.valueAndClass(object0));
            throw this.a(stringBuilder0.toString());
        }
        return this;
    }

    public final b assertValuesOnly(Object[] arr_object) {
        return this.assertSubscribed().assertValues(arr_object).assertNoErrors().assertNotComplete();
    }

    public final b await() {
        CountDownLatch countDownLatch0 = this.b;
        if(countDownLatch0.getCount() == 0L) {
            return this;
        }
        countDownLatch0.await();
        return this;
    }

    public final boolean await(long v, TimeUnit timeUnit0) {
        boolean z = this.b.getCount() == 0L || this.b.await(v, timeUnit0);
        this.i = !z;
        return z;
    }

    public final b awaitCount(int v) {
        return this.awaitCount(v, BaseTestConsumer.TestWaitStrategy.SLEEP_10MS, 5000L);
    }

    public final b awaitCount(int v, Runnable runnable0) {
        return this.awaitCount(v, runnable0, 5000L);
    }

    public final b awaitCount(int v, Runnable runnable0, long v1) {
        long v2 = System.currentTimeMillis();
        while(true) {
            if(v1 > 0L && System.currentTimeMillis() - v2 >= v1) {
                this.i = true;
                return this;
            }
            if(this.b.getCount() == 0L || this.c.size() >= v) {
                return this;
            }
            runnable0.run();
        }
    }

    public final b awaitDone(long v, TimeUnit timeUnit0) {
        try {
            if(!this.b.await(v, timeUnit0)) {
                this.i = true;
                this.dispose();
                return this;
            }
            return this;
        }
        catch(InterruptedException interruptedException0) {
            this.dispose();
            throw h.wrapOrThrow(interruptedException0);
        }
    }

    public final boolean awaitTerminalEvent() {
        try {
            this.await();
            return true;
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final boolean awaitTerminalEvent(long v, TimeUnit timeUnit0) {
        try {
            return this.await(v, timeUnit0);
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final b clearTimeout() {
        this.i = false;
        return this;
    }

    public final long completions() {
        return this.e;
    }

    @Override  // io.reactivex.disposables.b
    public abstract void dispose();

    public final int errorCount() {
        return this.d.size();
    }

    public final List errors() {
        return this.d;
    }

    public final List getEvents() {
        List list0 = new ArrayList();
        ((ArrayList)list0).add(this.values());
        ((ArrayList)list0).add(this.errors());
        ArrayList arrayList0 = new ArrayList();
        for(long v = 0L; v < this.e; ++v) {
            arrayList0.add(y.createOnComplete());
        }
        ((ArrayList)list0).add(arrayList0);
        return list0;
    }

    @Override  // io.reactivex.disposables.b
    public abstract boolean isDisposed();

    public final boolean isTerminated() {
        return this.b.getCount() == 0L;
    }

    public final boolean isTimeout() {
        return this.i;
    }

    public final Thread lastThread() {
        return this.f;
    }

    public static String valueAndClass(Object object0) {
        return object0 == null ? "null" : object0 + " (class: " + object0.getClass().getSimpleName() + ")";
    }

    public final int valueCount() {
        return this.c.size();
    }

    public final List values() {
        return this.c;
    }

    public final b withTag(CharSequence charSequence0) {
        this.h = charSequence0;
        return this;
    }
}

