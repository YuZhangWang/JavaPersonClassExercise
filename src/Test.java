/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:40
 * @link: https://yuzhang.wang/
 */

public class Test
{
    public static void main(String[] args)
    {
        Person Person1 = new Person();
        Person Person2 = new Person();
        Person Person3 = new Person();
        Person Person4 = new Person();
        Person Person5 = new Person();
        // 张三，25岁，男
        Person1.setPerson(Person1, "张三", 25, true);
        // 王丽，25岁，女
        Person2.setPerson(Person2, "王丽", 25, false);
        // 李四，20岁，男
        Person3.setPerson(Person3, "李四", 20, true);
        // 赵莉，26岁，女
        Person4.setPerson(Person4, "赵莉", 26, false);
        // 王五，28岁，男
        Person5.setPerson(Person5, "王五", 28, true);
        Person1.Marry(Person1, Person2);
        Person3.Marry(Person3, Person4);
        Person5.Marry(Person5, Person2);
    }
}
