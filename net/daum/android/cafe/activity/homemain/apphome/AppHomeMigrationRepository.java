package net.daum.android.cafe.activity.homemain.apphome;

import Ca.b;
import Cc.a;
import I3.e;
import O7.i;
import com.google.gson.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Result;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.apphome.AppHome;
import net.daum.android.cafe.model.apphome.AppHomeBoard;
import net.daum.android.cafe.model.apphome.AppHomeItem;
import net.daum.android.cafe.model.apphome.AppHomePanel;
import net.daum.android.cafe.util.setting.UserDataStoreManager;
import net.daum.android.cafe.v5.data.model.EmptyDTO;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDTO;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDataDTO;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconType;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationRequestDTO;
import retrofit2.HttpException;

public final class AppHomeMigrationRepository {
    public static final int $stable = 8;
    public final a a;
    public final d b;

    public AppHomeMigrationRepository(a a0) {
        A.checkNotNullParameter(a0, "homeApi");
        super();
        this.a = a0;
        this.b = new d();
    }

    public final Object a(kotlin.coroutines.d d0) {
        Object object3;
        d d2;
        AppHomeMigrationRepository.acquireAppHome.1 appHomeMigrationRepository$acquireAppHome$10;
        if(d0 instanceof AppHomeMigrationRepository.acquireAppHome.1) {
            appHomeMigrationRepository$acquireAppHome$10 = (AppHomeMigrationRepository.acquireAppHome.1)d0;
            int v = appHomeMigrationRepository$acquireAppHome$10.label;
            if((v & 0x80000000) == 0) {
                appHomeMigrationRepository$acquireAppHome$10 = new AppHomeMigrationRepository.acquireAppHome.1(this, d0);
            }
            else {
                appHomeMigrationRepository$acquireAppHome$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeMigrationRepository$acquireAppHome$10 = new AppHomeMigrationRepository.acquireAppHome.1(this, d0);
        }
        Object object0 = appHomeMigrationRepository$acquireAppHome$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(appHomeMigrationRepository$acquireAppHome$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    d d1 = this.b;
                    appHomeMigrationRepository$acquireAppHome$10.L$0 = null;
                    appHomeMigrationRepository$acquireAppHome$10.L$1 = d1;
                    appHomeMigrationRepository$acquireAppHome$10.I$0 = 0;
                    appHomeMigrationRepository$acquireAppHome$10.label = 1;
                    Object object2 = UserDataStoreManager.INSTANCE.getString("apphomeJsonString", "", appHomeMigrationRepository$acquireAppHome$10);
                    if(object2 == object1) {
                        return object1;
                    }
                    d2 = d1;
                    object0 = object2;
                    object3 = Result.constructor-impl(((AppHome)d2.fromJson(((String)object0), AppHome.class)));
                    return Result.isFailure-impl(object3) ? null : object3;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                d2 = (d)appHomeMigrationRepository$acquireAppHome$10.L$1;
                AppHomeMigrationRepository appHomeMigrationRepository0 = (AppHomeMigrationRepository)appHomeMigrationRepository$acquireAppHome$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = Result.constructor-impl(((AppHome)d2.fromJson(((String)object0), AppHome.class)));
                    return Result.isFailure-impl(object3) ? null : object3;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object3 = Result.constructor-impl(r.createFailure(throwable0));
        return Result.isFailure-impl(object3) ? null : object3;
    }

    public static final Object access$acquireAppHome(AppHomeMigrationRepository appHomeMigrationRepository0, kotlin.coroutines.d d0) {
        return appHomeMigrationRepository0.a(d0);
    }

    public static final Object access$checkMigratedAppHome(AppHomeMigrationRepository appHomeMigrationRepository0, kotlin.coroutines.d d0) {
        return appHomeMigrationRepository0.b(d0);
    }

    public static final Object access$requestMigration(AppHomeMigrationRepository appHomeMigrationRepository0, AppHome appHome0, kotlin.coroutines.d d0) {
        return appHomeMigrationRepository0.c(appHome0, d0);
    }

    public final Object b(kotlin.coroutines.d d0) {
        Boolean boolean1;
        Boolean boolean0;
        Object object2;
        boolean z1;
        AppHomeMigrationRepository.checkMigratedAppHome.1 appHomeMigrationRepository$checkMigratedAppHome$10;
        if(d0 instanceof AppHomeMigrationRepository.checkMigratedAppHome.1) {
            appHomeMigrationRepository$checkMigratedAppHome$10 = (AppHomeMigrationRepository.checkMigratedAppHome.1)d0;
            int v = appHomeMigrationRepository$checkMigratedAppHome$10.label;
            if((v & 0x80000000) == 0) {
                appHomeMigrationRepository$checkMigratedAppHome$10 = new AppHomeMigrationRepository.checkMigratedAppHome.1(this, d0);
            }
            else {
                appHomeMigrationRepository$checkMigratedAppHome$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeMigrationRepository$checkMigratedAppHome$10 = new AppHomeMigrationRepository.checkMigratedAppHome.1(this, d0);
        }
        Object object0 = appHomeMigrationRepository$checkMigratedAppHome$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = false;
        switch(appHomeMigrationRepository$checkMigratedAppHome$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeMigrationRepository$checkMigratedAppHome$10.label = 1;
                object0 = UserDataStoreManager.getBoolean("appHomeMigrated", false, appHomeMigrationRepository$checkMigratedAppHome$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_20;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_20:
                z1 = ((Boolean)object0).booleanValue();
                if(z1) {
                    return O7.a.boxBoolean(true);
                }
                try {
                    h h0 = this.a.checkMigrated();
                    appHomeMigrationRepository$checkMigratedAppHome$10.L$0 = null;
                    appHomeMigrationRepository$checkMigratedAppHome$10.Z$0 = false;
                    appHomeMigrationRepository$checkMigratedAppHome$10.I$0 = 0;
                    appHomeMigrationRepository$checkMigratedAppHome$10.label = 2;
                    object0 = j.first(h0, appHomeMigrationRepository$checkMigratedAppHome$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_34;
                }
                catch(Throwable throwable0) {
                    goto label_37;
                }
            }
            case 2: {
                z1 = appHomeMigrationRepository$checkMigratedAppHome$10.Z$0;
                AppHomeMigrationRepository appHomeMigrationRepository0 = (AppHomeMigrationRepository)appHomeMigrationRepository$checkMigratedAppHome$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_34:
                    object2 = Result.constructor-impl(O7.a.boxBoolean(((Boolean)object0).booleanValue()));
                }
                catch(Throwable throwable0) {
                label_37:
                    object2 = Result.constructor-impl(r.createFailure(throwable0));
                }
                if(Result.isFailure-impl(object2)) {
                    object2 = null;
                }
                boolean0 = (Boolean)object2;
                if(boolean0 != null) {
                    if(boolean0.booleanValue()) {
                        appHomeMigrationRepository$checkMigratedAppHome$10.L$0 = boolean0;
                        appHomeMigrationRepository$checkMigratedAppHome$10.Z$0 = z1;
                        appHomeMigrationRepository$checkMigratedAppHome$10.Z$1 = true;
                        appHomeMigrationRepository$checkMigratedAppHome$10.I$0 = 0;
                        appHomeMigrationRepository$checkMigratedAppHome$10.label = 3;
                        if(UserDataStoreManager.INSTANCE.put("appHomeMigrated", O7.a.boxBoolean(true), appHomeMigrationRepository$checkMigratedAppHome$10) == object1) {
                            return object1;
                        }
                        boolean1 = boolean0;
                        boolean0 = boolean1;
                        z = boolean0.booleanValue();
                        return O7.a.boxBoolean(z);
                    }
                    z = boolean0.booleanValue();
                    return O7.a.boxBoolean(z);
                }
                return O7.a.boxBoolean(z);
            }
            case 3: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        boolean1 = (Boolean)appHomeMigrationRepository$checkMigratedAppHome$10.L$0;
        r.throwOnFailure(object0);
        boolean0 = boolean1;
        z = boolean0.booleanValue();
        return O7.a.boxBoolean(z);
    }

    public final Object c(AppHome appHome0, kotlin.coroutines.d d0) {
        Object object5;
        List list2;
        AppHomeMigrationRepository.requestMigration.1 appHomeMigrationRepository$requestMigration$10;
        if(d0 instanceof AppHomeMigrationRepository.requestMigration.1) {
            appHomeMigrationRepository$requestMigration$10 = (AppHomeMigrationRepository.requestMigration.1)d0;
            int v = appHomeMigrationRepository$requestMigration$10.label;
            if((v & 0x80000000) == 0) {
                appHomeMigrationRepository$requestMigration$10 = new AppHomeMigrationRepository.requestMigration.1(this, d0);
            }
            else {
                appHomeMigrationRepository$requestMigration$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeMigrationRepository$requestMigration$10 = new AppHomeMigrationRepository.requestMigration.1(this, d0);
        }
        Object object0 = appHomeMigrationRepository$requestMigration$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(appHomeMigrationRepository$requestMigration$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = appHome0.getAppHomePanels();
                A.checkNotNullExpressionValue(list0, "getAppHomePanels(...)");
                ArrayList arrayList0 = new ArrayList();
                for(Object object2: list0) {
                    List list1 = ((AppHomePanel)object2).getItems();
                    A.checkNotNullExpressionValue(list1, "getItems(...)");
                    n0.addAll(arrayList0, s0.sortedWith(list1, new e(new b(24), 4)));
                }
                ArrayList arrayList1 = new ArrayList();
                for(Object object3: arrayList0) {
                    AppHomeItem appHomeItem0 = (AppHomeItem)object3;
                    if(appHomeItem0.isCafeType()) {
                        String s = appHomeItem0.getGrpcode();
                        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                        AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO0 = new AppHomeMigrationIconDataDTO(s, null, 2, null);
                        list2 = f0.listOf(new AppHomeMigrationIconDTO(AppHomeMigrationIconType.CAFE, appHomeMigrationIconDataDTO0));
                    }
                    else if(appHomeItem0.getFldType()) {
                        String s1 = appHomeItem0.getGrpcode();
                        A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
                        AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO1 = new AppHomeMigrationIconDataDTO(s1, appHomeItem0.getFldid());
                        list2 = f0.listOf(new AppHomeMigrationIconDTO(AppHomeMigrationIconType.CAFE_FOLDER, appHomeMigrationIconDataDTO1));
                    }
                    else if(appHomeItem0.isFolderType()) {
                        ArrayList arrayList2 = appHomeItem0.getItems();
                        A.checkNotNullExpressionValue(arrayList2, "getItems(...)");
                        ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(arrayList2, 10));
                        for(Object object4: arrayList2) {
                            String s2 = appHomeItem0.getGrpcode();
                            A.checkNotNullExpressionValue(s2, "getGrpcode(...)");
                            AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO2 = new AppHomeMigrationIconDataDTO(s2, ((AppHomeBoard)object4).getFldid());
                            arrayList3.add(new AppHomeMigrationIconDTO(AppHomeMigrationIconType.CAFE_FOLDER, appHomeMigrationIconDataDTO2));
                        }
                        list2 = arrayList3;
                    }
                    else {
                        list2 = h0.emptyList();
                    }
                    n0.addAll(arrayList1, list2);
                }
                List list3 = s0.toList(s0.toSet(arrayList1));
                try {
                    AppHomeMigrationRequestDTO appHomeMigrationRequestDTO0 = new AppHomeMigrationRequestDTO(list3);
                    h h0 = this.a.migration(appHomeMigrationRequestDTO0);
                    appHomeMigrationRepository$requestMigration$10.L$0 = null;
                    appHomeMigrationRepository$requestMigration$10.L$1 = null;
                    appHomeMigrationRepository$requestMigration$10.L$2 = null;
                    appHomeMigrationRepository$requestMigration$10.I$0 = 0;
                    appHomeMigrationRepository$requestMigration$10.label = 1;
                    object0 = j.first(h0, appHomeMigrationRepository$requestMigration$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    object5 = Result.constructor-impl(((EmptyDTO)object0));
                    goto label_77;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                AppHomeMigrationRepository appHomeMigrationRepository0 = (AppHomeMigrationRepository)appHomeMigrationRepository$requestMigration$10.L$2;
                List list4 = (List)appHomeMigrationRepository$requestMigration$10.L$1;
                AppHome appHome1 = (AppHome)appHomeMigrationRepository$requestMigration$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object5 = Result.constructor-impl(((EmptyDTO)object0));
                    goto label_77;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object5 = Result.constructor-impl(r.createFailure(throwable0));
    label_77:
        if(Result.isSuccess-impl(object5)) {
            return O7.a.boxBoolean(true);
        }
        try {
            Throwable throwable2 = Result.exceptionOrNull-impl(object5);
            if(throwable2 != null && throwable2 instanceof HttpException) {
                S5.a.getCrashlytics(j6.a.INSTANCE).recordException(new MigrationFailedException(((HttpException)throwable2)));
                return O7.a.boxBoolean(false);
            }
        }
        catch(Throwable throwable1) {
            r.createFailure(throwable1);
        }
        return O7.a.boxBoolean(false);
    }

    public final Object migrateAppHome(kotlin.coroutines.d d0) {
        AppHome appHome1;
        boolean z;
        net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository.migrateAppHome.1 appHomeMigrationRepository$migrateAppHome$10;
        if(d0 instanceof net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository.migrateAppHome.1) {
            appHomeMigrationRepository$migrateAppHome$10 = (net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository.migrateAppHome.1)d0;
            int v = appHomeMigrationRepository$migrateAppHome$10.label;
            if((v & 0x80000000) == 0) {
                appHomeMigrationRepository$migrateAppHome$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    boolean Z$0;
                    boolean Z$1;
                    int label;
                    Object result;

                    {
                        AppHomeMigrationRepository.this = appHomeMigrationRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppHomeMigrationRepository.this.migrateAppHome(this);
                    }
                };
            }
            else {
                appHomeMigrationRepository$migrateAppHome$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeMigrationRepository$migrateAppHome$10 = new ContinuationImpl(d0) {
                Object L$0;
                boolean Z$0;
                boolean Z$1;
                int label;
                Object result;

                {
                    AppHomeMigrationRepository.this = appHomeMigrationRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppHomeMigrationRepository.this.migrateAppHome(this);
                }
            };
        }
        Object object0 = appHomeMigrationRepository$migrateAppHome$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(appHomeMigrationRepository$migrateAppHome$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeMigrationRepository$migrateAppHome$10.label = 1;
                object0 = this.b(appHomeMigrationRepository$migrateAppHome$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                z = appHomeMigrationRepository$migrateAppHome$10.Z$0;
                r.throwOnFailure(object0);
                goto label_39;
            }
            case 3: {
                z = appHomeMigrationRepository$migrateAppHome$10.Z$0;
                appHome1 = (AppHome)appHomeMigrationRepository$migrateAppHome$10.L$0;
                r.throwOnFailure(object0);
                goto label_49;
            }
            case 4: {
                AppHome appHome0 = (AppHome)appHomeMigrationRepository$migrateAppHome$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((Boolean)object0).booleanValue()) {
            return L.INSTANCE;
        }
        appHomeMigrationRepository$migrateAppHome$10.Z$0 = false;
        appHomeMigrationRepository$migrateAppHome$10.label = 2;
        Object object2 = this.a(appHomeMigrationRepository$migrateAppHome$10);
        if(object2 == object1) {
            return object1;
        }
        z = false;
        object0 = object2;
    label_39:
        if(((AppHome)object0) == null) {
            return L.INSTANCE;
        }
        appHomeMigrationRepository$migrateAppHome$10.L$0 = i.nullOutSpilledVariable(((AppHome)object0));
        appHomeMigrationRepository$migrateAppHome$10.Z$0 = z;
        appHomeMigrationRepository$migrateAppHome$10.label = 3;
        Object object3 = this.c(((AppHome)object0), appHomeMigrationRepository$migrateAppHome$10);
        if(object3 == object1) {
            return object1;
        }
        appHome1 = (AppHome)object0;
        object0 = object3;
    label_49:
        if(((Boolean)object0).booleanValue()) {
            appHomeMigrationRepository$migrateAppHome$10.L$0 = null;
            appHomeMigrationRepository$migrateAppHome$10.Z$0 = z;
            appHomeMigrationRepository$migrateAppHome$10.Z$1 = true;
            appHomeMigrationRepository$migrateAppHome$10.label = 4;
            return UserDataStoreManager.INSTANCE.put("appHomeMigrated", O7.a.boxBoolean(true), appHomeMigrationRepository$migrateAppHome$10) == object1 ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public final Object resetMigrationForDev(kotlin.coroutines.d d0) {
        Object object3;
        net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository.resetMigrationForDev.1 appHomeMigrationRepository$resetMigrationForDev$10;
        if(d0 instanceof net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository.resetMigrationForDev.1) {
            appHomeMigrationRepository$resetMigrationForDev$10 = (net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository.resetMigrationForDev.1)d0;
            int v = appHomeMigrationRepository$resetMigrationForDev$10.label;
            if((v & 0x80000000) == 0) {
                appHomeMigrationRepository$resetMigrationForDev$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        AppHomeMigrationRepository.this = appHomeMigrationRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppHomeMigrationRepository.this.resetMigrationForDev(this);
                    }
                };
            }
            else {
                appHomeMigrationRepository$resetMigrationForDev$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeMigrationRepository$resetMigrationForDev$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                boolean Z$0;
                int label;
                Object result;

                {
                    AppHomeMigrationRepository.this = appHomeMigrationRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppHomeMigrationRepository.this.resetMigrationForDev(this);
                }
            };
        }
        Object object0 = appHomeMigrationRepository$resetMigrationForDev$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(appHomeMigrationRepository$resetMigrationForDev$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    h h0 = this.a.deleteMigrated();
                    appHomeMigrationRepository$resetMigrationForDev$10.L$0 = null;
                    appHomeMigrationRepository$resetMigrationForDev$10.I$0 = 0;
                    appHomeMigrationRepository$resetMigrationForDev$10.label = 1;
                    object0 = j.first(h0, appHomeMigrationRepository$resetMigrationForDev$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    object3 = Result.constructor-impl(((EmptyDTO)object0));
                    goto label_30;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                AppHomeMigrationRepository appHomeMigrationRepository0 = (AppHomeMigrationRepository)appHomeMigrationRepository$resetMigrationForDev$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = Result.constructor-impl(((EmptyDTO)object0));
                    goto label_30;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            case 2: {
                Object object2 = (Boolean)appHomeMigrationRepository$resetMigrationForDev$10.L$0;
                r.throwOnFailure(object0);
                return object2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object3 = Result.constructor-impl(r.createFailure(throwable0));
    label_30:
        Boolean boolean0 = O7.a.boxBoolean(Result.isSuccess-impl(object3));
        appHomeMigrationRepository$resetMigrationForDev$10.L$0 = boolean0;
        appHomeMigrationRepository$resetMigrationForDev$10.Z$0 = boolean0.booleanValue();
        appHomeMigrationRepository$resetMigrationForDev$10.I$0 = 0;
        appHomeMigrationRepository$resetMigrationForDev$10.label = 2;
        return UserDataStoreManager.INSTANCE.put("appHomeMigrated", O7.a.boxBoolean(false), appHomeMigrationRepository$resetMigrationForDev$10) == object1 ? object1 : boolean0;
    }
}

