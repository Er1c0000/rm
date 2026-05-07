package com.dtsp.monitor.socket.common.framework.commons;

import java.io.Serializable;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:59
 * @Version 1.0
 */

public class VirtualList<E> extends AbstractList<E> implements RandomAccess, Serializable {
    private final E[] elementData;
    private final int size;

    public VirtualList(E[] array, int length) {
        this.elementData = array;
        this.size = length;
    }

    public int size() {
        return this.size;
    }

    public Object[] toArray() {
        return (Object[])this.elementData.clone();
    }

    public <T> T[] toArray(T[] a) {
        if (a.length < this.size) {
            return Arrays.copyOf(this.elementData, this.size, (Class<? extends T[]>) a.getClass());
        } else {
            System.arraycopy(this.elementData, 0, a, 0, this.size);
            if (a.length > this.size) {
                a[this.size] = null;
            }

            return a;
        }
    }

    public E get(int index) {
        return this.elementData[index];
    }

    public E set(int index, E element) {
        E oldValue = this.elementData[index];
        this.elementData[index] = element;
        return oldValue;
    }

    public int indexOf(Object o) {
        E[] a = this.elementData;
        int i;
        if (o == null) {
            for(i = 0; i < this.size; ++i) {
                if (a[i] == null) {
                    return i;
                }
            }
        } else {
            for(i = 0; i < this.size; ++i) {
                if (o.equals(a[i])) {
                    return i;
                }
            }
        }

        return -1;
    }

    public boolean contains(Object o) {
        return this.indexOf(o) != -1;
    }

    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this.elementData, 0, this.size, 16);
    }

    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);

        for(int i = 0; i < this.size; ++i) {
            action.accept(this.elementData[i]);
        }

    }

    public void replaceAll(UnaryOperator<E> operator) {
        Objects.requireNonNull(operator);
        E[] a = this.elementData;

        for(int i = 0; i < this.size; ++i) {
            a[i] = operator.apply(a[i]);
        }

    }

    public void sort(Comparator<? super E> c) {
        Arrays.sort(this.elementData, 0, this.size, c);
    }
}
