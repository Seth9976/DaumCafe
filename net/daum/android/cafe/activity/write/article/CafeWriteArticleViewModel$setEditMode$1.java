package net.daum.android.cafe.activity.write.article;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.write.article.data.Mode;
import net.daum.android.cafe.activity.write.article.data.dto.ArticleForModify;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel$setEditMode$1", f = "CafeWriteArticleViewModel.kt", i = {}, l = {0x106, 0x108, 0x10D, 0x110, 275}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleViewModel.setEditMode.1 extends SuspendLambda implements p {
    final ArticleForModify $result;
    int label;

    public CafeWriteArticleViewModel.setEditMode.1(ArticleForModify articleForModify0, CafeWriteArticleViewModel cafeWriteArticleViewModel0, kotlin.coroutines.d d0) {
        this.$result = articleForModify0;
        CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CafeWriteArticleViewModel.setEditMode.1(this.$result, CafeWriteArticleViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleViewModel.setEditMode.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!this.$result.isScrapped()) {
                    if(this.$result.isNotMineButManagerOrAdmin()) {
                        this.label = 1;
                        if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getEditMode(), Mode.ReadOnly, this) == object1) {
                            return object1;
                        }
                    }
                    else if(this.$result.isNotMineButMasterMemberHasModifyPermmision()) {
                        this.label = 2;
                        if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getEditMode(), Mode.Editable, this) == object1) {
                            return object1;
                        }
                    }
                }
                else if(this.$result.isManagerOrAdmin()) {
                    this.label = 3;
                    if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getEditMode(), Mode.ReadOnly, this) == object1) {
                        return object1;
                    }
                }
                else if(this.$result.isNotMineButMasterMemberHasModifyPermmision()) {
                    this.label = 4;
                    if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getEditMode(), Mode.TitleEditable, this) == object1) {
                        return object1;
                    }
                }
                else {
                    this.label = 5;
                    if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getEditMode(), Mode.UnEditable, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

