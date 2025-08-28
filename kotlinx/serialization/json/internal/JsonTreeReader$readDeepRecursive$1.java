package kotlinx.serialization.json.internal;

import O7.d;
import U7.q;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;
import kotlinx.serialization.json.m;

@d(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", i = {}, l = {0x73}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0002*\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/c;", "Lkotlin/L;", "Lkotlinx/serialization/json/m;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, k = 3, mv = {1, 9, 0})
final class JsonTreeReader.readDeepRecursive.1 extends RestrictedSuspendLambda implements q {
    private Object L$0;
    int label;

    public JsonTreeReader.readDeepRecursive.1(O o0, kotlin.coroutines.d d0) {
        O.this = o0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((c)object0), ((L)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(c c0, L l0, kotlin.coroutines.d d0) {
        JsonTreeReader.readDeepRecursive.1 jsonTreeReader$readDeepRecursive$10 = new JsonTreeReader.readDeepRecursive.1(O.this, d0);
        jsonTreeReader$readDeepRecursive$10.L$0 = c0;
        return jsonTreeReader$readDeepRecursive$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c c0 = (c)this.L$0;
                int v = O.access$getLexer$p(O.this).peekNextToken();
                if(v == 1) {
                    return O.access$readValue(O.this, true);
                }
                if(v == 0) {
                    return O.access$readValue(O.this, false);
                }
                switch(v) {
                    case 6: {
                        this.label = 1;
                        object0 = O.access$readObject(O.this, c0, this);
                        return object0 == object1 ? object1 : ((m)object0);
                    }
                    case 8: {
                        return O.access$readArray(O.this);
                    }
                    default: {
                        kotlinx.serialization.json.internal.a.fail$default(O.access$getLexer$p(O.this), "Can\'t begin reading element, unexpected token", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            case 1: {
                r.throwOnFailure(object0);
                return (m)object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

