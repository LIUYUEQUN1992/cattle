package com.lucifer.common.utils;

import java.util.Random;

public class ChineseFullNameGenerator {

    // 常见复姓
    private static final String[] COMPOUND_SURNAMES = {
            "欧阳", "司马", "上官", "夏侯", "诸葛", "东方", "皇甫", "尉迟", "公孙",
            "令狐", "宇文", "长孙", "慕容", "司徒", "轩辕", "呼延", "端木", "百里"
    };

    // 常见单姓
    private static final String[] SINGLE_SURNAMES = {
            "赵", "钱", "孙", "李", "周", "吴", "郑", "王",
            "冯", "陈", "褚", "卫", "蒋", "沈", "韩", "杨",
            "朱", "秦", "尤", "许", "何", "吕", "施", "张"
    };

    // 常用汉字（可扩展）
    private static final String COMMON_CHINESE_CHARACTERS =
            "一乙丁七万丈三上下不与丑专业东丝丢两严丧个中丰临为主久义之乌乍乎乐乔乖乘九也习乡书买争事二云互五亚些交亦产享京亲人亿什仁仆今仍从仓仔他仗付仙代令以们仲件价任份华伏休众优伟传伦伯伴伸似但位低住体何作你佩佳使例供依侠侦侧保信修...";

    private static final Random RANDOM = new Random();

    /**
     * 生成随机中文姓名（支持复姓和3-4字）
     * @return 随机姓名
     */
    public static String generateName() {
        String surname;
        boolean useCompoundSurname = RANDOM.nextBoolean(); // 一半概率使用复姓
        if (useCompoundSurname) {
            surname = COMPOUND_SURNAMES[RANDOM.nextInt(COMPOUND_SURNAMES.length)];
        } else {
            surname = SINGLE_SURNAMES[RANDOM.nextInt(SINGLE_SURNAMES.length)];
        }

        int totalLength = RANDOM.nextBoolean() ? 3 : 4; // 3或4个字的全名
        int givenNameLength = totalLength - surname.length();

        StringBuilder givenName = new StringBuilder();
        for (int i = 0; i < givenNameLength; i++) {
            int index = RANDOM.nextInt(COMMON_CHINESE_CHARACTERS.length());
            givenName.append(COMMON_CHINESE_CHARACTERS.charAt(index));
        }

        return surname + givenName;
    }

    public static void main(String[] args) {
        // 示例：生成10个名字
        for (int i = 0; i < 10; i++) {
            System.out.println(generateName());
        }
    }
}
