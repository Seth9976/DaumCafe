package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0000\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001A\u00020\u000BH\u0016R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lkotlin/jvm/internal/Lambda;", "R", "Lkotlin/jvm/internal/FunctionBase;", "Ljava/io/Serializable;", "arity", "", "<init>", "(I)V", "getArity", "()I", "toString", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class Lambda implements Serializable, w {
    private final int arity;

    public Lambda(int v) {
        super();
        this.arity = v;
    }

    @Override  // kotlin.jvm.internal.w
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        String s = G.renderLambdaToString(this);
        A.checkNotNullExpressionValue(s, "renderLambdaToString(...)");
        return s;
    }
}

