package ib;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.interest.InterestArticleList;
import net.daum.android.cafe.model.interest.InterestArticleListResult;
import net.daum.android.cafe.model.interest.InterestCafeList;
import net.daum.android.cafe.util.x0;

public final class a implements g {
    public final int b;
    public final b c;

    public a(b b0, int v) {
        this.b = v;
        this.c = b0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                Throwable throwable1 = (Throwable)object0;
                this.c.b.dismiss();
                x0.showToast(this.c.a, Z0.InterestArticleSettingFragment_failed_to_set_interest_article);
                return;
            }
            case 1: {
                this.c.b.dismiss();
                InterestArticleList interestArticleList0 = this.c.d;
                interestArticleList0.setInterestArticleInfo(((InterestArticleListResult)object0));
                jb.a a1 = this.c.c;
                if(a1 != null) {
                    a1.onGetMoreInterestArticleList(interestArticleList0);
                }
                return;
            }
            case 2: {
                Throwable throwable2 = (Throwable)object0;
                this.c.b.dismiss();
                jb.a a2 = this.c.c;
                if(a2 != null) {
                    a2.onFailed(null);
                }
                return;
            }
            case 3: {
                this.c.b.dismiss();
                jb.a a3 = this.c.c;
                if(a3 != null) {
                    a3.onGetCafeList(((InterestCafeList)object0).getCafeList());
                }
                return;
            }
            case 4: {
                Throwable throwable3 = (Throwable)object0;
                this.c.b.dismiss();
                x0.showToast(this.c.a, Z0.InterestArticleSettingFragment_cafe_list_load_error);
                return;
            }
            case 5: {
                this.c.b.dismiss();
                InterestArticleList interestArticleList1 = this.c.d;
                interestArticleList1.setInterestArticleInfo(((InterestArticleListResult)object0));
                jb.a a4 = this.c.c;
                if(a4 != null) {
                    if(interestArticleList1.isEmpty()) {
                        a4.onFailed(ExceptionCode.INTEREST_FEED_LIST_NOT_EXIST.getErrorLayoutType());
                        return;
                    }
                    a4.onGetInterestArticleList(interestArticleList1);
                }
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                this.c.b.dismiss();
                jb.a a0 = this.c.c;
                if(a0 != null) {
                    a0.onFailed(ExceptionCode.INTEREST_FEED_LIST_LOAD_ERROR.getErrorLayoutType());
                }
            }
        }
    }
}

