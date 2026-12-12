package com.example.leetcodedemo.base.normal;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

public class paixu {


    @Test
    public void test_01() {
        //  数组排序
        int[] nums = new int[]{5, 2, 9, 1, 7};

        // 基本类型数组：只能升序
        Arrays.sort(nums);
        System.out.println("int[] 升序: " + Arrays.toString(nums));

        // 包装类型数组：可以借助 Comparator 降序
        Integer[] boxed = new Integer[]{5, 2, 9, 1, 7};
        Arrays.sort(boxed, Comparator.reverseOrder());
        System.out.println("Integer[] 降序: " + Arrays.toString(boxed));
    }


    @Test
    public void test_02() {
        // List 排序：年级正序，分数倒序
        List<Student> students = new ArrayList<>();
        students.add(new Student(2, 88, "张三"));
        students.add(new Student(1, 95, "李四"));
        students.add(new Student(2, 76, "王五"));
        students.add(new Student(1, 95, "赵六"));
        students.add(new Student(3, 60, "孙七"));
        students.sort(Comparator.comparingInt(Student::getGrade).reversed().thenComparing(Student::getScore));
        for (int i = 0;i<students.size();i++){
            System.out.println(students.get(i).toString());
        }

        //  字符串排序
        List<String>  res = new ArrayList<>(Arrays.asList("s00000123", "k00023490", "s00000234", "x00000235", "m00000990"));

        //  几种排序方式

        //按字符串整体字典序升序排列
        res.sort(Comparator.naturalOrder());

        // 按“字母前缀”降序，字母相同再按数字
        res.sort(Comparator.comparing((String s)->s.substring(0,1)).reversed().thenComparingInt(s->Integer.parseInt(s.substring(1))));
    }

    @Test
    public void test_03(){
        //  16进制的 字符 转为  数字并 + 1 然后在转为  字符  ，如果只有一位的话 前面补0
        String[] hexChars = new String[]{"9", "A", "F", "1F", "ff"};
        for (String hex : hexChars) {
            int value = Integer.parseInt(hex, 16) + 1;
            // Integer.toHexString 只负责转成小写 16 进制，不会补 0
            String hexString = String.format("%02X", value);  // 补足2位，大写
            System.out.println(hex + " -> " + hexString);
        }
    }

    //  分组
    @Test
    public void test_04(){
        List<Student> list = new ArrayList<>();
        list.add(new Student(2, 88, "张三"));
        list.add(new Student(1, 95, "李四"));
        list.add(new Student(2, 76, "王五"));
        list.add(new Student(1, 95, "赵六"));
        list.add(new Student(3, 60, "孙七"));
        // 按年级分组，TreeMap 保证年级从小到大输出
        Map<Integer, List<Student>> map = new TreeMap<>();
        for (Student s : list) {
            map.computeIfAbsent(s.getGrade(), k -> new ArrayList<>()).add(s);
        }
        map.forEach((grade, students) -> {
            System.out.println("grade = " + grade + " -> " + students);
        });
    }
    //  去重
    @Test
    public void test_05(){
        List<Student> list = new ArrayList<>();
        list.add(new Student(2, 88, "张三"));
        list.add(new Student(1, 95, "李四"));
        list.add(new Student(1, 95, "李四"));
        list.add(new Student(2, 76, "王五"));
        list.add(new Student(1, 95, "赵六"));
        list.add(new Student(3, 60, "孙七"));
        Set<String> seen = new HashSet<>();
        List<Student> distinct = new ArrayList<>();
        for (Student s : list) {
            if (seen.add(s.getGrade() + "-" + s.getScore() + "-" + s.getName())) {
                distinct.add(s);
            }
        }
        for (Student student : distinct) {
            System.out.println(student.toString());
        }



    }


    //  去重
    @Test
    public void test_06(){
        Set<String> strs = new HashSet<>();
        strs.add("abcd");
        strs.add("abcd");
        strs.add("abcd");
        strs.add("abcd");
        strs.add("abcd");
        for (String str : strs) {
            System.out.println(str);
        }
    }

    // char 转int
    @Test
    public void test_07(){
        String str = "123123132";
        System.out.println(Integer.parseInt(String.valueOf(str.charAt(2))));
    }

    //  开平方
    @Test
    public void test_08(){
        int num = 10;
        int r = (int) Math.sqrt(num);
        System.out.println(r);

    }
}


class Student {
    private Integer grade;
    private Integer score;
    private String name;

    public Student() {
    }

    public Student(int grade, int score, String name) {
        this.grade = grade;
        this.score = score;
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{grade=" + grade + ", score=" + score + ", name='" + name + "'}";
    }
}
