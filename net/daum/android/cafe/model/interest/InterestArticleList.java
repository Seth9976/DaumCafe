package net.daum.android.cafe.model.interest;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class InterestArticleList implements Collection {
    private int cafeArticleCount;
    private static Comparator comparator;
    private boolean hasMore;
    private List interestArticleList;
    private Map originMap;
    private int totalArticleCount;

    static {
        InterestArticleList.comparator = new Comparator() {
            {
                super();
            }

            public int compare(Long long0, Long long1) {
                if(((long)long0) > ((long)long1)) {
                    return -1;
                }
                return ((long)long0) >= ((long)long1) ? 0 : 1;
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.compare(((Long)object0), ((Long)object1));
            }
        };
    }

    public InterestArticleList() {
        super();
        this.hasMore = false;
        this.originMap = new TreeMap(InterestArticleList.comparator);
    }

    @Override
    public boolean add(Object object0) {
        return this.add(((InterestArticle)object0));
    }

    public boolean add(InterestArticle interestArticle0) {
        __monitor_enter(this);
        try {
            if(interestArticle0 != null) {
                if(!this.originMap.containsKey(interestArticle0.getId())) {
                    this.originMap.put(interestArticle0.getId(), interestArticle0);
                    goto label_8;
                }
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return true;
    label_10:
        __monitor_exit(this);
        return false;
    label_12:
        __monitor_exit(this);
        return false;
    }

    @Override
    public boolean addAll(Collection collection0) {
        boolean z;
        __monitor_enter(this);
        try {
            z = false;
            Iterator iterator0 = collection0.iterator();
            while(true) {
            label_3:
                if(!iterator0.hasNext()) {
                    goto label_12;
                }
                Object object0 = iterator0.next();
                if(this.add(((InterestArticle)object0))) {
                    break;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        z = true;
        goto label_3;
    label_12:
        __monitor_exit(this);
        return z;
    }

    @Override
    public void clear() {
        __monitor_enter(this);
        try {
            this.originMap.clear();
            this.cafeArticleCount = 0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public boolean contains(Object object0) {
        boolean z;
        __monitor_enter(this);
        try {
            z = this.originMap.containsValue(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        __monitor_enter(this);
        try {
            Iterator iterator0 = collection0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_12;
                }
                Object object0 = iterator0.next();
                if(!this.contains(object0)) {
                    break;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
    label_12:
        __monitor_exit(this);
        return true;
    }

    public int getCafeArticleCount() {
        return this.cafeArticleCount;
    }

    public List getInterestArticleList() {
        if(this.interestArticleList == null) {
            this.interestArticleList = new ArrayList(0);
        }
        return this.interestArticleList;
    }

    public int getTotalArticleCount() {
        return this.totalArticleCount;
    }

    public boolean hasMore() {
        return this.hasMore;
    }

    @Override
    public boolean isEmpty() {
        return this.originMap.isEmpty();
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0;
        __monitor_enter(this);
        try {
            iterator0 = new ArrayList(this.originMap.values()).iterator();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return iterator0;
    }

    @Override
    public boolean remove(Object object0) {
        boolean z = false;
        __monitor_enter(this);
        try {
            if(object0 instanceof InterestArticle) {
                if(this.originMap.remove(((InterestArticle)object0).getId()) != null) {
                    z = true;
                }
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return z;
    label_11:
        __monitor_exit(this);
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        boolean z;
        __monitor_enter(this);
        try {
            z = false;
            Iterator iterator0 = collection0.iterator();
            while(true) {
            label_3:
                if(!iterator0.hasNext()) {
                    goto label_12;
                }
                Object object0 = iterator0.next();
                if(this.remove(object0)) {
                    break;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        z = true;
        goto label_3;
    label_12:
        __monitor_exit(this);
        return z;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        boolean z;
        __monitor_enter(this);
        try {
            z = false;
            Iterator iterator0 = collection0.iterator();
            while(true) {
            label_3:
                if(!iterator0.hasNext()) {
                    goto label_12;
                }
                Object object0 = iterator0.next();
                if(!collection0.contains(object0) && this.remove(object0)) {
                    break;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        z = true;
        goto label_3;
    label_12:
        __monitor_exit(this);
        return z;
    }

    private void setInterestArticleCount(InterestArticleListResult interestArticleListResult0) {
        if(interestArticleListResult0.isValidTotalArticleCount()) {
            this.totalArticleCount = interestArticleListResult0.getTotalArticleCount();
        }
        if(interestArticleListResult0.isValidCafeArticleCount()) {
            this.cafeArticleCount = interestArticleListResult0.getCafeArticleCount();
        }
    }

    public void setInterestArticleInfo(InterestArticleListResult interestArticleListResult0) {
        this.setInterestArticleCount(interestArticleListResult0);
        this.addAll(interestArticleListResult0.getArticleList());
        this.interestArticleList = new ArrayList(this);
        this.hasMore = interestArticleListResult0.hasMore();
    }

    @Override
    public int size() {
        return this.originMap.size();
    }

    @Override
    public Object[] toArray() {
        Object[] arr_object;
        __monitor_enter(this);
        try {
            arr_object = this.originMap.values().toArray();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_object;
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        Object[] arr_object1;
        __monitor_enter(this);
        try {
            arr_object1 = this.originMap.values().toArray(arr_object);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_object1;
    }
}

