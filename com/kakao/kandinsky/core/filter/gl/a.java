package com.kakao.kandinsky.core.filter.gl;

import U7.l;
import android.net.Uri;
import java.util.function.Predicate;
import net.daum.android.cafe.dao.base.TableServerType;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;

public final class a implements Predicate {
    public final int a;
    public final Object b;

    public a(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override
    public final boolean test(Object object0) {
        Object object1 = this.b;
        switch(this.a) {
            case 0: {
                return ProgramCache.getProgram$lambda$0(((l)object1), object0);
            }
            case 1: {
                return ((Boolean)((I)object1).invoke(object0)).booleanValue();
            }
            case 2: {
                return ((Boolean)((I)object1).invoke(object0)).booleanValue();
            }
            case 3: {
                return ((Boolean)((net.daum.android.cafe.v5.presentation.screen.otable.shot.a)object1).invoke(object0)).booleanValue();
            }
            case 4: {
                return ((Boolean)((net.daum.android.cafe.v5.presentation.screen.otable.shot.a)object1).invoke(object0)).booleanValue();
            }
            default: {
                return ((TableServerType)object0).equalsHost(((Uri)object1).getHost());
            }
        }
    }
}

