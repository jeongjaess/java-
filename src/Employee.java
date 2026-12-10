// 직원
public class Employee {
    private int annualDays;

    public Employee(int annualDays) {
        this.annualDays = annualDays;
    }
    // 연차 일수에서 승인 일수를 빼서 잔여 계산
    public int remainingDays(int approvedDays) {
        return annualDays - approvedDays;
    }
}
