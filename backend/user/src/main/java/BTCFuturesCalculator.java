import java.math.BigDecimal;
import java.math.RoundingMode;

public class BTCFuturesCalculator {

    // 计算合约成本
    /**
     * @param a 每张合约价值（单位：USDT）
     * @param b 下单数量（单位：USDT）
     * @param price 当前BTC价格（单位：USDT）
     * @return 合约张数
     */
    public static BigDecimal calculateContractQuantity(BigDecimal a, BigDecimal b, BigDecimal price) {
        // 合约张数 = 下单数量 / (每张合约价值 * 当前价格)
        return b.divide(a.multiply(price), 8, RoundingMode.HALF_UP);
    }

    /**
     * @param a 每张合约价值（单位：USDT）
     * @param quantity 合约张数
     * @param price 当前BTC价格（单位：USDT）
     * @return 成本金额（单位：USDT）
     */
    public static BigDecimal calculateCost(BigDecimal a, BigDecimal quantity, BigDecimal price) {
        // 成本 = 每张合约价值 * 合约张数 * 当前价格
        return a.multiply(quantity).multiply(price);
    }

    public static void main(String[] args) {
        // 示例参数
        BigDecimal a = new BigDecimal("101.877"); // 每张合约价值100USDT
        BigDecimal b = new BigDecimal("100"); // 下单1000USDT
        BigDecimal price = new BigDecimal("101887"); // BTC当前价格50000USDT

        // 计算合约张数
        BigDecimal quantity = calculateContractQuantity(a, b, price);
        System.out.println("合约张数: " + quantity);

        // 验证成本计算（应与下单金额b相同）
        BigDecimal cost = calculateCost(a, quantity, price);
        System.out.println("成本金额: " + cost + " USDT");
    }
}