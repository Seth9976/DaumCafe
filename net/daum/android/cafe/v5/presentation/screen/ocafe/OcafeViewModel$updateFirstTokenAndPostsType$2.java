package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.presentation.model.OcafeMainHomeItemList;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel$updateFirstTokenAndPostsType$2", f = "OcafeViewModel.kt", i = {}, l = {0x10B, 0x10C}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeViewModel.updateFirstTokenAndPostsType.2 extends SuspendLambda implements p {
    final OcafeMainHomeItemList $items;
    int label;

    public OcafeViewModel.updateFirstTokenAndPostsType.2(OcafeMainHomeItemList ocafeMainHomeItemList0, kotlin.coroutines.d d0) {
        this.$items = ocafeMainHomeItemList0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeViewModel.updateFirstTokenAndPostsType.2(this.$items, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeViewModel.updateFirstTokenAndPostsType.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        String s = "";
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                SettingManager settingManager0 = SettingManager.INSTANCE;
                String s1 = this.$items.getFirstToken();
                if(s1 == null) {
                    s1 = "";
                }
                this.label = 1;
                if(settingManager0.setFirstTokenOfOcafeMainFeed(s1, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        SettingManager settingManager1 = SettingManager.INSTANCE;
        String s2 = this.$items.getPostsType();
        if(s2 != null) {
            s = s2;
        }
        this.label = 2;
        return settingManager1.setPostsTypeOfOcafeMainFeed(s, this) == object1 ? object1 : L.INSTANCE;
    }
}

