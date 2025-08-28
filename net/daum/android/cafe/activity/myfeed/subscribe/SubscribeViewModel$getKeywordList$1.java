package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.daum.android.cafe.model.KeywordWordList;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SubscribeViewModel.getKeywordList.1 extends FunctionReferenceImpl implements l {
    public SubscribeViewModel.getKeywordList.1(Object object0) {
        super(1, object0, SubscribeViewModel.class, "handleKeywordList", "handleKeywordList(Lnet/daum/android/cafe/model/KeywordWordList;)V", 0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((KeywordWordList)object0));
        return L.INSTANCE;
    }

    public final void invoke(KeywordWordList keywordWordList0) {
        A.checkNotNullParameter(keywordWordList0, "p0");
        SubscribeViewModel.access$handleKeywordList(((SubscribeViewModel)this.receiver), keywordWordList0);
    }
}

