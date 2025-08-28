package androidx.window.core;

import U7.l;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class e extends h {
    public final Object a;
    public final String b;
    public final String c;
    public final f d;
    public final SpecificationComputer.VerificationMode e;
    public final WindowStrictModeException f;

    public e(Object object0, String s, String s1, f f0, SpecificationComputer.VerificationMode specificationComputer$VerificationMode0) {
        A.checkNotNullParameter(object0, "value");
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "message");
        A.checkNotNullParameter(f0, "logger");
        A.checkNotNullParameter(specificationComputer$VerificationMode0, "verificationMode");
        super();
        this.a = object0;
        this.b = s;
        this.c = s1;
        this.d = f0;
        this.e = specificationComputer$VerificationMode0;
        WindowStrictModeException windowStrictModeException0 = new WindowStrictModeException(h.a(object0, s1));
        StackTraceElement[] arr_stackTraceElement = windowStrictModeException0.getStackTrace();
        A.checkNotNullExpressionValue(arr_stackTraceElement, "stackTrace");
        Object[] arr_object = b0.drop(arr_stackTraceElement, 2).toArray(new StackTraceElement[0]);
        if(arr_object == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException0.setStackTrace(((StackTraceElement[])arr_object));
        this.f = windowStrictModeException0;
    }

    @Override  // androidx.window.core.h
    public Object compute() {
        switch(d.$EnumSwitchMapping$0[this.e.ordinal()]) {
            case 1: {
                throw this.f;
            }
            case 2: {
                String s = h.a(this.a, this.c);
                ((a)this.d).debug(this.b, s);
                break;
            }
            case 3: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }

    public final WindowStrictModeException getException() {
        return this.f;
    }

    public final f getLogger() {
        return this.d;
    }

    public final String getMessage() {
        return this.c;
    }

    public final String getTag() {
        return this.b;
    }

    public final Object getValue() {
        return this.a;
    }

    public final SpecificationComputer.VerificationMode getVerificationMode() {
        return this.e;
    }

    @Override  // androidx.window.core.h
    public h require(String s, l l0) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(l0, "condition");
        return this;
    }
}

