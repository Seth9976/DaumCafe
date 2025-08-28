package androidx.compose.runtime.changelist;

import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.t;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class d extends W {
    public static final int $stable = 8;
    public final V a;
    public final V b;

    public d() {
        super();
        this.a = new V();
        this.b = new V();
    }

    public final void clear() {
        this.b.clear();
        this.a.clear();
    }

    public final void createAndInsertNode(a a0, int v, androidx.compose.runtime.d d0) {
        V v15;
        r r0 = r.INSTANCE;
        V v1 = this.a;
        v1.pushOp(r0);
        U.setObject-DKhxnng(v1, 0, a0);
        U.setInt-A6tL2VI(v1, 0, v);
        U.setObject-DKhxnng(v1, 1, d0);
        if(v1.g != V.access$createExpectedArgMask(v1, r0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, r0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = r0.getInts();
            int v3 = 0;
            for(int v4 = 0; v4 < v2; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v3 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(r0.intParamName-w8GmfQM(v4));
                    ++v3;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = r0.getObjects();
            int v6 = 0;
            for(int v7 = 0; v7 < v5; ++v7) {
                if((1 << v7 & v1.h) != 0) {
                    if(v3 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(r0.objectParamName-31yXWZQ(v7));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(r0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v3, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
        y y0 = y.INSTANCE;
        V v8 = this.b;
        v8.pushOp(y0);
        U.setInt-A6tL2VI(v8, 0, v);
        U.setObject-DKhxnng(v8, 0, d0);
        if(v8.g != V.access$createExpectedArgMask(v8, y0.getInts()) || v8.h != V.access$createExpectedArgMask(v8, y0.getObjects())) {
            StringBuilder stringBuilder3 = new StringBuilder();
            int v9 = y0.getInts();
            int v11 = 0;
            for(int v10 = 0; v10 < v9; ++v10) {
                if((1 << v10 & v8.g) != 0) {
                    if(v11 > 0) {
                        stringBuilder3.append(", ");
                    }
                    stringBuilder3.append(y0.intParamName-w8GmfQM(v10));
                    ++v11;
                }
            }
            String s2 = stringBuilder3.toString();
            StringBuilder stringBuilder4 = j0.t(s2, "StringBuilder().apply(builderAction).toString()");
            int v12 = y0.getObjects();
            int v13 = 0;
            int v14 = 0;
            while(v14 < v12) {
                if((1 << v14 & v8.h) == 0) {
                    v15 = v8;
                }
                else {
                    if(v11 > 0) {
                        stringBuilder4.append(", ");
                    }
                    v15 = v8;
                    stringBuilder4.append(y0.objectParamName-31yXWZQ(v14));
                    ++v13;
                }
                ++v14;
                v8 = v15;
            }
            String s3 = stringBuilder4.toString();
            A.checkNotNullExpressionValue(s3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder5 = new StringBuilder("Error while pushing ");
            stringBuilder5.append(y0);
            stringBuilder5.append(". Not all arguments were provided. Missing ");
            j0.y(v11, " int arguments (", s2, ") and ", stringBuilder5);
            j0.D(v13, " object arguments (", s3, ").", stringBuilder5);
        }
    }

    public final void endNodeInsert() {
        V v0 = this.b;
        if(!v0.isNotEmpty()) {
            t.composeImmediateRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        v0.popInto(this.a);
    }

    public final void executeAndFlushAllPendingFixups(f f0, C1 c10, o1 o10) {
        if(!this.b.isEmpty()) {
            t.composeImmediateRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.a.executeAndFlushAllPendingOperations(f0, c10, o10);
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.a.isNotEmpty();
    }

    @Override  // androidx.compose.runtime.changelist.W
    public String toDebugString(String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("FixupList instance containing " + this.getSize() + " operations");
        if(stringBuilder0.length() > 0) {
            stringBuilder0.append(":\n" + this.a.toDebugString(s));
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }

    public final void updateNode(Object object0, p p0) {
        J j0 = J.INSTANCE;
        V v0 = this.a;
        v0.pushOp(j0);
        U.setObject-DKhxnng(v0, 0, object0);
        A.checkNotNull(p0, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        U.setObject-DKhxnng(v0, 1, ((p)M.beforeCheckcastToFunctionOfArity(p0, 2)));
        if(v0.g != V.access$createExpectedArgMask(v0, j0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, j0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = j0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(j0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = j0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(j0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(j0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }
}

