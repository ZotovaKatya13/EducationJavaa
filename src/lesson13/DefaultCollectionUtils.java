package lesson13;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DefaultCollectionUtils {
    public static void main(String[] args) {
        List<Integer> numbersArrayList = new ArrayList<>();
        numbersArrayList.add(1);
        numbersArrayList.add(2);
        numbersArrayList.add(3);
        numbersArrayList.add(4);
        numbersArrayList.add(5);
        numbersArrayList.add(13);

        List<Integer> numbersLinkedList = new LinkedList<>();
        numbersLinkedList.add(5);
        numbersLinkedList.add(6);
        numbersLinkedList.add(7);
        numbersLinkedList.add(1);
        numbersLinkedList.add(20);
        numbersLinkedList.add(100);

        CollectionUtils collectionUtils = new CollectionUtilsImpl();
        System.out.println(collectionUtils.union(numbersArrayList, numbersLinkedList));
        System.out.println(collectionUtils.intersection(numbersArrayList, numbersLinkedList));
        System.out.println(collectionUtils.difference(numbersArrayList, numbersLinkedList));
        System.out.println(collectionUtils.unionWithoutDuplicate(numbersArrayList, numbersLinkedList));
        System.out.println(collectionUtils.intersectionWithoutDuplicate(numbersArrayList, numbersLinkedList));
    }
}
