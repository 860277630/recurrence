package com.example.leetcodedemo.base;


import java.util.*;

public class Base {

    // 排序
    public static int[] nums = new int[]{5, 2, 9, 1, 7};
    public static Integer[] boxed = new Integer[]{5, 2, 9, 1, 7};
    public static List<String>  res = new ArrayList<>(Arrays.asList("s00000123", "k00023490", "s00000234", "x00000235", "m00000990"));

    //  排序 分组  去重
    public static List<Student> list = new ArrayList<>();
    static {
        list.add(new Student(2, 88, "张三"));
        list.add(new Student(1, 95, "李四"));
        list.add(new Student(1, 95, "李四"));
        list.add(new Student(2, 76, "王五"));
        list.add(new Student(1, 95, "赵六"));
        list.add(new Student(3, 60, "孙七"));
    }

    //  去重
    public static String[] strs = new String[]{"s00000123", "k00023490", "s00000234", "x00000235", "m00000990","s00000123", "k00023490", "s00000234", "x00000235", "m00000990"};


    // char 转 int
    public static Character c = '5';

    // 开平方
    public static int num = 9;

    // 16进制
    public static String[] hexChars = new String[]{"9", "A", "F", "1F", "ff"};

    public static void main(String[] args) {
        //数组排序
        //  基本类型排序
        Arrays.sort(nums);
        //  然后就是包装类的数组排序
        Arrays.sort(boxed,Comparator.naturalOrder());
        Arrays.sort(boxed,Comparator.reverseOrder());
        // 然后就是list
        // list和普通包装类
        //  String  类型按照 字典顺序
        res.sort(Comparator.naturalOrder());
        //  数字升序  字母降序
        res.sort(Comparator.comparingInt((String s)->Integer.parseInt(s.substring(1))).thenComparing((String s) -> s.substring(0,1)).reversed());
        //  然后就是  实体类型  排序
        //  按照年级升序   分数降序
        list.sort(Comparator.comparingInt(Student::getGrade).thenComparingInt(Student::getScore).reversed());
        //  分组
        //  按照年级进行分组   TreeMap 会自动帮忙排序
        Map<Integer,List<Student>>  grades = new TreeMap<>();
        for (Student student : list) {
            grades.computeIfAbsent(student.getGrade(),k->new ArrayList<>()).add(student);
        }
        // 去重
        // 去重主要是利用Set的特性
        Set<String> stuTemp = new HashSet<>();
        Iterator<Student> iterator = list.iterator();
        while(iterator.hasNext()){
            // 获取到下一个
            Student next = iterator.next();
            if(!stuTemp.add(next.toString())){
                iterator.remove();
            }
        }
        //  然后就是数组   去重  也是利用 set的特性
        Set<String> strTemp = new HashSet<>();
        List<String> res = new ArrayList<>();
        for (String str : strs) {
            if(strTemp.add(str)){
                res.add(str);
            }
        }
        //  char转int
        System.out.println(Integer.parseInt(String.valueOf(c)));
        //  开平方
        Math.sqrt(num);
        //  然后就是16  进制
        for (String hexChar : hexChars) {
            int i = Integer.parseInt(hexChar, 16)+1;
            String format = String.format("%02X",i);
            System.out.println(format);
        }


    }
}
