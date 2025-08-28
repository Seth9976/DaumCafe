package com.squareup.moshi;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public final class r implements B {
    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        Class class0 = y0.getRawType(type0);
        if(!set0.isEmpty()) {
            return null;
        }
        Class class1 = Collection.class;
        if(class0 != List.class && class0 != class1) {
            return class0 == Set.class ? new t(h00.adapter(y0.collectionElementType(type0, class1))).nullSafe() : null;  // 初始化器: Lcom/squareup/moshi/u;-><init>(Lcom/squareup/moshi/C;)V
        }
        return new s(h00.adapter(y0.collectionElementType(type0, class1))).nullSafe();  // 初始化器: Lcom/squareup/moshi/u;-><init>(Lcom/squareup/moshi/C;)V
    }
}

