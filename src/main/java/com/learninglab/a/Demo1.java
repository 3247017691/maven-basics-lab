package com.learninglab.a;

import cn.hutool.core.collection.CollectionUtil;

import java.util.ArrayList;

public class Demo1 {

    public static void main(String[] args) {
 
        ArrayList<Object> list = new ArrayList<>();
        boolean isEmpty = CollectionUtil.isEmpty(list);
        System.out.println(isEmpty);
        list.add("Alex Taylor");
        boolean isEmpty1 = CollectionUtil.isEmpty(list);
        System.out.println(isEmpty1);
    }
}
