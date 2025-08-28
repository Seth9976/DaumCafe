package net.daum.android.cafe.activity.setting.keyword;

import A7.g;
import Kd.d;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.SuggestedKeywords;
import ob.m;

public final class b implements g {
    public final int b;
    public final h c;

    public b(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                mb.b b1 = this.c.i;
                if(b1 != null) {
                    b1.onSuggestKeywordsFail(((Exception)(((Throwable)object0))));
                }
                return;
            }
            case 1: {
                h h0 = this.c;
                mb.b b2 = h0.i;
                if(b2 != null) {
                    b2.getCafesSuccess(((Cafes)object0));
                }
                m m0 = h0.j;
                if(m0 != null) {
                    d d0 = m0.getProgress();
                    if(d0 != null) {
                        d0.hide();
                    }
                }
                return;
            }
            case 2: {
                h h1 = this.c;
                mb.b b3 = h1.i;
                if(b3 != null) {
                    b3.onCafesFail(((Exception)(((Throwable)object0))));
                }
                m m1 = h1.j;
                if(m1 != null) {
                    d d1 = m1.getProgress();
                    if(d1 != null) {
                        d1.hide();
                    }
                }
                return;
            }
            case 3: {
                h h2 = this.c;
                mb.b b4 = h2.i;
                if(b4 != null) {
                    b4.getBoardSuccess(((Boards)object0));
                }
                m m2 = h2.j;
                if(m2 != null) {
                    d d2 = m2.getProgress();
                    if(d2 != null) {
                        d2.hide();
                    }
                }
                return;
            }
            case 4: {
                h h3 = this.c;
                mb.b b5 = h3.i;
                if(b5 != null) {
                    b5.onBoardListFail(((Exception)(((Throwable)object0))));
                }
                m m3 = h3.j;
                if(m3 != null) {
                    d d3 = m3.getProgress();
                    if(d3 != null) {
                        d3.hide();
                    }
                }
                return;
            }
            default: {
                mb.b b0 = this.c.i;
                if(b0 != null) {
                    b0.getSuggestKeywordsSuccess(((SuggestedKeywords)object0));
                }
            }
        }
    }
}

