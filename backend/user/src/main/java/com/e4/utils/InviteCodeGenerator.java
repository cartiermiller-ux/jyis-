package com.e4.utils;
import java.util.HashMap;
import java.util.Map;

public class InviteCodeGenerator {

    // 自定义Base62字符表（打乱顺序增加混淆性）
    private static final String BASE62 = "abcdefghijkmnpqrstuvwxyzABCDEFGHIJKLMNPQRSTUVWXYZ23456789";
    private static final char[] BASE62_ARRAY = BASE62.toCharArray();
    private static final Map<Character, Integer> BASE62_MAP = new HashMap<>();
    static {
        for (int i = 0; i < BASE62_ARRAY.length; i++) {
            BASE62_MAP.put(BASE62_ARRAY[i], i);
        }
    }

    // 混淆密钥（可自定义）
    private static final long XOR_KEY = 0x123456789L;

    /**
     * 生成邀请码
     * @param userId 用户ID
     * @return 8位邀请码（6位编码 + 1位混淆 + 1位校验）
     */
    public static String generate(long userId) {
        // 步骤1: 混淆处理（异或）
        long masked = userId ^ XOR_KEY;

        // 步骤2: Base62编码
        String code = toBase62(masked);

        // 步骤3: 填充到固定长度
        code = String.format("%6s", code).replace(' ', 'a'); // 不足6位补a

        // 步骤4: 添加校验位
        char checksum = calculateChecksum(code);
        return code + checksum;
    }

    /**
     * 解析邀请码
     * @param code 邀请码
     * @return 用户ID，解析失败返回-1
     */
    public static long parse(String code) {
        if (code.length() != 7) return -1;

        // 验证校验位
        String data = code.substring(0, 6);
        char expected = calculateChecksum(data);
        if (code.charAt(6) != expected) return -1;

        // Base62解码
        long masked = fromBase62(data);

        // 异或还原
        return masked ^ XOR_KEY;
    }

    // Base62编码
    private static String toBase62(long num) {
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(BASE62_ARRAY[(int)(num % 62)]);
            num /= 62;
        }
        return sb.reverse().toString();
    }

    // Base62解码
    private static long fromBase62(String str) {
        long num = 0;
        for (char c : str.toCharArray()) {
            num = num * 62 + BASE62_MAP.getOrDefault(c, 0);
        }
        return num;
    }

    // 计算校验位（简单示例）
    private static char calculateChecksum(String str) {
        int sum = 0;
        for (char c : str.toCharArray()) {
            sum += c;
        }
        return BASE62_ARRAY[sum % 35];
    }

    public static void main(String[] args) {
        // 测试用例
        long userId = 20L;
        String code = generate(userId);
        System.out.println("生成的邀请码: " + code); // 示例输出：d5aqatk

    }


}