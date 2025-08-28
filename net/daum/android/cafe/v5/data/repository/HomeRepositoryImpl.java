package net.daum.android.cafe.v5.data.repository;

import Cc.a;
import Dc.f;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.M;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.AndroidVersionInfo;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.model.InitNotice;
import net.daum.android.cafe.util.UpdateUtils;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.data.model.home.HomeCategoryTypeDTO;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;
import net.daum.android.cafe.v5.domain.model.home.HomeNoticeItemModel;

public final class HomeRepositoryImpl implements f {
    public static final int $stable = 8;
    public final CafeDataStore a;
    public final a b;

    public HomeRepositoryImpl(CafeDataStore cafeDataStore0, a a0) {
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        A.checkNotNullParameter(a0, "homeApi");
        super();
        this.a = cafeDataStore0;
        this.b = a0;
    }

    public static final h access$getHomeItems(HomeRepositoryImpl homeRepositoryImpl0, int v, boolean z, String s) {
        return new C(homeRepositoryImpl0.b.getAppHome(v), z, s);
    }

    public static final Object access$getHomeLastQuickIconType(HomeRepositoryImpl homeRepositoryImpl0, d d0) {
        return j.first(homeRepositoryImpl0.a.getHomeLastQuickIconType(), d0);
    }

    public static final Object access$getInitInfo(HomeRepositoryImpl homeRepositoryImpl0, d d0) {
        return j.firstOrNull(homeRepositoryImpl0.a.getInitInfo(), d0);
    }

    public static final boolean access$isAppUpdatable(HomeRepositoryImpl homeRepositoryImpl0, InitInfo initInfo0) {
        homeRepositoryImpl0.getClass();
        if(initInfo0 != null) {
            AndroidVersionInfo androidVersionInfo0 = initInfo0.getAndroidVersionInfo();
            if(androidVersionInfo0 != null) {
                String s = androidVersionInfo0.getLastestVersionCode();
                if(s != null) {
                    Integer integer0 = M.toIntOrNull(s);
                    return integer0 == null ? false : UpdateUtils.INSTANCE.isNeedUpdate(integer0.intValue());
                }
            }
        }
        return false;
    }

    public static final HomeNoticeItemModel access$toNoticeItem(HomeRepositoryImpl homeRepositoryImpl0, InitInfo initInfo0) {
        homeRepositoryImpl0.getClass();
        if(initInfo0 != null) {
            InitNotice initNotice0 = initInfo0.getNotice();
            if(initNotice0 != null) {
                String s = initNotice0.getTitle();
                if(s == null || s.length() <= 0) {
                    initNotice0 = null;
                }
                if(initNotice0 != null) {
                    String s1 = initNotice0.getTitle();
                    A.checkNotNullExpressionValue(s1, "getTitle(...)");
                    return new HomeNoticeItemModel(s1, (initNotice0.getPermlink() == null ? "" : initNotice0.getPermlink()), initNotice0);
                }
            }
        }
        return null;
    }

    @Override  // Dc.f
    public h checkCafeMemberExist(String s) {
        A.checkNotNullParameter(s, "grpId");
        return new B(this.b.checkCafeMemberExist(s));
    }

    @Override  // Dc.f
    public h getHomeItems(int v) {
        return j.flow(new p(v, null) {
            final int $page;
            private Object L$0;
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;

            {
                HomeRepositoryImpl.this = homeRepositoryImpl0;
                this.$page = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1(HomeRepositoryImpl.this, this.$page, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeItems.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                InitInfo initInfo1;
                boolean z;
                i i0 = (i)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = HomeRepositoryImpl.access$getInitInfo(HomeRepositoryImpl.this, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_15;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_15:
                        z = HomeRepositoryImpl.access$isAppUpdatable(HomeRepositoryImpl.this, ((InitInfo)object0));
                        this.L$0 = i0;
                        this.L$1 = (InitInfo)object0;
                        this.Z$0 = z;
                        this.label = 2;
                        Object object2 = HomeRepositoryImpl.access$getHomeLastQuickIconType(HomeRepositoryImpl.this, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        initInfo1 = (InitInfo)object0;
                        object0 = object2;
                        break;
                    }
                    case 2: {
                        z = this.Z$0;
                        initInfo1 = (InitInfo)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        String s = (String)this.L$2;
                        InitInfo initInfo0 = (InitInfo)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                D d0 = new D(HomeRepositoryImpl.access$getHomeItems(HomeRepositoryImpl.this, this.$page, z, ((String)object0)), this.$page, HomeRepositoryImpl.this, initInfo1);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = O7.i.nullOutSpilledVariable(((String)object0));
                this.Z$0 = z;
                this.label = 3;
                return j.emitAll(i0, d0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    @Override  // Dc.f
    public h getHomeQuickIcons(boolean z) {
        return j.flow(new p(z, null) {
            final boolean $clearCache;
            private Object L$0;
            Object L$1;
            int label;

            {
                HomeRepositoryImpl.this = homeRepositoryImpl0;
                this.$clearCache = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeQuickIcons.1(HomeRepositoryImpl.this, this.$clearCache, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl.getHomeQuickIcons.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0 = (i)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = HomeRepositoryImpl.access$getHomeLastQuickIconType(HomeRepositoryImpl.this, this);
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
                        String s = (String)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                E e0 = new E(HomeRepositoryImpl.this.b.getAppHomeQuickIcons(this.$clearCache), ((String)object0));
                this.L$0 = null;
                this.L$1 = O7.i.nullOutSpilledVariable(((String)object0));
                this.label = 2;
                return j.emitAll(i0, e0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    @Override  // Dc.f
    public h getHotPlaces(List list0) {
        A.checkNotNullParameter(list0, "grpCodes");
        return list0.isEmpty() ? new F(this.b.getHotPlaces()) : new F(this.b.getHotPlacesWithGrpCodes(list0));
    }

    @Override  // Dc.f
    public h getSpecificCategoryPopularArticle(String s, long v, HomeCategoryTypeModel homeCategoryTypeModel0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(homeCategoryTypeModel0, "categoryType");
        HomeCategoryTypeDTO homeCategoryTypeDTO0 = HomeCategoryTypeDTO.Companion.fromModel(homeCategoryTypeModel0);
        return new G(this.b.getSpecificCategoryPopularArticle(homeCategoryTypeDTO0, v, s));
    }

    @Override  // Dc.f
    public h getTrends() {
        return new H(this.b.getTrends());
    }
}

