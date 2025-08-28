package net.daum.android.cafe.repository;

import A7.g;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.popular.category.PopularCategoryArticleResult;
import qa.k;
import sa.b;

public final class d implements g {
    public final int b;
    public final l c;

    public d(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.invoke(((Throwable)object0));
                return;
            }
            case 1: {
                A.checkNotNull(((PopularCategoryArticleResult)object0));
                k k0 = b.INSTANCE.toPopular(((PopularCategoryArticleResult)object0));
                this.c.invoke(k0);
                return;
            }
            case 2: {
                this.c.invoke(((Throwable)object0));
                return;
            }
            case 3: {
                this.c.invoke(((RequestResult)object0));
                return;
            }
            default: {
                this.c.invoke(((Throwable)object0));
            }
        }
    }
}

