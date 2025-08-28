package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public final class z implements k {
    public final s b;

    public z(s s0) {
        super();
        this.b = s0;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        A.checkParameterIsNotNull(h0, "call");
        A.checkParameterIsNotNull(throwable0, "t");
        Object object0 = Result.constructor-impl(r.createFailure(throwable0));
        this.b.resumeWith(object0);
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        A.checkParameterIsNotNull(h0, "call");
        A.checkParameterIsNotNull(d00, "response");
        s s0 = this.b;
        if(d00.isSuccessful()) {
            Object object0 = d00.body();
            if(object0 == null) {
                Object object1 = h0.request().tag(y.class);
                if(object1 == null) {
                    A.throwNpe();
                }
                A.checkExpressionValueIsNotNull(object1, "call.request().tag(Invocation::class.java)!!");
                Method method0 = ((y)object1).method();
                A.checkExpressionValueIsNotNull(method0, "method");
                Class class0 = method0.getDeclaringClass();
                A.checkExpressionValueIsNotNull(class0, "method.declaringClass");
                s0.resumeWith(Result.constructor-impl(r.createFailure(new KotlinNullPointerException("Response from " + class0.getName() + '.' + method0.getName() + " was null but response body type was declared as non-null"))));
                return;
            }
            s0.resumeWith(object0);
            return;
        }
        s0.resumeWith(Result.constructor-impl(r.createFailure(new HttpException(d00))));
    }
}

