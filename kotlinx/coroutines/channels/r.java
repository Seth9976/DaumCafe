package kotlinx.coroutines.channels;

import kotlin.jvm.internal.A;

public final class r {
    public static final p Companion;
    public final Object a;
    public static final q b;

    static {
        r.Companion = new p(null);
        r.b = new q();
    }

    public r(Object object0) {
        super();
        this.a = object0;
    }

    public static final q access$getFailed$cp() {
        return r.b;
    }

    public static final r box-impl(Object object0) {
        return new r(object0);
    }

    public static Object constructor-impl(Object object0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return r.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Object object0, Object object1) {
        return object1 instanceof r ? A.areEqual(object0, ((r)object1).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    public static final Throwable exceptionOrNull-impl(Object object0) {
        o o0 = object0 instanceof o ? ((o)object0) : null;
        return o0 == null ? null : o0.cause;
    }

    public static void getHolder$annotations() {
    }

    // 去混淆评级： 低(20)
    public static final Object getOrNull-impl(Object object0) {
        return object0 instanceof q ? null : object0;
    }

    public static final Object getOrThrow-impl(Object object0) {
        if(!(object0 instanceof q)) {
            return object0;
        }
        if(object0 instanceof o) {
            Throwable throwable0 = ((o)object0).cause;
            if(throwable0 != null) {
                throw throwable0;
            }
        }
        throw new IllegalStateException(("Trying to call \'getOrThrow\' on a failed channel result: " + object0).toString());
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    public static final boolean isClosed-impl(Object object0) {
        return object0 instanceof o;
    }

    public static final boolean isFailure-impl(Object object0) {
        return object0 instanceof q;
    }

    public static final boolean isSuccess-impl(Object object0) {
        return !(object0 instanceof q);
    }

    @Override
    public String toString() {
        return r.toString-impl(this.a);
    }

    // 去混淆评级： 低(20)
    public static String toString-impl(Object object0) {
        return object0 instanceof o ? ((o)object0).toString() : "Value(" + object0 + ')';
    }

    public final Object unbox-impl() {
        return this.a;
    }
}

