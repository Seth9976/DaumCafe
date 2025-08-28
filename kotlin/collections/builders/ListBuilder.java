package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.G;
import kotlin.collections.f0;
import kotlin.collections.g;
import kotlin.collections.o;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000E\n\u0002\u0010)\n\u0000\n\u0002\u0010+\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u001E\n\u0002\b\u0011\n\u0002\u0010\u000E\n\u0002\b\u0015\b\u0000\u0018\u0000 Q*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0003QRSB\u0011\u0012\b\b\u0002\u0010\b\u001A\u00020\t\u00A2\u0006\u0004\b\n\u0010\u000BJ\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00028\u00000\u0013J\b\u0010\u0014\u001A\u00020\u0015H\u0002J\b\u0010\u0019\u001A\u00020\u0011H\u0016J\u0016\u0010\u001A\u001A\u00028\u00002\u0006\u0010\u001B\u001A\u00020\tH\u0096\u0002\u00A2\u0006\u0002\u0010\u001CJ\u001E\u0010\u001D\u001A\u00028\u00002\u0006\u0010\u001B\u001A\u00020\t2\u0006\u0010\u001E\u001A\u00028\u0000H\u0096\u0002\u00A2\u0006\u0002\u0010\u001FJ\u0015\u0010 \u001A\u00020\t2\u0006\u0010\u001E\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u0010!J\u0015\u0010\"\u001A\u00020\t2\u0006\u0010\u001E\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u0010!J\u000F\u0010#\u001A\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0002J\u000E\u0010%\u001A\b\u0012\u0004\u0012\u00028\u00000&H\u0016J\u0016\u0010%\u001A\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010\u001B\u001A\u00020\tH\u0016J\u0015\u0010\'\u001A\u00020\u00112\u0006\u0010\u001E\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u0010(J\u001D\u0010\'\u001A\u00020)2\u0006\u0010\u001B\u001A\u00020\t2\u0006\u0010\u001E\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u0010*J\u0016\u0010+\u001A\u00020\u00112\f\u0010,\u001A\b\u0012\u0004\u0012\u00028\u00000-H\u0016J\u001E\u0010+\u001A\u00020\u00112\u0006\u0010\u001B\u001A\u00020\t2\f\u0010,\u001A\b\u0012\u0004\u0012\u00028\u00000-H\u0016J\b\u0010.\u001A\u00020)H\u0016J\u0015\u0010/\u001A\u00028\u00002\u0006\u0010\u001B\u001A\u00020\tH\u0016\u00A2\u0006\u0002\u0010\u001CJ\u0015\u00100\u001A\u00020\u00112\u0006\u0010\u001E\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u0010(J\u0016\u00101\u001A\u00020\u00112\f\u0010,\u001A\b\u0012\u0004\u0012\u00028\u00000-H\u0016J\u0016\u00102\u001A\u00020\u00112\f\u0010,\u001A\b\u0012\u0004\u0012\u00028\u00000-H\u0016J\u001E\u00103\u001A\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00104\u001A\u00020\t2\u0006\u00105\u001A\u00020\tH\u0016J\'\u00106\u001A\b\u0012\u0004\u0012\u0002H70\r\"\u0004\b\u0001\u001072\f\u00108\u001A\b\u0012\u0004\u0012\u0002H70\rH\u0016\u00A2\u0006\u0002\u00109J\u0015\u00106\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\rH\u0016\u00A2\u0006\u0002\u0010:J\u0013\u0010;\u001A\u00020\u00112\b\u0010<\u001A\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010=\u001A\u00020\tH\u0016J\b\u0010>\u001A\u00020?H\u0016J\b\u0010@\u001A\u00020)H\u0002J\b\u0010A\u001A\u00020)H\u0002J\u0010\u0010B\u001A\u00020)2\u0006\u0010C\u001A\u00020\tH\u0002J\u0010\u0010D\u001A\u00020)2\u0006\u0010E\u001A\u00020\tH\u0002J\u0014\u0010F\u001A\u00020\u00112\n\u0010<\u001A\u0006\u0012\u0002\b\u00030\u0013H\u0002J\u0018\u0010G\u001A\u00020)2\u0006\u0010H\u001A\u00020\t2\u0006\u0010C\u001A\u00020\tH\u0002J\u001D\u0010I\u001A\u00020)2\u0006\u0010H\u001A\u00020\t2\u0006\u0010\u001E\u001A\u00028\u0000H\u0002\u00A2\u0006\u0002\u0010*J&\u0010J\u001A\u00020)2\u0006\u0010H\u001A\u00020\t2\f\u0010,\u001A\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010C\u001A\u00020\tH\u0002J\u0015\u0010K\u001A\u00028\u00002\u0006\u0010H\u001A\u00020\tH\u0002\u00A2\u0006\u0002\u0010\u001CJ\u0018\u0010L\u001A\u00020)2\u0006\u0010M\u001A\u00020\t2\u0006\u0010N\u001A\u00020\tH\u0002J.\u0010O\u001A\u00020\t2\u0006\u0010M\u001A\u00020\t2\u0006\u0010N\u001A\u00020\t2\f\u0010,\u001A\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010P\u001A\u00020\u0011H\u0002R\u0016\u0010\f\u001A\b\u0012\u0004\u0012\u00028\u00000\rX\u0082\u000E\u00A2\u0006\u0004\n\u0002\u0010\u000ER\u000E\u0010\u000F\u001A\u00020\tX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001A\u00020\t8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0017\u0010\u0018\u00A8\u0006T"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initialCapacity", "", "<init>", "(I)V", "backing", "", "[Ljava/lang/Object;", "length", "isReadOnly", "", "build", "", "writeReplace", "", "size", "getSize", "()I", "isEmpty", "get", "index", "(I)Ljava/lang/Object;", "set", "element", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "iterator", "", "listIterator", "", "add", "(Ljava/lang/Object;)Z", "", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "removeAt", "remove", "removeAll", "retainAll", "subList", "fromIndex", "toIndex", "toArray", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "other", "hashCode", "toString", "", "registerModification", "checkIsMutable", "ensureExtraCapacity", "n", "ensureCapacityInternal", "minCapacity", "contentEquals", "insertAtInternal", "i", "addAtInternal", "addAllInternal", "removeAtInternal", "removeRangeInternal", "rangeOffset", "rangeLength", "retainOrRemoveAllInternal", "retain", "Companion", "Itr", "BuilderSubList", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ListBuilder extends o implements Serializable, List, RandomAccess {
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0010)\n\u0000\n\u0002\u0010+\n\u0002\b\u0005\n\u0002\u0010\u001E\n\u0002\b\u0011\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\f\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001TBC\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u000E\u0010\r\u001A\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000\u0012\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00028\u00010\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0013\u001A\u00020\u0014H\u0002J\u0010\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018H\u0002J\b\u0010\u001C\u001A\u00020\u001DH\u0016J\u0016\u0010\u001E\u001A\u00028\u00012\u0006\u0010\u001F\u001A\u00020\u000BH\u0096\u0002\u00A2\u0006\u0002\u0010 J\u001E\u0010!\u001A\u00028\u00012\u0006\u0010\u001F\u001A\u00020\u000B2\u0006\u0010\"\u001A\u00028\u0001H\u0096\u0002\u00A2\u0006\u0002\u0010#J\u0015\u0010$\u001A\u00020\u000B2\u0006\u0010\"\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u0010%J\u0015\u0010&\u001A\u00020\u000B2\u0006\u0010\"\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u0010%J\u000F\u0010\'\u001A\b\u0012\u0004\u0012\u00028\u00010(H\u0096\u0002J\u000E\u0010)\u001A\b\u0012\u0004\u0012\u00028\u00010*H\u0016J\u0016\u0010)\u001A\b\u0012\u0004\u0012\u00028\u00010*2\u0006\u0010\u001F\u001A\u00020\u000BH\u0016J\u0015\u0010+\u001A\u00020\u001D2\u0006\u0010\"\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u0010,J\u001D\u0010+\u001A\u00020\u00162\u0006\u0010\u001F\u001A\u00020\u000B2\u0006\u0010\"\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u0010-J\u0016\u0010.\u001A\u00020\u001D2\f\u0010/\u001A\b\u0012\u0004\u0012\u00028\u000100H\u0016J\u001E\u0010.\u001A\u00020\u001D2\u0006\u0010\u001F\u001A\u00020\u000B2\f\u0010/\u001A\b\u0012\u0004\u0012\u00028\u000100H\u0016J\b\u00101\u001A\u00020\u0016H\u0016J\u0015\u00102\u001A\u00028\u00012\u0006\u0010\u001F\u001A\u00020\u000BH\u0016\u00A2\u0006\u0002\u0010 J\u0015\u00103\u001A\u00020\u001D2\u0006\u0010\"\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u0010,J\u0016\u00104\u001A\u00020\u001D2\f\u0010/\u001A\b\u0012\u0004\u0012\u00028\u000100H\u0016J\u0016\u00105\u001A\u00020\u001D2\f\u0010/\u001A\b\u0012\u0004\u0012\u00028\u000100H\u0016J\u001E\u00106\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u00107\u001A\u00020\u000B2\u0006\u00108\u001A\u00020\u000BH\u0016J\'\u00109\u001A\b\u0012\u0004\u0012\u0002H:0\t\"\u0004\b\u0002\u0010:2\f\u0010;\u001A\b\u0012\u0004\u0012\u0002H:0\tH\u0016\u00A2\u0006\u0002\u0010<J\u0015\u00109\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\tH\u0016\u00A2\u0006\u0002\u0010=J\u0013\u0010>\u001A\u00020\u001D2\b\u0010?\u001A\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010@\u001A\u00020\u000BH\u0016J\b\u0010A\u001A\u00020BH\u0016J\b\u0010C\u001A\u00020\u0016H\u0002J\b\u0010D\u001A\u00020\u0016H\u0002J\b\u0010E\u001A\u00020\u0016H\u0002J\u0014\u0010H\u001A\u00020\u001D2\n\u0010?\u001A\u0006\u0012\u0002\b\u00030IH\u0002J\u001D\u0010J\u001A\u00020\u00162\u0006\u0010K\u001A\u00020\u000B2\u0006\u0010\"\u001A\u00028\u0001H\u0002\u00A2\u0006\u0002\u0010-J&\u0010L\u001A\u00020\u00162\u0006\u0010K\u001A\u00020\u000B2\f\u0010/\u001A\b\u0012\u0004\u0012\u00028\u0001002\u0006\u0010M\u001A\u00020\u000BH\u0002J\u0015\u0010N\u001A\u00028\u00012\u0006\u0010K\u001A\u00020\u000BH\u0002\u00A2\u0006\u0002\u0010 J\u0018\u0010O\u001A\u00020\u00162\u0006\u0010P\u001A\u00020\u000B2\u0006\u0010Q\u001A\u00020\u000BH\u0002J.\u0010R\u001A\u00020\u000B2\u0006\u0010P\u001A\u00020\u000B2\u0006\u0010Q\u001A\u00020\u000B2\f\u0010/\u001A\b\u0012\u0004\u0012\u00028\u0001002\u0006\u0010S\u001A\u00020\u001DH\u0002R\u0016\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00010\tX\u0082\u000E\u00A2\u0006\u0004\n\u0002\u0010\u0012R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u000BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\r\u001A\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u000E\u001A\b\u0012\u0004\u0012\u00028\u00010\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001A\u00020\u000B8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u001BR\u0014\u0010F\u001A\u00020\u001D8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bF\u0010G\u00A8\u0006U"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "backing", "", "offset", "", "length", "parent", "root", "Lkotlin/collections/builders/ListBuilder;", "<init>", "([Ljava/lang/Object;IILkotlin/collections/builders/ListBuilder$BuilderSubList;Lkotlin/collections/builders/ListBuilder;)V", "[Ljava/lang/Object;", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "size", "getSize", "()I", "isEmpty", "", "get", "index", "(I)Ljava/lang/Object;", "set", "element", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "iterator", "", "listIterator", "", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "removeAt", "remove", "removeAll", "retainAll", "subList", "fromIndex", "toIndex", "toArray", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "other", "hashCode", "toString", "", "registerModification", "checkForComodification", "checkIsMutable", "isReadOnly", "()Z", "contentEquals", "", "addAtInternal", "i", "addAllInternal", "n", "removeAtInternal", "removeRangeInternal", "rangeOffset", "rangeLength", "retainOrRemoveAllInternal", "retain", "Itr", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class BuilderSubList extends o implements Serializable, List, RandomAccess {
        private Object[] backing;
        private int length;
        private final int offset;
        private final BuilderSubList parent;
        private final ListBuilder root;

        public BuilderSubList(Object[] arr_object, int v, int v1, BuilderSubList listBuilder$BuilderSubList0, ListBuilder listBuilder0) {
            A.checkNotNullParameter(arr_object, "backing");
            A.checkNotNullParameter(listBuilder0, "root");
            super();
            this.backing = arr_object;
            this.offset = v;
            this.length = v1;
            this.parent = listBuilder$BuilderSubList0;
            this.root = listBuilder0;
            this.modCount = listBuilder0.modCount;
        }

        @Override  // kotlin.collections.o
        public void add(int v, Object object0) {
            this.checkIsMutable();
            this.checkForComodification();
            g.Companion.checkPositionIndex$kotlin_stdlib(v, this.length);
            this.addAtInternal(this.offset + v, object0);
        }

        @Override
        public boolean add(Object object0) {
            this.checkIsMutable();
            this.checkForComodification();
            this.addAtInternal(this.offset + this.length, object0);
            return true;
        }

        @Override
        public boolean addAll(int v, Collection collection0) {
            A.checkNotNullParameter(collection0, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            g.Companion.checkPositionIndex$kotlin_stdlib(v, this.length);
            int v1 = collection0.size();
            this.addAllInternal(this.offset + v, collection0, v1);
            return v1 > 0;
        }

        @Override
        public boolean addAll(Collection collection0) {
            A.checkNotNullParameter(collection0, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            int v = collection0.size();
            this.addAllInternal(this.offset + this.length, collection0, v);
            return v > 0;
        }

        private final void addAllInternal(int v, Collection collection0, int v1) {
            this.registerModification();
            BuilderSubList listBuilder$BuilderSubList0 = this.parent;
            if(listBuilder$BuilderSubList0 == null) {
                this.root.addAllInternal(v, collection0, v1);
            }
            else {
                listBuilder$BuilderSubList0.addAllInternal(v, collection0, v1);
            }
            this.backing = this.root.backing;
            this.length += v1;
        }

        private final void addAtInternal(int v, Object object0) {
            this.registerModification();
            BuilderSubList listBuilder$BuilderSubList0 = this.parent;
            if(listBuilder$BuilderSubList0 == null) {
                this.root.addAtInternal(v, object0);
            }
            else {
                listBuilder$BuilderSubList0.addAtInternal(v, object0);
            }
            this.backing = this.root.backing;
            ++this.length;
        }

        private final void checkForComodification() {
            if(this.root.modCount != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void checkIsMutable() {
            if(this.isReadOnly()) {
                throw new UnsupportedOperationException();
            }
        }

        @Override
        public void clear() {
            this.checkIsMutable();
            this.checkForComodification();
            this.removeRangeInternal(this.offset, this.length);
        }

        private final boolean contentEquals(List list0) {
            return e.access$subarrayContentEquals(this.backing, this.offset, this.length, list0);
        }

        @Override
        public boolean equals(Object object0) {
            this.checkForComodification();
            return object0 == this || object0 instanceof List && this.contentEquals(((List)object0));
        }

        @Override
        public Object get(int v) {
            this.checkForComodification();
            g.Companion.checkElementIndex$kotlin_stdlib(v, this.length);
            return this.backing[this.offset + v];
        }

        @Override  // kotlin.collections.o
        public int getSize() {
            this.checkForComodification();
            return this.length;
        }

        @Override
        public int hashCode() {
            this.checkForComodification();
            return e.access$subarrayContentHashCode(this.backing, this.offset, this.length);
        }

        @Override
        public int indexOf(Object object0) {
            this.checkForComodification();
            for(int v = 0; v < this.length; ++v) {
                if(A.areEqual(this.backing[this.offset + v], object0)) {
                    return v;
                }
            }
            return -1;
        }

        @Override
        public boolean isEmpty() {
            this.checkForComodification();
            return this.length == 0;
        }

        private final boolean isReadOnly() {
            return this.root.isReadOnly;
        }

        @Override
        public Iterator iterator() {
            return this.listIterator(0);
        }

        @Override
        public int lastIndexOf(Object object0) {
            this.checkForComodification();
            for(int v = this.length - 1; v >= 0; --v) {
                if(A.areEqual(this.backing[this.offset + v], object0)) {
                    return v;
                }
            }
            return -1;
        }

        @Override
        public ListIterator listIterator() {
            return this.listIterator(0);
        }

        @Override
        public ListIterator listIterator(int v) {
            this.checkForComodification();
            g.Companion.checkPositionIndex$kotlin_stdlib(v, this.length);
            return new b(this, v);
        }

        private final void readObject(ObjectInputStream objectInputStream0) {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final void registerModification() {
            ++this.modCount;
        }

        @Override
        public boolean remove(Object object0) {
            this.checkIsMutable();
            this.checkForComodification();
            int v = this.indexOf(object0);
            if(v >= 0) {
                this.removeAt(v);
            }
            return v >= 0;
        }

        @Override
        public boolean removeAll(Collection collection0) {
            A.checkNotNullParameter(collection0, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            return this.retainOrRemoveAllInternal(this.offset, this.length, collection0, false) > 0;
        }

        @Override  // kotlin.collections.o
        public Object removeAt(int v) {
            this.checkIsMutable();
            this.checkForComodification();
            g.Companion.checkElementIndex$kotlin_stdlib(v, this.length);
            return this.removeAtInternal(this.offset + v);
        }

        private final Object removeAtInternal(int v) {
            this.registerModification();
            Object object0 = this.parent == null ? this.root.removeAtInternal(v) : this.parent.removeAtInternal(v);
            --this.length;
            return object0;
        }

        private final void removeRangeInternal(int v, int v1) {
            if(v1 > 0) {
                this.registerModification();
            }
            BuilderSubList listBuilder$BuilderSubList0 = this.parent;
            if(listBuilder$BuilderSubList0 == null) {
                this.root.removeRangeInternal(v, v1);
            }
            else {
                listBuilder$BuilderSubList0.removeRangeInternal(v, v1);
            }
            this.length -= v1;
        }

        @Override
        public boolean retainAll(Collection collection0) {
            A.checkNotNullParameter(collection0, "elements");
            this.checkIsMutable();
            this.checkForComodification();
            return this.retainOrRemoveAllInternal(this.offset, this.length, collection0, true) > 0;
        }

        private final int retainOrRemoveAllInternal(int v, int v1, Collection collection0, boolean z) {
            int v2 = this.parent == null ? this.root.retainOrRemoveAllInternal(v, v1, collection0, z) : this.parent.retainOrRemoveAllInternal(v, v1, collection0, z);
            if(v2 > 0) {
                this.registerModification();
            }
            this.length -= v2;
            return v2;
        }

        @Override  // kotlin.collections.o
        public Object set(int v, Object object0) {
            this.checkIsMutable();
            this.checkForComodification();
            g.Companion.checkElementIndex$kotlin_stdlib(v, this.length);
            Object[] arr_object = this.backing;
            Object object1 = arr_object[this.offset + v];
            arr_object[this.offset + v] = object0;
            return object1;
        }

        @Override
        public List subList(int v, int v1) {
            g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, this.length);
            return new BuilderSubList(this.backing, this.offset + v, v1 - v, this, this.root);
        }

        @Override
        public Object[] toArray() {
            this.checkForComodification();
            return G.copyOfRange(this.backing, this.offset, this.length + this.offset);
        }

        @Override
        public Object[] toArray(Object[] arr_object) {
            A.checkNotNullParameter(arr_object, "array");
            this.checkForComodification();
            int v = this.length;
            if(arr_object.length < v) {
                Object[] arr_object1 = this.backing;
                Class class0 = arr_object.getClass();
                Object[] arr_object2 = Arrays.copyOfRange(arr_object1, this.offset, v + this.offset, class0);
                A.checkNotNullExpressionValue(arr_object2, "copyOfRange(...)");
                return arr_object2;
            }
            G.copyInto(this.backing, arr_object, 0, this.offset, v + this.offset);
            return f0.terminateCollectionToArray(this.length, arr_object);
        }

        @Override
        public String toString() {
            this.checkForComodification();
            return e.access$subarrayContentToString(this.backing, this.offset, this.length, this);
        }

        private final Object writeReplace() {
            if(!this.isReadOnly()) {
                throw new NotSerializableException("The list cannot be serialized while it is being built.");
            }
            return new SerializedCollection(this, 0);
        }
    }

    private static final c Companion;
    private static final ListBuilder Empty;
    private Object[] backing;
    private boolean isReadOnly;
    private int length;

    static {
        ListBuilder.Companion = new c(null);
        ListBuilder listBuilder0 = new ListBuilder(0);
        listBuilder0.isReadOnly = true;
        ListBuilder.Empty = listBuilder0;
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    public ListBuilder(int v) {
        super();
        this.backing = e.arrayOfUninitializedElements(v);
    }

    public ListBuilder(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 10;
        }
        this(v);
    }

    @Override  // kotlin.collections.o
    public void add(int v, Object object0) {
        this.checkIsMutable();
        g.Companion.checkPositionIndex$kotlin_stdlib(v, this.length);
        this.addAtInternal(v, object0);
    }

    @Override
    public boolean add(Object object0) {
        this.checkIsMutable();
        this.addAtInternal(this.length, object0);
        return true;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.checkIsMutable();
        g.Companion.checkPositionIndex$kotlin_stdlib(v, this.length);
        int v1 = collection0.size();
        this.addAllInternal(v, collection0, v1);
        return v1 > 0;
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.checkIsMutable();
        int v = collection0.size();
        this.addAllInternal(this.length, collection0, v);
        return v > 0;
    }

    private final void addAllInternal(int v, Collection collection0, int v1) {
        this.registerModification();
        this.insertAtInternal(v, v1);
        Iterator iterator0 = collection0.iterator();
        for(int v2 = 0; v2 < v1; ++v2) {
            Object[] arr_object = this.backing;
            Object object0 = iterator0.next();
            arr_object[v + v2] = object0;
        }
    }

    private final void addAtInternal(int v, Object object0) {
        this.registerModification();
        this.insertAtInternal(v, 1);
        this.backing[v] = object0;
    }

    public final List build() {
        this.checkIsMutable();
        this.isReadOnly = true;
        return this.length <= 0 ? ListBuilder.Empty : this;
    }

    private final void checkIsMutable() {
        if(this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public void clear() {
        this.checkIsMutable();
        this.removeRangeInternal(0, this.length);
    }

    private final boolean contentEquals(List list0) {
        return e.access$subarrayContentEquals(this.backing, 0, this.length, list0);
    }

    private final void ensureCapacityInternal(int v) {
        if(v < 0) {
            throw new OutOfMemoryError();
        }
        Object[] arr_object = this.backing;
        if(v > arr_object.length) {
            this.backing = e.copyOfUninitializedElements(this.backing, g.Companion.newCapacity$kotlin_stdlib(arr_object.length, v));
        }
    }

    private final void ensureExtraCapacity(int v) {
        this.ensureCapacityInternal(this.length + v);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof List && this.contentEquals(((List)object0));
    }

    @Override
    public Object get(int v) {
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.length);
        return this.backing[v];
    }

    @Override  // kotlin.collections.o
    public int getSize() {
        return this.length;
    }

    @Override
    public int hashCode() {
        return e.access$subarrayContentHashCode(this.backing, 0, this.length);
    }

    @Override
    public int indexOf(Object object0) {
        for(int v = 0; v < this.length; ++v) {
            if(A.areEqual(this.backing[v], object0)) {
                return v;
            }
        }
        return -1;
    }

    private final void insertAtInternal(int v, int v1) {
        this.ensureExtraCapacity(v1);
        G.copyInto(this.backing, this.backing, v + v1, v, this.length);
        this.length += v1;
    }

    @Override
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override
    public Iterator iterator() {
        return this.listIterator(0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        for(int v = this.length - 1; v >= 0; --v) {
            if(A.areEqual(this.backing[v], object0)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public ListIterator listIterator() {
        return this.listIterator(0);
    }

    @Override
    public ListIterator listIterator(int v) {
        g.Companion.checkPositionIndex$kotlin_stdlib(v, this.length);
        return new d(this, v);
    }

    private final void registerModification() {
        ++this.modCount;
    }

    @Override
    public boolean remove(Object object0) {
        this.checkIsMutable();
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.removeAt(v);
        }
        return v >= 0;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.checkIsMutable();
        return this.retainOrRemoveAllInternal(0, this.length, collection0, false) > 0;
    }

    @Override  // kotlin.collections.o
    public Object removeAt(int v) {
        this.checkIsMutable();
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.length);
        return this.removeAtInternal(v);
    }

    private final Object removeAtInternal(int v) {
        this.registerModification();
        Object[] arr_object = this.backing;
        Object object0 = arr_object[v];
        G.copyInto(arr_object, arr_object, v, v + 1, this.length);
        e.resetAt(this.backing, this.length - 1);
        --this.length;
        return object0;
    }

    private final void removeRangeInternal(int v, int v1) {
        if(v1 > 0) {
            this.registerModification();
        }
        G.copyInto(this.backing, this.backing, v, v + v1, this.length);
        e.resetRange(this.backing, this.length - v1, this.length);
        this.length -= v1;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.checkIsMutable();
        return this.retainOrRemoveAllInternal(0, this.length, collection0, true) > 0;
    }

    private final int retainOrRemoveAllInternal(int v, int v1, Collection collection0, boolean z) {
        int v2 = 0;
        int v3 = 0;
        while(v2 < v1) {
            int v4 = v + v2;
            if(collection0.contains(this.backing[v4]) == z) {
                ++v2;
                this.backing[v3 + v] = this.backing[v4];
                ++v3;
            }
            else {
                ++v2;
            }
        }
        int v5 = v1 - v3;
        G.copyInto(this.backing, this.backing, v + v3, v1 + v, this.length);
        e.resetRange(this.backing, this.length - v5, this.length);
        if(v5 > 0) {
            this.registerModification();
        }
        this.length -= v5;
        return v5;
    }

    @Override  // kotlin.collections.o
    public Object set(int v, Object object0) {
        this.checkIsMutable();
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.length);
        Object[] arr_object = this.backing;
        Object object1 = arr_object[v];
        arr_object[v] = object0;
        return object1;
    }

    @Override
    public List subList(int v, int v1) {
        g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, this.length);
        return new BuilderSubList(this.backing, v, v1 - v, null, this);
    }

    @Override
    public Object[] toArray() {
        return G.copyOfRange(this.backing, 0, this.length);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        int v = this.length;
        if(arr_object.length < v) {
            Object[] arr_object1 = Arrays.copyOfRange(this.backing, 0, v, arr_object.getClass());
            A.checkNotNullExpressionValue(arr_object1, "copyOfRange(...)");
            return arr_object1;
        }
        G.copyInto(this.backing, arr_object, 0, 0, v);
        return f0.terminateCollectionToArray(this.length, arr_object);
    }

    @Override
    public String toString() {
        return e.access$subarrayContentToString(this.backing, 0, this.length, this);
    }

    private final Object writeReplace() {
        if(!this.isReadOnly) {
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }
        return new SerializedCollection(this, 0);
    }
}

