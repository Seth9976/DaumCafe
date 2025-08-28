package net.daum.android.cafe.activity.homemain.apphome;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import net.daum.android.cafe.util.setting.UserDataStoreManager;

public final class AppHomeRepositoryCleaner {
    public static final int $stable;

    public AppHomeRepositoryCleaner() {
        super();
    }

    public final Object invoke(d d0) {
        net.daum.android.cafe.activity.homemain.apphome.AppHomeRepositoryCleaner.invoke.1 appHomeRepositoryCleaner$invoke$10;
        if(d0 instanceof net.daum.android.cafe.activity.homemain.apphome.AppHomeRepositoryCleaner.invoke.1) {
            appHomeRepositoryCleaner$invoke$10 = (net.daum.android.cafe.activity.homemain.apphome.AppHomeRepositoryCleaner.invoke.1)d0;
            int v = appHomeRepositoryCleaner$invoke$10.label;
            if((v & 0x80000000) == 0) {
                appHomeRepositoryCleaner$invoke$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        AppHomeRepositoryCleaner.this = appHomeRepositoryCleaner0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppHomeRepositoryCleaner.this.invoke(this);
                    }
                };
            }
            else {
                appHomeRepositoryCleaner$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeRepositoryCleaner$invoke$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    AppHomeRepositoryCleaner.this = appHomeRepositoryCleaner0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppHomeRepositoryCleaner.this.invoke(this);
                }
            };
        }
        Object object0 = appHomeRepositoryCleaner$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appHomeRepositoryCleaner$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeRepositoryCleaner$invoke$10.label = 1;
                if(UserDataStoreManager.INSTANCE.removeInt("apphomeJsonVersion", appHomeRepositoryCleaner$invoke$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        UserDataStoreManager.INSTANCE.removeString("apphomeJsonString");
        return L.INSTANCE;
    }
}

