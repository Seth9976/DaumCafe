package net.daum.android.cafe.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import net.daum.android.cafe.exception.ExceptionCode;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004¨\u0006\u0005"}, d2 = {"net/daum/android/cafe/model/RequestResult$Companion$resultExcetionCodeMap$1", "Ljava/util/HashMap;", "", "Lnet/daum/android/cafe/exception/ExceptionCode;", "Lkotlin/collections/HashMap;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RequestResult.Companion.resultExcetionCodeMap.1 extends HashMap {
    public RequestResult.Companion.resultExcetionCodeMap.1() {
        super();
        this.put(40001, ExceptionCode.API_CAFE_NOT_EXISTS);
        this.put(40000, ExceptionCode.MCAFE_FOLDER_DELREADY);
        this.put(44409, ExceptionCode.DUPLICATION_KEYWORD_ADD_ERROR);
        this.put(44410, ExceptionCode.MAX_KEYWORD_ADD_ERROR);
        this.put(0xAD7D, ExceptionCode.INVALID_KEYWORD_ADD_ERROR);
        this.put(60005, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS);
        this.put(60006, ExceptionCode.MCAFE_BBS_BULLETIN_READ_DELALREADY);
        this.put(60013, ExceptionCode.MCAFE_CREATE_CHAT_FAILED);
    }

    public boolean containsKey(Integer integer0) {
        return super.containsKey(integer0);
    }

    @Override
    public final boolean containsKey(Object object0) {
        return object0 instanceof Integer ? this.containsKey(((Integer)object0)) : false;
    }

    @Override
    public final boolean containsValue(Object object0) {
        return object0 instanceof ExceptionCode ? this.containsValue(((ExceptionCode)object0)) : false;
    }

    public boolean containsValue(ExceptionCode exceptionCode0) {
        return super.containsValue(exceptionCode0);
    }

    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    @Override
    public final Object get(Object object0) {
        return !(object0 instanceof Integer) ? null : this.get(((Integer)object0));
    }

    public ExceptionCode get(Integer integer0) {
        return (ExceptionCode)super.get(integer0);
    }

    public final ExceptionCode get(Object object0) {
        return object0 instanceof Integer ? this.get(((Integer)object0)) : null;
    }

    public Set getEntries() {
        return super.entrySet();
    }

    public Set getKeys() {
        return super.keySet();
    }

    @Override
    public final Object getOrDefault(Object object0, Object object1) {
        return !(object0 instanceof Integer) ? object1 : this.getOrDefault(((Integer)object0), ((ExceptionCode)object1));
    }

    public ExceptionCode getOrDefault(Integer integer0, ExceptionCode exceptionCode0) {
        return (ExceptionCode)super.getOrDefault(integer0, exceptionCode0);
    }

    public final ExceptionCode getOrDefault(Object object0, ExceptionCode exceptionCode0) {
        return object0 instanceof Integer ? this.getOrDefault(((Integer)object0), exceptionCode0) : exceptionCode0;
    }

    public int getSize() {
        return super.size();
    }

    public Collection getValues() {
        return super.values();
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public final Object remove(Object object0) {
        return !(object0 instanceof Integer) ? null : this.remove(((Integer)object0));
    }

    public ExceptionCode remove(Integer integer0) {
        return (ExceptionCode)super.remove(integer0);
    }

    public final ExceptionCode remove(Object object0) {
        return object0 instanceof Integer ? this.remove(((Integer)object0)) : null;
    }

    public boolean remove(Integer integer0, ExceptionCode exceptionCode0) {
        return super.remove(integer0, exceptionCode0);
    }

    @Override
    public final boolean remove(Object object0, Object object1) {
        if(!(object0 instanceof Integer)) {
            return false;
        }
        return object1 instanceof ExceptionCode ? this.remove(((Integer)object0), ((ExceptionCode)object1)) : false;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public final Collection values() {
        return this.getValues();
    }
}

