package com.kakao.digitalitem.image.lib;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;

class ItemImageDecodeExecutor.1 extends ConcurrentHashMap {
    public ItemImageDecodeExecutor.1(B b0, int v) {
        B.this = b0;
        super(v);
    }

    @Override
    public Object put(Object object0, Object object1) {
        return this.put(((Integer)object0), ((Future)object1));
    }

    public Future put(Integer integer0, Future future0) {
        if(this.size() >= 500) {
            for(Object object0: this.keySet()) {
                if(this.removeFutureIfDone(((int)(((Integer)object0))))) {
                    break;
                }
            }
        }
        return (Future)super.put(integer0, future0);
    }

    private boolean removeFutureIfDone(int v) {
        Future future0 = (Future)this.get(v);
        if(future0 != null && future0.isDone()) {
            this.remove(v);
            return true;
        }
        return false;
    }
}

