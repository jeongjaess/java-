// 직원
public class Employee {
    private String employeeId;
    private String name;
    private int annualDays;

    // 사번, 이름, 연차 일수 설정
    public Employee(String employeeId, String name, int annualDays) {
        this.employeeId = employeeId;
        this.name = name;
        this.annualDays = annualDays;
    }

    // 직원 정보 출력
    public void showInfo() {
        System.out.println("사번 " + employeeId + "  이름 " + name);
        System.out.println("총 연차 " + annualDays + "일");
    }

    // 남은 연차 계산
    public int remainingDays(int approvedDays) {
        return annualDays - approvedDays;
    }
}
