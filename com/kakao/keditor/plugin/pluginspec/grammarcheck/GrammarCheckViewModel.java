package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import U7.l;
import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import com.kakao.keditor.plugin.itemspec.grammarcheck.KeditorGrammarError;
import com.kakao.keditor.plugin.itemspec.grammarcheck.SentenceGrammarCheck;
import com.kakao.keditor.plugin.itemspec.grammarcheck.SingleGrammarCheck;
import com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010+\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u0002\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001A\u00020\u00062\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0017\u001A\u00020\u00062\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\n2\u0018\u0010\u0016\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n\u0012\u0004\u0012\u00020\u00060\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0019\u0010\bJ\u0015\u0010\u001B\u001A\u00020\u00062\u0006\u0010\u001A\u001A\u00020\u0015\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0015\u0010\u001E\u001A\u00020\u00062\u0006\u0010\u001D\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001E\u0010\u0011J\r\u0010\u001F\u001A\u00020\u0006\u00A2\u0006\u0004\b\u001F\u0010\bR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010 R\u001D\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u000E0!8\u0006\u00A2\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%R\u001A\u0010\'\u001A\b\u0012\u0004\u0012\u00020&0!8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\'\u0010#R\u001C\u0010)\u001A\b\u0012\u0004\u0012\u00020\u00150(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001A\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u001C\u0010.\u001A\b\u0012\u0004\u0012\u00020\u00150-8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00101\u001A\b\u0012\u0004\u0012\u00020&0!8F\u00A2\u0006\u0006\u001A\u0004\b0\u0010%R\u0017\u00103\u001A\b\u0012\u0004\u0012\u00020\u00150(8F\u00A2\u0006\u0006\u001A\u0004\b2\u0010\rR\u0013\u00106\u001A\u0004\u0018\u00010\u00158F\u00A2\u0006\u0006\u001A\u0004\b4\u00105\u00A8\u00067"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckViewModel;", "Landroidx/lifecycle/D0;", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "repository", "<init>", "(Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;)V", "Lkotlin/L;", "fetchOriginalCDMJson", "()V", "removeCurrentGrammarError", "", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/SingleGrammarCheck;", "getSavedGrammarCheckErrors", "()Ljava/util/List;", "", "cdmJson", "saveCDMData", "(Ljava/lang/String;)V", "Lcom/kakao/keditor/plugin/itemspec/paragraph/GrammarCheckTextItem;", "items", "Lkotlin/Function1;", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "afterInit", "initGrammarErrors", "(Ljava/util/List;LU7/l;)V", "iterateToNextGrammarError", "target", "onGrammarErrorClicked", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;)V", "edited", "editCurrentGrammarError", "updateGrammarIndex", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "Landroidx/lifecycle/X;", "originalCdmJson", "Landroidx/lifecycle/X;", "getOriginalCdmJson", "()Landroidx/lifecycle/X;", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarRequest;", "_grammarRequest", "", "_grammarErrors", "Ljava/util/List;", "_currentGrammarError", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "", "errorIterator", "Ljava/util/ListIterator;", "getGrammarRequest", "grammarRequest", "getRemainingGrammarErrors", "remainingGrammarErrors", "getCurrentGrammarError", "()Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "currentGrammarError", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarCheckViewModel extends D0 {
    private KeditorGrammarError _currentGrammarError;
    private List _grammarErrors;
    private final X _grammarRequest;
    private ListIterator errorIterator;
    private final X originalCdmJson;
    private final GrammarCheckRepository repository;

    public GrammarCheckViewModel(GrammarCheckRepository grammarCheckRepository0) {
        A.checkNotNullParameter(grammarCheckRepository0, "repository");
        super();
        this.repository = grammarCheckRepository0;
        this.originalCdmJson = new X();
        this._grammarRequest = new X();
        this._grammarErrors = new ArrayList();
        this.fetchOriginalCDMJson();
    }

    public final void editCurrentGrammarError(String s) {
        A.checkNotNullParameter(s, "edited");
        KeditorGrammarError keditorGrammarError0 = this._currentGrammarError;
        if(keditorGrammarError0 != null) {
            EditGrammarText editGrammarText0 = new EditGrammarText(keditorGrammarError0, s);
            this._grammarRequest.setValue(editGrammarText0);
            int v = s.length();
            int v1 = keditorGrammarError0.getGrammarError().getInput().length();
            while(true) {
                ListIterator listIterator0 = this.errorIterator;
                if(listIterator0 == null) {
                    A.throwUninitializedPropertyAccessException("errorIterator");
                    listIterator0 = null;
                }
                if(!listIterator0.hasNext()) {
                    break;
                }
                ListIterator listIterator1 = this.errorIterator;
                if(listIterator1 == null) {
                    A.throwUninitializedPropertyAccessException("errorIterator");
                    listIterator1 = null;
                }
                KeditorGrammarError keditorGrammarError1 = (KeditorGrammarError)listIterator1.next();
                if(!A.areEqual(keditorGrammarError1.getItem(), keditorGrammarError0.getItem()) || keditorGrammarError1.getItemInnerIndex() != keditorGrammarError0.getItemInnerIndex()) {
                    break;
                }
                keditorGrammarError1.setStartIndex(keditorGrammarError1.getStartIndex() + (v - v1));
            }
            do {
                ListIterator listIterator2 = this.errorIterator;
                if(listIterator2 == null) {
                    A.throwUninitializedPropertyAccessException("errorIterator");
                    listIterator2 = null;
                }
                if(!listIterator2.hasPrevious()) {
                    break;
                }
                ListIterator listIterator3 = this.errorIterator;
                if(listIterator3 == null) {
                    A.throwUninitializedPropertyAccessException("errorIterator");
                    listIterator3 = null;
                }
            }
            while(!A.areEqual(keditorGrammarError0, ((KeditorGrammarError)listIterator3.previous())));
            this.removeCurrentGrammarError();
            this.iterateToNextGrammarError();
        }
    }

    private final void fetchOriginalCDMJson() {
        String s = this.repository.getSavedCDMJson();
        this.originalCdmJson.setValue(s);
    }

    public final KeditorGrammarError getCurrentGrammarError() {
        return this._currentGrammarError;
    }

    public final X getGrammarRequest() {
        return this._grammarRequest;
    }

    public final X getOriginalCdmJson() {
        return this.originalCdmJson;
    }

    public final List getRemainingGrammarErrors() {
        return this._grammarErrors;
    }

    private final List getSavedGrammarCheckErrors() {
        GrammarCheckResponse grammarCheckResponse0 = this.repository.getGrammarCheckResult();
        if(grammarCheckResponse0 != null) {
            List list0 = grammarCheckResponse0.getSentences();
            if(list0 != null) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    n0.addAll(arrayList0, ((SentenceGrammarCheck)object0).getResult());
                }
                List list1 = new ArrayList();
                for(Object object1: arrayList0) {
                    if(!A.areEqual(((SingleGrammarCheck)object1).getEtype(), "no_error")) {
                        list1.add(object1);
                    }
                }
                return list1;
            }
        }
        return null;
    }

    public final void initGrammarErrors(List list0, l l0) {
        Iterator iterator3;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(l0, "afterInit");
        this._grammarErrors.clear();
        List list1 = this.getSavedGrammarCheckErrors();
        if(list1 != null) {
            Iterator iterator0 = list1.iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Iterator iterator1 = list0.iterator();
                while(iterator1.hasNext()) {
                    Object object1 = iterator1.next();
                    GrammarCheckTextItem grammarCheckTextItem0 = (GrammarCheckTextItem)object1;
                    int v = 0;
                    Iterator iterator2 = grammarCheckTextItem0.parseGrammarCheckTexts().iterator();
                alab1:
                    while(true) {
                        if(!iterator2.hasNext()) {
                            iterator3 = iterator1;
                            break;
                        }
                        Object object2 = iterator2.next();
                        if(v < 0) {
                            h0.throwIndexOverflow();
                        }
                        String s = (String)object2;
                        int v1 = 0;
                        int v2 = 0;
                        while(v2 >= 0) {
                            int v3 = T.indexOf$default(s, ((SingleGrammarCheck)object0).getInput(), v1, false, 4, null);
                            if(v3 >= 0) {
                                iterator3 = iterator1;
                                this._grammarErrors.add(new KeditorGrammarError(((SingleGrammarCheck)object0), grammarCheckTextItem0, v, v3, 0, 16, null));
                                if(iterator0.hasNext()) {
                                    v1 = ((SingleGrammarCheck)object0).getInput().length() + v3;
                                    object0 = iterator0.next();
                                    v2 = v3;
                                    iterator1 = iterator3;
                                    continue;
                                }
                                else {
                                    break alab1;
                                }
                            }
                            v2 = v3;
                        }
                        ++v;
                    }
                    iterator1 = iterator3;
                }
                this.errorIterator = this._grammarErrors.listIterator();
                l0.invoke(this.getRemainingGrammarErrors());
                return;
            }
            this.errorIterator = this._grammarErrors.listIterator();
            return;
        }
        this.errorIterator = this._grammarErrors.listIterator();
        l0.invoke(this.getRemainingGrammarErrors());
    }

    public final void iterateToNextGrammarError() {
        ListIterator listIterator0 = this.errorIterator;
        ListIterator listIterator1 = null;
        if(listIterator0 == null) {
            A.throwUninitializedPropertyAccessException("errorIterator");
            listIterator0 = null;
        }
        if(listIterator0.hasNext()) {
            ListIterator listIterator2 = this.errorIterator;
            if(listIterator2 == null) {
                A.throwUninitializedPropertyAccessException("errorIterator");
            }
            else {
                listIterator1 = listIterator2;
            }
            KeditorGrammarError keditorGrammarError0 = (KeditorGrammarError)listIterator1.next();
            KeditorGrammarError keditorGrammarError1 = this._currentGrammarError;
            this._currentGrammarError = keditorGrammarError0;
            ChangeFocusedGrammar changeFocusedGrammar0 = new ChangeFocusedGrammar(keditorGrammarError1, keditorGrammarError0);
            this._grammarRequest.setValue(changeFocusedGrammar0);
            return;
        }
        FinishGrammarCheck finishGrammarCheck0 = new FinishGrammarCheck(true);
        this._grammarRequest.setValue(finishGrammarCheck0);
    }

    public final void onGrammarErrorClicked(KeditorGrammarError keditorGrammarError0) {
        A.checkNotNullParameter(keditorGrammarError0, "target");
        this.errorIterator = this._grammarErrors.listIterator();
        while(true) {
            ListIterator listIterator0 = this.errorIterator;
            ListIterator listIterator1 = null;
            if(listIterator0 == null) {
                A.throwUninitializedPropertyAccessException("errorIterator");
                listIterator0 = null;
            }
            if(!listIterator0.hasNext()) {
                break;
            }
            ListIterator listIterator2 = this.errorIterator;
            if(listIterator2 == null) {
                A.throwUninitializedPropertyAccessException("errorIterator");
            }
            else {
                listIterator1 = listIterator2;
            }
            KeditorGrammarError keditorGrammarError1 = (KeditorGrammarError)listIterator1.next();
            if(A.areEqual(keditorGrammarError1, keditorGrammarError0)) {
                KeditorGrammarError keditorGrammarError2 = this._currentGrammarError;
                this._currentGrammarError = keditorGrammarError1;
                ChangeFocusedGrammar changeFocusedGrammar0 = new ChangeFocusedGrammar(keditorGrammarError2, keditorGrammarError1);
                this._grammarRequest.setValue(changeFocusedGrammar0);
                return;
            }
        }
    }

    private final void removeCurrentGrammarError() {
        ListIterator listIterator0 = this.errorIterator;
        if(listIterator0 == null) {
            A.throwUninitializedPropertyAccessException("errorIterator");
            listIterator0 = null;
        }
        listIterator0.remove();
        KeditorGrammarError keditorGrammarError0 = this._currentGrammarError;
        if(keditorGrammarError0 != null) {
            RemoveGrammarError removeGrammarError0 = new RemoveGrammarError(keditorGrammarError0);
            this._grammarRequest.setValue(removeGrammarError0);
            this._currentGrammarError = null;
        }
    }

    public final void saveCDMData(String s) {
        A.checkNotNullParameter(s, "cdmJson");
        this.repository.putSavedCDMJson(s);
    }

    public final void updateGrammarIndex() {
        int v = this._grammarErrors.size();
        UpdateGrammarIndex updateGrammarIndex0 = new UpdateGrammarIndex(s0.indexOf(this._grammarErrors, this._currentGrammarError), v);
        this._grammarRequest.setValue(updateGrammarIndex0);
    }
}

