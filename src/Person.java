/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:40
 * @link: https://yuzhang.wang/
 */

public class Person
{
    String Name;
    int Age;
    // true代表男性，false代表女性
    boolean Gender;
    // true代表已婚，false代表未婚
    boolean Marriage;

    public void Marry(Person Pointer, Person Partner)
    {
        if ((Partner.Age >= 24 && Pointer.Age >= 22 && !Partner.Marriage && !Pointer.Marriage) ||
            (Partner.Age >= 22 && Pointer.Age >= 24 && !Partner.Marriage && !Pointer.Marriage))
        {
            if (Partner.Gender)
            {
                System.out.println("恭喜" + Partner.Name + "先生和" + Pointer.Name + "小姐喜结连理");
            }
            if (Pointer.Gender)
            {
                System.out.println("恭喜" + Pointer.Name + "先生和" + Partner.Name + "小姐喜结连理");
            }
            Partner.Marriage = true;
            Pointer.Marriage = true;
        }
        else if ((Partner.Age < 24 && Partner.Gender) || (Pointer.Age < 22 && !Pointer.Gender) ||
                 (Partner.Age < 22 && !Partner.Gender) || (Pointer.Age < 24 && Pointer.Gender))
        {
            if (Partner.Age < 24 && Partner.Gender)
            {
                System.out.println(Partner.Name + "先生未到法定结婚年龄");
            }
            if (Pointer.Age < 22 && !Pointer.Gender)
            {
                System.out.println(Pointer.Name + "小姐未到法定结婚年龄");
            }
            if (Pointer.Age < 24 && Pointer.Gender)
            {
                System.out.println(Pointer.Name + "先生未到法定结婚年龄");
            }
            if (Partner.Age < 22 && !Partner.Gender)
            {
                System.out.println(Partner.Name + "小姐未到法定结婚年龄");
            }
        }
        else if (Partner.Marriage || Pointer.Marriage)
        {
            System.out.println(Partner.Name + Pointer.Name + "中某一方已结婚");
        }
    }

    public void setPerson(Person Pointer, String name, int age, boolean gender)
    {
        Pointer.Name = name;
        Pointer.Age = age;
        Pointer.Gender = gender;
    }
}
