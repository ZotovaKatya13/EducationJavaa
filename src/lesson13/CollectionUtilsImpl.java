package lesson13;

import lesson13.CollectionUtils;

import java.util.*;

public class CollectionUtilsImpl implements CollectionUtils {
    @Override
    public Collection<Integer> union(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();
        result.addAll(a);
        result.addAll(b);

        return result;
    }

    @Override
    public Collection<Integer> intersection(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();
        Collection<Integer> bCopy = new LinkedList<>(b);

        for (Integer element : a) {
            if (bCopy.contains(element)) {
                result.add(element);
                bCopy.remove(element);
            }
        }
        return result;
    }

    @Override
    public Set<Integer> unionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Set<Integer> result = new HashSet<>();
        result.addAll(a);
        result.addAll(b);

        return result;
    }

    @Override
    public Set<Integer> intersectionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Set<Integer> result = new HashSet<>(a);
        result.retainAll(b);

        return result;
    }

    @Override
    public Collection<Integer> difference(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();
        Collection<Integer> bCopy = new ArrayList<>(b);

        for (Integer element : a) {
            if (bCopy.contains(element)) {
                bCopy.remove(element); // вычитаем один элемент
            } else {
                result.add(element);
            }
        }
        return result;
    }
}
